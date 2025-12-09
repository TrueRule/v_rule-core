package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.ProductCalculatorData;
import com.vgbhfive.v_rule.core.build.value.Value;
import org.springframework.stereotype.Service;

/**
 * 产品
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
public class ProductCalculator extends BaseCalculator<ProductCalculatorData> {


    @Override
    public Value doValue(GlobalData globalData, Record record, ProductCalculatorData data) {
        return null;
    }

}
