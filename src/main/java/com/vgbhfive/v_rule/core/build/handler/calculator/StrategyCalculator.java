package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyCalculatorData;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * 策略集
 * @Author vgbhfive
 * @Date 2025/12/8 11:39
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.STRATEGY)
public class StrategyCalculator extends BaseCalculator<StrategyCalculatorData> {

    @Override
    public Value doValue(GlobalData globalData, Record record, StrategyCalculatorData data) {
        return null;
    }

}
