package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:12
 */
@Getter
@AllArgsConstructor
public enum ValueType {

    NULL(1, "null"),

    STRING(2, "string"),

    BOOLEAN(3, "boolean"),

    // number
    INT(4, "number"),
    DOUBLE(4, "number"),
    LONG(4, "number"),

    // list
    JSON(5, "json"),
    DATE(6, "date"),
    LIST(7, "list"),

    // range
    INT_RANGE(8, "range"),
    DOUBLE_RANGE(8, "range"),
    LONG_RANGE(8, "range");

    private Integer id;
    private String desc;

    public static ValueType getEnumByValue(Integer type) {
        for (ValueType typeEnum: ValueType.values()) {
            if (typeEnum.getId().equals(type)) {
                return typeEnum;
            }
        }
        return null;
    }

}
