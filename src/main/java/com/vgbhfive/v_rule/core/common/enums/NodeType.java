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

    VALUE(2),
    PRODUCT(2);

    private Integer attribute;

}
