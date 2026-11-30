package com.vgbhfive.v_rule.core.service.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.NullValue;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.entity.RequestEntity;
import com.vgbhfive.v_rule.core.service.CoreService;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:10
 */
@Service
public abstract class BaseCoreServiceImpl implements CoreService {

    private static final Logger logger = LoggerFactory.getLogger(BaseCoreServiceImpl.class);

    @Resource
    private Gson gson;

    @Override
    public Scene getScene(String lineNo, String field) throws CoreException {
        boolean newVersion = getManager().checkoutVersion(lineNo, field);
        Scene scene;
        // 尝试从缓存中加载场景
        if (!newVersion) {
            scene = this.getSceneCacheMap().get(String.format(getSceneCacheKey(), lineNo, field));
            if (Objects.nonNull(scene)) {
                return scene;
            }
        }
        // 加锁避免多个请求同时构建场景
        synchronized (this) {
            // 加锁后再次尝试从缓存中加载场景
            if (!newVersion) {
                scene = this.getSceneCacheMap().get(String.format(getSceneCacheKey(), lineNo, field));
                if (Objects.nonNull(scene)) {
                    return scene;
                }
            }
            try {
                this.getSceneCacheMap().remove(String.format(getSceneCacheKey(), lineNo, field));
                scene = this.getBuilderService().buildScene(lineNo, field);
                this.getSceneCacheMap().put(String.format(getSceneCacheKey(), lineNo, field), scene);
            } finally {
                // 清空构建场景期间的缓存数据
                this.getBuilderService().destroy(lineNo, field);
            }
        }
        return scene;
    }

    @Override
    public CoreResult runScene(GlobalData globalData, RequestEntity requestEntity) throws CoreException {
        long start = System.currentTimeMillis();
        requestEntity.setUserName(globalData.getRequest().getBasic_info().getUsername());
        requestEntity.setMobile(globalData.getRequest().getBasic_info().getMobile());
        requestEntity.setIdNumber(globalData.getRequest().getBasic_info().getIdNumber());

        // build scene
        Scene scene = this.getScene(globalData.getLineNo(), globalData.getField());
        globalData.setScene(scene);

        // run scene
        CoreResult coreResult = doRunResult(scene, globalData);
        setRequestEntity(coreResult, requestEntity, globalData, start);
        return coreResult;
    }

    private CoreResult doRunResult(Scene scene, GlobalData globalData) {
        Value resultValue = NullValue.NULL_Value;
        Record record = null;
        CoreResult coreResult = new CoreResult();

        // run scene
        try {
            BaseNodeData entryNode = scene.getEntry();
            RunResult runResult = HandlerFactory.getHandler(entryNode.getDataType(), entryNode.getServiceType()).
                    getValue(globalData, entryNode);
            resultValue = runResult.getValue();
            record = runResult.getRecord();
        } catch (CoreException e) {
            coreResult.setCode(e.getExceptionType());
            coreResult.setMessage(e.getMessage());
        } catch (NullPointerException e) {
            coreResult.setCode(-1);
            coreResult.setMessage("null point exception");
        } catch (Exception e) {
            coreResult.setCode(-1);
            coreResult.setMessage("error");
        }

        coreResult.setRecord(record);
        coreResult.setFinalDecision(resultValue.doGetStringValue());
        setCoreResult(coreResult, globalData);
        return coreResult;
    }

    private void setCoreResult(CoreResult coreResult, GlobalData globalData) {
        coreResult.setDataUsedMap(globalData.getUsedDataMap());
        coreResult.setInterest(globalData.getInterestList());
        coreResult.setPeriod(globalData.getPeriodList());
        coreResult.setDynamicPeriod(globalData.getDynamicPeriodList());
        coreResult.setLimit(globalData.getLimitList());
        coreResult.setDynamicLimit(globalData.getDynamicLimitList());
        coreResult.setCustom(globalData.getCustomList());
        coreResult.setHitRuleList(globalData.getHitRuleList());
        coreResult.setHitStrategyList(globalData.getHitStrategyList());
    }

    private void setRequestEntity(CoreResult coreResult, RequestEntity requestEntity, GlobalData globalData, long start) {
        Date now = new Date();
        requestEntity.setReqId(globalData.getReqId());
        requestEntity.setStatus(coreResult.getCode());
        requestEntity.setMessage(coreResult.getMessage());
        requestEntity.setFinalDecision(coreResult.getFinalDecision());
        requestEntity.setInterestDetail(gson.toJson(coreResult.getInterest()));
        requestEntity.setPeriodDetail(gson.toJson(coreResult.getPeriod()));
        requestEntity.setDynamicPeriodDetail(gson.toJson(coreResult.getDynamicPeriod()));
        requestEntity.setLimitDetail(gson.toJson(coreResult.getLimit()));
        requestEntity.setDynamicLimitDetail(gson.toJson(coreResult.getDynamicLimit()));
        requestEntity.setCustomDetail(gson.toJson(coreResult.getCustom()));
        requestEntity.setInputParams(gson.toJson(globalData.getRequest()));
        requestEntity.setDataUsed(gson.toJson(coreResult.getDataUsedMap()));
        requestEntity.setRecord(gson.toJson(coreResult.getRecord()));
        requestEntity.setHitRule(gson.toJson(globalData.getHitRuleList()));
        requestEntity.setHitStrategy(gson.toJson(globalData.getHitStrategyList()));
        requestEntity.setGraphEndId(globalData.getLastRunDivideNo());
        requestEntity.setValueEndId(globalData.getLastRunValue().doGetStringValue());
        requestEntity.setCost(System.currentTimeMillis() - start);
        requestEntity.setCreateAt(now);
        requestEntity.setUpdateAt(now);
    }

    protected abstract Manager getManager();

    protected abstract BuildService getBuilderService();

    protected abstract Map<String, Scene> getSceneCacheMap();

    protected abstract String getSceneCacheKey();

}
