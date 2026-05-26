package com.vgbhfive.v_rule.core.build.data.calculator;

import lombok.Data;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/5/25 12:10
 */
@Data
public class StrategyTreeDetailData implements Comparable<StrategyTreeDetailData> {

    private Integer index;

    private String ruleNo;

    private List<StrategyTreeDetailData> sortDetails;

    private String type;

    private String combine;

    @Override
    public int compareTo(StrategyTreeDetailData o) {
        return this.index - o.index;
    }
}
