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
    GREAT_EQUAL(">=","大于等于"),
    LESS_THEN("<","小于"),
    LESS_EQUAL("<=","小于等于"),
    EQUAL("=","等于"),
    NOT_EQUAL("!=","不等于"),
    IN("in","in"),
    NOT_IN("not in","not in"),
    BETWEEN("between","范围"),
    EMPTY("empty","为空"),
    NOT_EMPTY("not empty","不为空"),
    EMPTY_RUN("dry run","空跑"),
    CONTAIN("contain", "包含"),
    NOT_CONTAIN("not contain", "不包含"),
//    LABEL("label", "标签"),
//    ASSIGN("assign", "赋值"),
//    BLACK("black", "拉黑"),
//    WHITE("white", "加白"),
    ;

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
