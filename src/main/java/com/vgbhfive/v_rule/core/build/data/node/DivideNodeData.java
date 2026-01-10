package com.vgbhfive.v_rule.core.build.data.node;

import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

/**
 * @author: vgbhfive
 * @date: 2025/12/8 23:13
 */
@Getter
@Setter
public class DivideNodeData extends BaseNodeData {

    private BaseNodeData entryNodeData;

    public DivideNodeData(NodeTypeEnum nodeType, BaseNodeData entryNodeData) {
        super(nodeType);
        this.entryNodeData = entryNodeData;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.DIVIDE;
    }

}
