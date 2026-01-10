package com.vgbhfive.v_rule.core.build.builder;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.node.NodeBuilder;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.data.node.DivideNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.data.DiversionItem;
import com.vgbhfive.v_rule.core.build.handler.node.Node;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 12:07
 */
public class DivideBuilder {

    @Resource
    private static Gson gson;

    public static BaseNodeData buildDivide(String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> nodeCacheMap) throws CoreException {
        BaseNodeData cache = BuilderCache.checkCache(BaseNodeData.class, lineNo, field, nodeCacheMap, no);
        if (Objects.nonNull(cache)) {
            return cache;
        }

        // 1. 从manager 中获取scene 的所有数据 product
        String jsonStr = manager.getJsonStr("divide", no, lineNo, field);
        SceneStruct.Divide divide = gson.fromJson(jsonStr, SceneStruct.Divide.class);
        List<String> typeNoList = new ArrayList<>();
        divide.getProductInterestNoList().forEach(interestNo -> typeNoList.add("interest_" + interestNo));
        divide.getProductPeriodNoList().forEach(periodNo -> typeNoList.add("period_" + periodNo));
        divide.getProductLimitNoList().forEach(limitNo -> typeNoList.add("interest_" + limitNo));
        divide.getProductCustomNoList().forEach(customNo -> typeNoList.add("interest_" + customNo));
        manager.loadJsonStr(typeNoList, lineNo, field);

        // 2. 构建所有节点、及节点之间的连线
        Map<String, BaseNodeData> nodeDataMap = new HashMap<>();
        String entry = "";
        List<SceneStruct.DivideNode> nodeList = divide.getNodeList();
        for (SceneStruct.DivideNode node : nodeList) {
            String id = node.getNo();
            String name = node.getName();
            String type = node.getType();
            BaseNodeData tmpNode = NodeBuilder.buildNode(id, type, lineNo, field, manager, nodeCacheMap);
            tmpNode.setKey(node.getName());
            tmpNode.setDesc(node.getName());
            nodeDataMap.put(name, tmpNode);

            String calcType = node.getCalcType();
            if (Objects.nonNull(calcType) && calcType.equals("1")) {
                entry = name;
            }
        }
        List<SceneStruct.DivideDiversion> diversionList = divide.getDiversionItem();
        for (SceneStruct.DivideDiversion diversion : diversionList) {
            String source = diversion.getSource();
            String target = diversion.getTarget();
            String value = diversion.getValue();
            BaseNodeData sourceNodeData = nodeDataMap.get(source);
            BaseNodeData targetNodeData = nodeDataMap.get(target);
            DiversionItem diversionItem = new DiversionItem(value, targetNodeData);

            HandlerFactory.getNode(sourceNodeData).addDiversionItem(diversionItem, sourceNodeData);
        }

        // 3.构建nodeData
        NodeTypeEnum divideType = NodeTypeEnum.DIVIDE;
        DivideNodeData node = new DivideNodeData(divideType, nodeDataMap.get(entry));
        node.setKey(divide.getNo());
        node.setDesc(divide.getName());

        BuilderCache.addCache(node, Node.class, lineNo, field, nodeCacheMap, no);
        return node;
    }

}
