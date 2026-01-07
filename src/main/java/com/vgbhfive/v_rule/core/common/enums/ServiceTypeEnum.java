package com.vgbhfive.v_rule.core.common.enums;

import lombok.Getter;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:08
 */
@Getter
public enum ServiceTypeEnum {

    COLLECT(1, "collect");

    private Integer id;

    private String desc;

    ServiceTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

}
