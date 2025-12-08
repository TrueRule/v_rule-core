package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: vgbhfive
 * @date: 2025/12/8 23:22
 */
@Getter
@AllArgsConstructor
public enum DataTypeEnum {

    NODE(1, "node"),
    COLLECTOR(1, "collector"),
    CALCULATOR(1, "calculator");

    private Integer id;

    private String desc;

}
