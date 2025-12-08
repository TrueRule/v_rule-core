package com.vgbhfive.v_rule.core.builder.data.collector;

import com.vgbhfive.v_rule.core.builder.data.Data;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:18
 */
public abstract class BaseCollectorData extends Data {

    @Override
    public DataTypeEnum getDataType() {
        return DataTypeEnum.COLLECTOR;
    }


}
