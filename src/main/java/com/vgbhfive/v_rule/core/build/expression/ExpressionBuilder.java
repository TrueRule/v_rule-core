package com.vgbhfive.v_rule.core.build.expression;

import com.vgbhfive.v_rule.core.build.builder.DataSourceBuilder;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.Method;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:14
 */
public class ExpressionBuilder {

    /**
     * @param compareValueStr 比较值
     * @param compareValueType 比较值类型
     * @param methodStr 方法
     * @param finalDecision 最终结果
     * @param lineNo
     * @param field
     * @param manager
     * @param cacheMap
     * @return
     */
    public static Expression buildExpression(String compareValueStr, String compareValueType, String methodStr, String finalDecision, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        Decision decision = Decision.getByName(finalDecision);
        Method method = Method.getInstance(methodStr);

        if (compareValueType.equals("dataSource")) {
            BaseCollectorData collectorData = DataSourceBuilder.buildDataCollector(compareValueStr, lineNo, field, manager, cacheMap);
            return new Expression(new Compare(method, collectorData, compareValueType, decision));
        } else {
            Value compareValue = ValueBuilder.buildListValue(compareValueStr);
            return new Expression(new Compare(method, compareValue, compareValueType, decision));
        }
    }

    /**
     * TODO
     * @param productTypeEnum
     * @param key
     * @param value
     * @param valueType
     * @param unit
     * @param method
     * @param compareValue
     * @param compareValueType
     * @return
     */
    public static Expression buildValueExpression(ProductTypeEnum productTypeEnum, String key, String value, String valueType,
                                                  String unit, String method, String compareValue, String compareValueType) {
        // productType
        // key
        // value
        // valueType
        // unit
        // method
        // compareValue
        // compareValueType
        return null;
    }

}
