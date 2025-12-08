package com.vgbhfive.v_rule.core.builder.data.node;

import com.vgbhfive.v_rule.core.common.enums.NodeType;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:10
 */
public class DivideNodeData extends BaseNodeData {

    protected DivideNodeData(NodeType nodeType) {
        super(nodeType);
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return null;
    }
}
