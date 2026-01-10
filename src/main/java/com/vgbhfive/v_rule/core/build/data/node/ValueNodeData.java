package com.vgbhfive.v_rule.core.build.data.node;

import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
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
        super(NodeTypeEnum.VALUE);
        this.value = value;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.VALUE;
    }
}
