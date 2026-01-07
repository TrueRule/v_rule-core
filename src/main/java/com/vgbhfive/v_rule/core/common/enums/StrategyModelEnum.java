package com.vgbhfive.v_rule.core.common.enums;

import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 11:27
 */
@Getter
public enum StrategyModelEnum {

    SERIAL(1, "serial"),
    PARALLEL(2, "parallel");

    private Integer id;
    private String model;

    StrategyModelEnum(Integer id, String model) {
        this.id = id;
        this.model = model;
    }

}
