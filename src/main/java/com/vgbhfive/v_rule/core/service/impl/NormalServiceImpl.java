package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.builder.impl.SceneBuildServiceImpl;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import com.vgbhfive.v_rule.core.service.manager.impl.SceneManager;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:11
 */
@Service
public class NormalServiceImpl extends BaseCoreServiceImpl {

    @Resource
    private SceneManager sceneManager;
    @Resource
    private SceneBuildServiceImpl sceneBuildServiceImpl;

    @Override
    protected Manager getManager() {
        return this.sceneManager;
    }

    @Override
    protected BuildService getBuilderService() {
        return this.sceneBuildServiceImpl;
    }

}
