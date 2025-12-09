package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/9 0:02
 */
@Getter
@AllArgsConstructor
public enum NodeType {

    DIVIDE("DIVIDE", 1),
    VALUE("VALUE", 2),
    PRODUCT("PRODUCT", 2);

    private String name;

    private Integer attribute;

    public boolean isDiversion() {
        return this.attribute == 1;
    }

    public boolean isValue() {
        return this.attribute == 2;
    }

}
