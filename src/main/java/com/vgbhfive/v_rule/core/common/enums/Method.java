package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:26
 */
@Getter
@AllArgsConstructor
public enum Method {

    GREAT_THEN(">", "大于"),
    GREAT_EQUAL(">=","≧"),
    LESS_THEN("<","<"),
    LESS_EQUAL("<=","≦"),
    EQUAL("=","="),
    NOT_EQUAL("!=","≠"),
    IN("in","in"),
    NOT_IN("notin","not in"),
    BETWEEN("between","范围"),
    EMPTY("empty","为空"),
    NOT_EMPTY("notempty","不为空"),
    EMPTY_RUN("dryrun","空跑"),
    CONTAIN("contain", "包含"),
    NOT_CONTAIN("not_contain", "不包含");

    private String name;

    private String desc;

    public static Method getInstance(String name) {
        for (Method value : Method.values()) {
            if (name.equals(value.getName())) {
                return value;
            }
        }
        return null;
    }

}
