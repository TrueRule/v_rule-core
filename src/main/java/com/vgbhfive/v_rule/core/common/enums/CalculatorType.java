package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:57
 */
@Getter
@AllArgsConstructor
public enum CalculatorType {

    RULE(1, "rule"),
    PRODUCT(2, "product");

    private Integer id;

    private String desc;

}
