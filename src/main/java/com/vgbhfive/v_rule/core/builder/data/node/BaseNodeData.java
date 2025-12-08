package com.vgbhfive.v_rule.core.builder.data.node;

import com.vgbhfive.v_rule.core.builder.DiversionItem;
import com.vgbhfive.v_rule.core.builder.data.Data;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.NodeType;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:50
 */
public abstract class BaseNodeData extends Data {

    protected NodeType nodeType;

    private Map<String, DiversionItem> diverMap;

    protected BaseNodeData(NodeType nodeType) {
        this.nodeType = nodeType;
        this.diverMap = new HashMap<>();
    }

    @Override
    public DataTypeEnum getDataType() {
        return DataTypeEnum.NODE;
    }

}
