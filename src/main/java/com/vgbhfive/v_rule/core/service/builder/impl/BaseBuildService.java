package com.vgbhfive.v_rule.core.service.builder.impl;

import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:32
 */
public abstract class BaseBuildService implements BuildService {

    @Override
    public Scene buildScene(String lineNo, String field) {

        // 1. 加载场景级的配置信息

        // 2. 加载场景级下的所有数据 -> buildGraph[GraphBuilder]

        // 3. 加载数据源分类、数据源

        return null;
    }

    protected abstract Manager getManager();

}
