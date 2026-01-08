package com.vgbhfive.v_rule.core.build.builder.node;

import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:31
 */
public abstract class NodeBuilder {

    private static final Logger logger = LoggerFactory.getLogger(NodeBuilder.class);

    private static Map<NodeTypeEnum, NodeBuilder> nodeBuilderMap = new HashMap<>();

    public void register(NodeTypeEnum nodeType, NodeBuilder nodeBuilder) {
        nodeBuilderMap.put(nodeType, nodeBuilder);
    }

    public abstract NodeTypeEnum type();

    protected abstract BaseNodeData doBuildNode(String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException;

    /**
     * 构建节点
     *
     * @param no
     * @return
     */
    public static BaseNodeData buildNode(String no, String type, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        NodeTypeEnum nodeType = NodeTypeEnum.getInstance(type);
        return nodeBuilderMap.get(nodeType).doBuildNode(no, lineNo, field, manager, cacheMap);
    }

}
