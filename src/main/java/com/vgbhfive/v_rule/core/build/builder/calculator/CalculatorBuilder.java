package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:57
 */
public abstract class CalculatorBuilder {

    private static Map<CalculatorType, CalculatorBuilder> calculatorBuilderMap = new HashMap<>();

    public void register(CalculatorType calculatorType, CalculatorBuilder calculatorBuilder) {
        calculatorBuilderMap.put(calculatorType, calculatorBuilder);
    }

    public abstract CalculatorType type();

    public abstract BaseCalculatorData doBuildCalculator(String jsonStr, String partnerId, String scene, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException;

    /**
     * 策略集节点
     */
    public static BaseCalculatorData buildCalculator(String id, String partnerId, String scene, Manager manager,  Map<String, Map<String, Object>> cacheMap) throws CoreException {

        return null;
    }

}
