package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.common.enums.RuleDemotionStrategyType;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 11:31
 */
@Getter
@Setter
public class StrategyData extends BaseCalculatorData {

    private Data data;

    private Data compareData;

    private Expression expression;

    private RuleDemotionStrategyType type;

    public StrategyData(Data data, Data compareData, Expression expression, RuleDemotionStrategyType type) {
        this.data = data;
        this.compareData = compareData;
        this.expression = expression;
        this.type = type;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.RULE;
    }

}
