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
    RULE_SET(2, "ruleSet"),
    PRODUCT(3, "product"),
    COLLECT(4, "collect"),
    STRATEGY(5, "strategy");

    private Integer id;

    private String type;

    public static CalculatorType getInstance(String type) {
        for (CalculatorType value : CalculatorType.values()) {
            if (type.equals(value.getType())) {
                return value;
            }
        }
        return null;
    }

}
