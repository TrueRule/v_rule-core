package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.calculator.ProductCalculatorData;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.NullValue;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 产品
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.PRODUCT)
public class ProductCalculator extends BaseCalculator<ProductCalculatorData> {

    @Autowired
    private Gson gson;

    @Override
    public Value doValue(GlobalData globalData, Record record, ProductCalculatorData data) throws CoreException {
        for (ProductCalculatorData.ProductSet productSet : data.getProductSetList()) {
            Map<String, Object> resultMap = new HashMap<>();
            productSet.getValueMap().forEach((key, value) -> resultMap.put(key, value.doGetStringValue()));
            for (String key : productSet.getCollectorDataMap().keySet()) {
                BaseCollectorData collectorData = productSet.getCollectorDataMap().get(key);
                RunResult runResult = HandlerFactory.getHandler(collectorData.getDataType(), collectorData.getServiceType()).
                        getValue(globalData, collectorData);
                resultMap.put(key, runResult.getValue().doGetStringValue());
                record.addSubNodeResult(runResult.getRecord());
            }
            record.setDesc(gson.toJson(resultMap));
            return NullValue.NULL_Value;
        }

        record.setDesc("not match product");
        return NullValue.NULL_Value;
    }

}
