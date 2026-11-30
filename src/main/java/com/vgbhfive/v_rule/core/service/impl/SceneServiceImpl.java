package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import com.vgbhfive.v_rule.core.entity.RequestEntity;
import com.vgbhfive.v_rule.core.mapper.RequestMapper;
import com.vgbhfive.v_rule.core.service.CoreService;
import com.vgbhfive.v_rule.core.service.SceneService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.UUID;

/**
 * @author: vgbhfive
 * @date: 2025/12/6 21:42
 */
@Service
public class SceneServiceImpl implements SceneService {

    private static final Logger logger = LoggerFactory.getLogger(SceneServiceImpl.class);

    @Resource
    private CoreService normalServiceImpl;
    @Autowired
    private RequestMapper requestMapper;

    @Override
    public ResponseContent<CoreResult> scene(String lineNo, String field, SceneRequest request, RunModeEnum mode) {
        // 1. globalData、requestEntity
        GlobalData globalData = this.buildGlobalData(lineNo, field, mode, request);
        // 2. getScene and runScene
        return this.doScene(globalData, mode);
    }

    private ResponseContent<CoreResult> doScene(GlobalData globalData, RunModeEnum mode) {
        RequestEntity requestEntity = this.buildRequestEntity(globalData);
        CoreResult result = null;
        try {
            switch (mode) {
                case NORMAL:
                    result = normalServiceImpl.runScene(globalData, requestEntity);
                    break;
                default:
                    break;
            }
        } catch (CoreException e) {
            requestEntity.setStatus(e.getExceptionType());
            requestEntity.setMessage(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            requestEntity.setStatus(-1);
            requestEntity.setMessage("未知异常");
        }

        ResponseContent<CoreResult> response = ResponseContent.success(requestEntity.getStatus(), requestEntity.getMessage(), result, CoreResult.class);
        response.setReqId(globalData.getReqId());

        requestMapper.insert(requestEntity);
        return response;
    }

    private GlobalData buildGlobalData(String lineNo, String field, RunModeEnum mode, SceneRequest request) {
        GlobalData globalData = new GlobalData();
        String reqId = UUID.randomUUID().toString().replace("-", "");
        globalData.setLineNo(lineNo);
        globalData.setField(field);
        globalData.setRunMode(mode);
        globalData.setReqId(reqId);
        request.getBasic_info().setReqId(reqId);
        globalData.setRequest(request);
        return globalData;
    }

    private RequestEntity buildRequestEntity(GlobalData globalData) {
        RequestEntity requestEntity = new RequestEntity();
        requestEntity.setReqId(globalData.getReqId());
        requestEntity.setLineNo(globalData.getLineNo());
        requestEntity.setScene(globalData.getField());
        return requestEntity;
    }

}
