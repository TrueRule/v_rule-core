package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.vgbhfive.v_rule.core.build.builder.BuilderCache;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:57
 */
public abstract class CalculatorBuilder {

    private static Map<ServiceTypeEnum, CalculatorBuilder> calculatorBuilderMap = new HashMap<>();

    public void register(ServiceTypeEnum serviceTypeEnum, CalculatorBuilder calculatorBuilder) {
        calculatorBuilderMap.put(serviceTypeEnum, calculatorBuilder);
    }

    public abstract ServiceTypeEnum type();

    public abstract BaseCalculatorData doBuildCalculator(String jsonStr, String lingNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException;

    public static BaseCalculatorData buildCalculator(String id, String type, String lineNo, String field, Manager manager,  Map<String, Map<String, Object>> cacheMap) throws CoreException {
        BaseCalculatorData cache = BuilderCache.checkCache(BaseCalculatorData.class, lineNo, field, cacheMap, id);
        if (Objects.nonNull(cache)) {
            return cache;
        }

        String jsonStr = manager.getJsonStr(type, id, lineNo, field);

        ServiceTypeEnum calcType = ServiceTypeEnum.getInstance(type);
        BaseCalculatorData baseCalculatorData = calculatorBuilderMap.get(calcType).doBuildCalculator(jsonStr, lineNo, field, manager, cacheMap);

        BuilderCache.addCache(baseCalculatorData, BaseCalculatorData.class, lineNo, field, cacheMap, id);
        return baseCalculatorData;
    }

}
