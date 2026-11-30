package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.builder.impl.SceneBuildServiceImpl;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import com.vgbhfive.v_rule.core.service.manager.impl.SceneManager;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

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

    private Map<String, Scene> sceneCacheMap = new HashMap<>();

    private static final String SCENE_CACHE_KEY = "%s_%s";

    @Override
    protected Manager getManager() {
        return this.sceneManager;
    }

    @Override
    protected BuildService getBuilderService() {
        return this.sceneBuildServiceImpl;
    }

    @Override
    protected Map<String, Scene> getSceneCacheMap() {
        return this.sceneCacheMap;
    }

    @Override
    protected String getSceneCacheKey() {
        return SCENE_CACHE_KEY;
    }

}
