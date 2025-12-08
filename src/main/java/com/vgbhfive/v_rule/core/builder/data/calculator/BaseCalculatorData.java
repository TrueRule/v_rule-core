package com.vgbhfive.v_rule.core.builder.data.calculator;

import com.vgbhfive.v_rule.core.builder.data.Data;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:51
 */
public abstract class BaseCalculatorData extends Data {

    @Override
    public DataTypeEnum getDataType() {
        return DataTypeEnum.CALCULATOR;
    }

}
