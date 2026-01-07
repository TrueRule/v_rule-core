package com.vgbhfive.v_rule.core.build.expression;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:23
 */
@Getter
@Setter
public class Expression implements DecisionExpression {

    private Compare compare;

    public Expression(Compare compare) {
        this.compare = compare;
    }

    @Override
    public Decision getDecision(Value target, GlobalData globalData) {
        return null;
    }

    @Override
    public RunResult getDecisionValue(Value target, GlobalData globalData) {
        return null;
    }

}
