package com.vgbhfive.v_rule.core.service.builder.impl;

import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:32
 */
public abstract class BaseBuildService implements BuildService {

    @Override
    public Scene buildScene(String lineNo, String field) throws CoreException {
        // 1. 加载场景级的配置信息
        Manager manager = getManager();
        Map<String, Map<String, Object>> cacheMap = getNodeCacheMap();

        String sceneJson = manager.getJsonStr("scene", field, lineNo, field);
        System.out.println(sceneJson);

        // 2. 加载场景级下的所有数据 -> buildGraph[GraphBuilder]

        // 3. 加载数据源分类、数据源

        return new Scene();
    }

    protected abstract Map<String, Map<String, Object>> getNodeCacheMap();

    protected abstract Manager getManager();

}
