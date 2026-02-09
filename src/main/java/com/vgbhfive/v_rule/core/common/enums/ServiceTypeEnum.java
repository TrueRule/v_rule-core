package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:08
 */
@Getter
@AllArgsConstructor
public enum ServiceTypeEnum {

    COLLECT(1, "dataSource"),
    PRODUCT(2, "product"),
    STRATEGY(3, "strategy"),
    RULE(4, "rule"),
    RULE_SET(5, "ruleSet"),
    VALUE(6, "value"),
    KEY_VALUE(7, "key_value"),
    PROXY(8, "proxy"),
    DIVERSION(9, "diversion"), // 分流指向
    DIVIDE(10, "divide");

    private Integer id;

    private String desc;

    public static ServiceTypeEnum getInstance(String type) {
        for (ServiceTypeEnum value : ServiceTypeEnum.values()) {
            if (type.equals(value.getDesc())) {
                return value;
            }
        }
        return null;
    }

}
