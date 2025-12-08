package com.vgbhfive.v_rule.core.builder.data;

import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:35
 */
public abstract class Data {

    private String key;

    private String desc;

    public abstract ServiceTypeEnum getServiceType();

    public abstract DataTypeEnum getDataType();

}
