package com.vgbhfive.v_rule.core.build.data;

import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:35
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class Data {

    private String key;

    private String desc;

    public abstract ServiceTypeEnum getServiceType();

    public abstract DataTypeEnum getDataType();

}
