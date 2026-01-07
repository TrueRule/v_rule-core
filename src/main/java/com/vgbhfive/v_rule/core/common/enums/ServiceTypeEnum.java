package com.vgbhfive.v_rule.core.common.enums;

import lombok.Getter;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:08
 */
@Getter
public enum ServiceTypeEnum {

    COLLECT(1, "collect"),
    PRODUCT(2, "product"),
    STRATEGY(3, "strategy"),
    RULE(4, "rule"),
    RULE_SET(5, "rule_set");

    private Integer id;

    private String desc;

    ServiceTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

}
