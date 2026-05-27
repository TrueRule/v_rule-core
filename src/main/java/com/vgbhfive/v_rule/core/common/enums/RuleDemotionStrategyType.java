package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/5/27 16:38
 */
@Getter
@AllArgsConstructor
public enum RuleDemotionStrategyType {

    NO_PROCESS(1, "不处理"),
    ERROR_ACCEPT(2, "忽略异常通过"),
    ERROR_REJECT(3, "忽略异常拒绝");

    private Integer type;

    private String remark;

    public static RuleDemotionStrategyType getByType(Integer type) {
        for (RuleDemotionStrategyType ruleDemotionStrategyType : RuleDemotionStrategyType.values()) {
            if (ruleDemotionStrategyType.getType().equals(type)) {
                return ruleDemotionStrategyType;
            }
        }
        return RuleDemotionStrategyType.NO_PROCESS;
    }

}
