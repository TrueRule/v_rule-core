package com.vgbhfive.v_rule.core.service.builder.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.DivideBuilder;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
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
        String entryNo = redisScene.getEntry();
        List<String> typeNoList = new ArrayList<>();
        redisScene.getDivideNoList().forEach(no -> typeNoList.add("divide_" + no));
        redisScene.getRuleNoList().forEach(no -> typeNoList.add("rule_" + no));
        redisScene.getRuleSetNoList().forEach(no -> typeNoList.add("ruleSet_" + no));
        redisScene.getDataSourceNoList().forEach(no -> typeNoList.add("dataSource_" + no));
        redisScene.getDataCategoryNoList().forEach(no -> typeNoList.add("dataCategory_" + no));
        manager.loadJsonStr(typeNoList, lineNo, field);

        // 2. 加载场景级下的所有数据 -> buildGraph[GraphBuilder]
        Scene scene = new Scene(field);
        BaseNodeData entryNode = DivideBuilder.buildDivide(entryNo, lineNo, field, manager, cacheMap);
        scene.setEntry(entryNode);

        // 3. 加载数据源分类、数据源

        return scene;
    }

    private void getRuleSetList(Manager manager, String lineNo, String field, List<String> nextRuleSetNoList, List<String> ruleNoList, List<String> ruleSetNoList) throws CoreException {
        List<String> tmpRuleSetNoList = new ArrayList<>();
        for (String ruleSetNo : nextRuleSetNoList) {
            SceneStruct.RuleSet ruleSet = gson.fromJson(manager.getJsonStr("ruleSet", ruleSetNo, lineNo, field), SceneStruct.RuleSet.class);
            String no1 = ruleSet.getFirstNo();
            String type1 = ruleSet.getFirstType();
            if (type1.equals("rule")) {
                ruleNoList.add(no1);
            }
            if (type1.equals("ruleSet") && !ruleSetNoList.contains(no1)) {
                ruleSetNoList.add(no1);
                tmpRuleSetNoList.add(no1);
            }
            String no2 = ruleSet.getSecondNo();
            String type2 = ruleSet.getSecondType();
            if (type2.equals("rule")) {
                ruleNoList.add(no2);
            }
            if (type2.equals("ruleSet") && !ruleSetNoList.contains(no1)) {
                ruleSetNoList.add(no2);
                tmpRuleSetNoList.add(no2);
            }
        }
        if (!tmpRuleSetNoList.isEmpty()) {
            getRuleSetList(manager, lineNo, field, tmpRuleSetNoList, ruleNoList, ruleSetNoList);
        }
    }

    protected abstract Map<String, Map<String, Object>> getNodeCacheMap();

    protected abstract Manager getManager();

}
