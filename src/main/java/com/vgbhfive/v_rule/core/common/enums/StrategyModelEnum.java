package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 11:27
 */
@Getter
@AllArgsConstructor
public enum StrategyModelEnum {

    SERIAL(1, "serial", "串行"),
    PARALLEL(2, "parallel", "并行");

    private Integer id;

    private String model;

    private String desc;

    public static StrategyModelEnum getInstance(String model) {
        for (StrategyModelEnum modelEnum : StrategyModelEnum.values()) {
            if (model.equals(modelEnum.getModel())) {
                return modelEnum;
            }
        }
        return null;
    }

}
