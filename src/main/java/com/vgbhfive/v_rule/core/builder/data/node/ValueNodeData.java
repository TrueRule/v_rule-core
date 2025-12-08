package com.vgbhfive.v_rule.core.builder.data.node;

import com.vgbhfive.v_rule.core.builder.value.Value;
import com.vgbhfive.v_rule.core.common.enums.NodeType;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:56
 */
@Getter
@Setter
public class ValueNodeData extends BaseNodeData {

    private Value value;

    public ValueNodeData(Value value) {
        super(NodeType.VALUE);
        this.value = value;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return null;
    }
}
