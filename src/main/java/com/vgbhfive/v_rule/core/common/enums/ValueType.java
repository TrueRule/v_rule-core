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

    NULL(1, "null");

    private Integer id;
    private String desc;

}
