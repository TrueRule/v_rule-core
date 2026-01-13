package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.ProductCalculatorData;
import com.vgbhfive.v_rule.core.build.value.NullValue;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * 产品
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.PRODUCT)
public class ProductCalculator extends BaseCalculator<ProductCalculatorData> {

    /**
     * TODO
     * @param globalData
     * @param record
     * @param data
     * @return
     */
    @Override
    public Value doValue(GlobalData globalData, Record record, ProductCalculatorData data) {
        for (ProductCalculatorData.ProductSet productSet : data.getProductSetList()) {
            switch (productSet.getType()) {
                case INTEREST:
                    productSet.getExpressionList().forEach(expression -> {
                        expression.getCompare().getBaseCollectorData();
                    });
                    break;
                case PERIOD:

                    break;
                case LIMIT:

                    break;
                case CUSTOM:

                    break;
            }
        }

        record.setDesc("not match product");
        return NullValue.NULL_Value;
    }

}
