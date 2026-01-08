package com.vgbhfive.v_rule.core.build.builder.node;

import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.data.node.ValueNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:34
 */
@Service
public class ValueNodeBuilder extends NodeBuilder {

    @Override
    public NodeTypeEnum type() {
        return NodeTypeEnum.VALUE;
    }

    /**
     * 值节点
     */
    @Override
    protected BaseNodeData doBuildNode(String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        Value value = ValueBuilder.buildValue(no);
        return new ValueNodeData(value);
    }

}
