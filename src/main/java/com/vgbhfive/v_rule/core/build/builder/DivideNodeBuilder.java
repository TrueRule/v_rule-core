package com.vgbhfive.v_rule.core.build.builder;

import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.NodeType;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:54
 */
@Service
public class DivideNodeBuilder extends NodeBuilder {

    @Override
    public NodeType type() {
        return NodeType.DIVIDE;
    }

    @Override
    protected BaseNodeData doBuildNode(String jsonStr, String partnerId, String scene, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {

        // GRAPH

        // CALCULATOR

        return null;
    }
}
