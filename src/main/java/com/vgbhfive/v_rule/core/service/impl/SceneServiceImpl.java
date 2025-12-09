package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import com.vgbhfive.v_rule.core.entity.RequestEntity;
import com.vgbhfive.v_rule.core.mapper.RequestMapper;
import com.vgbhfive.v_rule.core.service.CoreService;
import com.vgbhfive.v_rule.core.service.SceneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author: vgbhfive
 * @date: 2025/12/6 21:42
 */
@Service
public class SceneServiceImpl implements SceneService {

    @Autowired
    private RequestMapper requestMapper;
    @Resource
    private CoreService normalServiceImpl;

    @Override
    public ResponseContent scene(String lineNo, String field, SceneRequest request, RunModeEnum mode) {
        // 0. coreLogger.init()

        // 1. globalData、requestEntity
        GlobalData globalData = buildGlobalData(lineNo, field, mode);

        // 2. getScene and runScene
        doScene(mode);

        // 3. coreLogger.end()
        return ResponseContent.success();
    }

    private ResponseContent doScene(RunModeEnum mode) {
        RequestEntity requestEntity = buildRequestEntity();
        switch (mode) {
            case NORMAL:

                // getScene

                // runScene

                break;
            default:
                break;
        }

        // requestMapper.insert(requestEntity);
        return null;
    }

    private GlobalData buildGlobalData(String lineNo, String field, RunModeEnum mode) {
        GlobalData globalData = new GlobalData();
        globalData.setLineNo(lineNo);
        globalData.setField(field);
        return globalData;
    }

    private RequestEntity buildRequestEntity() {

        return null;
    }

}
