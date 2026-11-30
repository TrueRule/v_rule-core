package com.vgbhfive.v_rule.core.service.builder.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.DivideBuilder;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import jakarta.annotation.Resource;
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
        String entryNo = redisScene.getEntry();
        List<String> typeNoList = new ArrayList<>();
        redisScene.getDivideNoList().forEach(no -> typeNoList.add("divide_" + no));
        redisScene.getRuleNoList().forEach(no -> typeNoList.add("rule_" + no));
        redisScene.getRuleSetNoList().forEach(no -> typeNoList.add("rule_set_" + no));
        redisScene.getRuleTreeNoList().forEach(no -> typeNoList.add("rule_tree_" + no));
        redisScene.getDataSourceNoList().forEach(no -> typeNoList.add("dataSource_" + no));
        redisScene.getDataCategoryNoList().forEach(no -> typeNoList.add("dataCategory_" + no));
        manager.loadJsonStr(typeNoList, lineNo, field);

        // 2. 加载场景级下的所有数据 -> buildGraph[GraphBuilder]
        Scene scene = new Scene(field);
        BaseNodeData entryNode = DivideBuilder.buildDivide(entryNo, lineNo, field, manager, cacheMap);
        scene.setEntry(entryNode);
        return scene;
    }

    protected abstract Map<String, Map<String, Object>> getNodeCacheMap();

    protected abstract Manager getManager();

}
