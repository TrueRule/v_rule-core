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

    DIVIDE("diversion", 1),
    VALUE("value", 2),
    PRODUCT("product", 3);

    private String name;

    private Integer attribute;

    public boolean isDiversion() {
        return this.attribute == 1;
    }

    public boolean isValue() {
        return this.attribute == 2;
    }

    public static NodeType getInstance(String type) {
        for (NodeType value : NodeType.values()) {
            if (type.equals(value.getName())) {
                return value;
            }
        }
        return null;
    }

}
