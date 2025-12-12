package com.vgbhfive.v_rule.core.build.builder;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 12:07
 */
public class GraphBuilder {

    public static BaseNodeData buildGraph(List<SceneStruct.Divide> divideList, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> nodeCacheMap) throws CoreException {
        // 1. 从manager 中获取scene 的所有数据
        // scene, field, lineNo, field
        // [divide、strategy、product、rule、ruleSet、dataSource、dataCategory]
        // TODO divide 排序取优先级最小的作为入口，然后依次将下一个作为上一个的reject 后
        Collections.sort(divideList);

        BaseNodeData entry = null;
        BaseNodeData lastNodeData = null;
        Collections.sort(divideList);
        for (SceneStruct.Divide divide : divideList) {
            String jsonStr = new Gson().toJson(divide);
            BaseNodeData nodeData = DivideNodeBuilder.buildNode(jsonStr, "divide", lineNo, field, manager, nodeCacheMap);
            if (Objects.isNull(entry)) {
                entry = nodeData;
                lastNodeData = nodeData;
            } else {
                // 将下一个作为上一个的reject 后
                // lastNodeData.next = nodeData;
                lastNodeData = nodeData;
            }
        }

        // 2. 构建所有节点之间的联线

        // 3.构建nodeData

        return entry;
    }

}
