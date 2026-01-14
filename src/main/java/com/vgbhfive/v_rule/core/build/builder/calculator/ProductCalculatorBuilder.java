package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.DataSourceBuilder;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.ProductCalculatorData;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.build.expression.ExpressionBuilder;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:05
 */
@Service
public class ProductCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.PRODUCT;
    }

    /**
     * TODO
     * @param jsonStr
     * @param lineNo
     * @param field
     * @param manager
     * @param cacheMap
     * @return
     * @throws CoreException
     */
    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.Product product = gson.fromJson(jsonStr, SceneStruct.ProductInterest.class);

        ProductCalculatorData calculatorData = new ProductCalculatorData();
        ProductTypeEnum type = ProductTypeEnum.getInstanceByType(product.getType());
        // 构建产品 Expression
        switch (type) {
            case INTEREST:
                SceneStruct.ProductInterest interest = gson.fromJson(jsonStr, SceneStruct.ProductInterest.class);
                Expression interestExpression = ExpressionBuilder.buildValueExpression(
                        ProductTypeEnum.INTEREST, "", interest.getValue(), interest.getValueType(), interest.getUnit(), "", "", "", lineNo, field, manager, cacheMap);
                Map<String, String> interestExtra = new HashMap<>();
                interestExtra.put("unit", interest.getUnit());
                interestExtra.put("remark", interest.getRemark());
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.INTEREST, interestExpression, new HashMap<>(), new HashMap<>(), interestExtra));
                break;
            case PERIOD:
                SceneStruct.ProductPeriod period = gson.fromJson(jsonStr, SceneStruct.ProductPeriod.class);
                Expression periodExpression = ExpressionBuilder.buildValueExpression(
                        ProductTypeEnum.PERIOD, "", period.getValue(), period.getValueType(), period.getPeriodType(), "", "", "", lineNo, field, manager, cacheMap);
                Map<String, String> periodExtra = new HashMap<>();
                periodExtra.put("unit", period.getPeriodType());
                periodExtra.put("remark", period.getRemark());
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.PERIOD, periodExpression, new HashMap<>(), new HashMap<>(), periodExtra));
                break;
            case LIMIT:
                SceneStruct.ProductLimit limit = gson.fromJson(jsonStr, SceneStruct.ProductLimit.class);
                Expression limitExpression = ExpressionBuilder.buildValueExpression(
                        ProductTypeEnum.LIMIT, "", limit.getValue(), limit.getValueType(), "", "", "", "", lineNo, field, manager, cacheMap);
                Map<String, String> limitExtra = new HashMap<>();
                limitExtra.put("remark", limit.getRemark());
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.LIMIT, limitExpression, new HashMap<>(), new HashMap<>(), limitExtra));
                break;
            case CUSTOM:
                SceneStruct.ProductCustom custom = gson.fromJson(jsonStr, SceneStruct.ProductCustom.class);
                Expression customExpression = ExpressionBuilder.buildValueExpression(ProductTypeEnum.CUSTOM, "", "", "", "", "", "", "", lineNo, field, manager, cacheMap);
                Map<String, BaseCollectorData> collectorDataMap = new HashMap<>();
                Map<String, Value> valueMapMap = new HashMap<>();
                for (SceneStruct.ProductCustomDetail detail : custom.getDetailList()) {
                    if (detail.getValueType().equals("datsSource")) {
                        collectorDataMap.put(detail.getKey(), DataSourceBuilder.buildDataCollector(detail.getValue(), lineNo, field, manager, cacheMap));
                    } else {
                        valueMapMap.put(detail.getKey(), ValueBuilder.buildValue(detail.getValue()));
                    }
                }
                Map<String, String> customExtra = new HashMap<>();
                customExtra.put("remark", custom.getRemark());
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.CUSTOM, customExpression, collectorDataMap, valueMapMap, customExtra));
                break;
            default:
                throw new CoreException(199, "异常的产品配置信息！");
        }

        return calculatorData;
    }

}
