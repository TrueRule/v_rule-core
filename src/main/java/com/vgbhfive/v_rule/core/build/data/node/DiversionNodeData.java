package com.vgbhfive.v_rule.core.build.data.node;

import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 11:07
 */
@Getter
@Setter
public class DiversionNodeData extends BaseNodeData {

    private List<Value> rangeList;

    private Data baseData;

    public DiversionNodeData(List<Value> rangeList, Data baseData) {
        super(NodeTypeEnum.DIVIDE);
        this.rangeList = rangeList;
        this.baseData = baseData;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.DIVERSION;
    }

}
