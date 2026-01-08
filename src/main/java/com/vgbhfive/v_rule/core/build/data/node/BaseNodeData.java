package com.vgbhfive.v_rule.core.build.data.node;

import com.vgbhfive.v_rule.core.build.handler.DiversionItem;
import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:50
 */
@Getter
@Setter
public abstract class BaseNodeData extends Data {

    protected NodeTypeEnum nodeType;

    private Map<String, DiversionItem> diversionMap;

    protected BaseNodeData(NodeTypeEnum nodeType) {
        this.nodeType = nodeType;
        this.diversionMap = new HashMap<>();
    }

    @Override
    public DataTypeEnum getDataType() {
        return DataTypeEnum.NODE;
    }

}
