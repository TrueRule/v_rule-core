package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import com.vgbhfive.v_rule.core.service.SceneService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author: vgbhfive
 * @date: 2025/12/6 21:42
 */
@Service
public class SceneServiceImpl implements SceneService {

    @Override
    public ResponseContent scene(String lineNo, String field, SceneRequest request) {
        // 1. globalData [coreLogger]

        // 2. getScene

        // 3. runScene

        return null;
    }

}
