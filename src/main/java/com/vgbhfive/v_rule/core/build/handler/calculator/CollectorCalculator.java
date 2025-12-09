package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.CollectorCalculatorData;
import com.vgbhfive.v_rule.core.build.value.Value;
import org.springframework.stereotype.Service;

/**
 * 采集数据，连接calculator 和collector
 * @Author vgbhfive
 * @Date 2025/12/9 11:55
 */
@Service
public class CollectorCalculator extends BaseCalculator<CollectorCalculatorData> {

    @Override
    public Value doValue(GlobalData globalData, Record record, CollectorCalculatorData data) {
        return null;
    }

}
