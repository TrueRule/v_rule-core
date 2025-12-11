package com.vgbhfive.v_rule.core.service.builder.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:32
 */
public abstract class BaseBuildService implements BuildService {

    @Resource
    private Gson gson;

    @Override
    public Scene buildScene(String lineNo, String field) throws CoreException {
        // 1. 加载场景级的配置信息
        Manager manager = getManager();
        Map<String, Map<String, Object>> cacheMap = getNodeCacheMap();

        String sceneJson = manager.getJsonStr("scene", field, lineNo, field);
        SceneStruct.Scene redisScene = gson.fromJson(sceneJson, SceneStruct.Scene.class);
        List<String> typeNoList = new ArrayList<>();
        List<String> strategyNoList = new ArrayList<>();
        List<String> interestNoList = new ArrayList<>();
        List<String> periodNoList = new ArrayList<>();
        List<String> limitNoList = new ArrayList<>();
        List<String> customNoList = new ArrayList<>();
        for (String no : redisScene.getDivideNoList()) {
            SceneStruct.Divide redisDivide = gson.fromJson(manager.getJsonStr("divide", no, lineNo, field), SceneStruct.Divide.class);
            typeNoList.add(String.format("%s_%s", "strategy", redisDivide.getAccessStrategyNo()));
            typeNoList.add(String.format("%s_%s", "strategy", redisDivide.getRiskStrategyNo()));
            strategyNoList.add(redisDivide.getAccessStrategyNo());
            strategyNoList.add(redisDivide.getRiskStrategyNo());
            for (String interestNo : redisDivide.getProductInterestNoList()) {
                typeNoList.add(String.format("%s_%s", "interest", interestNo));
                interestNoList.add(interestNo);
            }
            for (String periodNo : redisDivide.getProductPeriodNoList()) {
                typeNoList.add(String.format("%s_%s", "period", periodNo));
                periodNoList.add(periodNo);
            }
            for (String limitNo : redisDivide.getProductLimitNoList()) {
                typeNoList.add(String.format("%s_%s", "limit", limitNo));
                limitNoList.add(limitNo);
            }
            for (String customNo : redisDivide.getProductCustomNoList()) {
                typeNoList.add(String.format("%s_%s", "custom", customNo));
                customNoList.add(customNo);
            }
        }
        manager.loadJsonStr(typeNoList, lineNo, field);

        List<String> ruleNoList = new ArrayList<>();
        List<String> ruleSetNoList = new ArrayList<>();
        for (String strategyNo : strategyNoList) {
            SceneStruct.Strategy redisStrategy = gson.fromJson(manager.getJsonStr("strategy", strategyNo, lineNo, field), SceneStruct.Strategy.class);
            ruleNoList.addAll(redisStrategy.getRuleNoList());
            ruleSetNoList.addAll(redisStrategy.getRuleSetNoList());
        }
        // 递归处理ruleSet 获取所有的rule TODO

        List<String> dataSourceNoList = new ArrayList<>();
        for (String interestNo : interestNoList) {
            SceneStruct.ProductInterest productInterest = gson.fromJson(manager.getJsonStr("interest", interestNo, lineNo, field), SceneStruct.ProductInterest.class);
            if (productInterest.getValueType().equals("dataSource")) {
                dataSourceNoList.add(productInterest.getValue());
            }
        }
        for (String ruleNo : ruleNoList) {
            SceneStruct.Rule rule = gson.fromJson(manager.getJsonStr("rule", ruleNo, lineNo, field), SceneStruct.Rule.class);
            dataSourceNoList.add(rule.getDataSourceNo());
            if (rule.getThresholdType().equals("dataSource")) {
                dataSourceNoList.add(rule.getThreshold());
            }
        }


        // 2. 加载场景级下的所有数据 -> buildGraph[GraphBuilder]

        // 3. 加载数据源分类、数据源

        return new Scene();
    }

    protected abstract Map<String, Map<String, Object>> getNodeCacheMap();

    protected abstract Manager getManager();

}
