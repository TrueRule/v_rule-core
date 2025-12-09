package com.vgbhfive.v_rule.core.service.builder.impl;

import com.vgbhfive.v_rule.core.service.manager.Manager;
import com.vgbhfive.v_rule.core.service.manager.impl.SceneManager;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:33
 */
@Service
public class SceneBuildServiceImpl extends BaseBuildService {

    @Resource
    private SceneManager sceneManager;

    @Override
    protected Manager getManager() {
        return this.sceneManager;
    }

}
