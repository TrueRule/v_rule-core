package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.RuleCalculatorData;
import com.vgbhfive.v_rule.core.build.value.Value;
import org.springframework.stereotype.Service;

/**
 * 规则
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
public class RuleCalculator extends BaseCalculator<RuleCalculatorData> {

    @Override
    public Value doValue(GlobalData globalData, Record record, RuleCalculatorData data) {
        return null;
    }
}
