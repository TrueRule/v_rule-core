package com.vgbhfive.v_rule.core.build.builder;

import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.NodeType;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:33
 */
@Service
public class ProductNodeBuilder extends NodeBuilder {

    @Override
    public NodeType type() {
        return NodeType.PRODUCT;
    }

    /**
     * 产品节点
     */
    @Override
    protected BaseNodeData doBuildNode(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        return null;
    }
}
