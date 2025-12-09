package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.RuleSetCalculatorData;
import com.vgbhfive.v_rule.core.build.value.Value;
import org.springframework.stereotype.Service;

/**
 * 规则集
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
public class RuleSetCalculator extends BaseCalculator<RuleSetCalculatorData> {
    @Override
    public Value doValue(GlobalData globalData, Record record, RuleSetCalculatorData data) {
        return null;
    }
}
