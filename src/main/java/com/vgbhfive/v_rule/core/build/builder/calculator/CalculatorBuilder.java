package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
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

    public abstract BaseCalculatorData doBuildCalculator(String no, String lingNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException;

    public static BaseCalculatorData buildCalculator(String id, String lingNo, String field, Manager manager,  Map<String, Map<String, Object>> cacheMap) throws CoreException {
        String jsonStr = manager.getJsonStr("strategy", id, lingNo, field);
        SceneStruct.Strategy strategy = new Gson().fromJson(jsonStr, SceneStruct.Strategy.class);

        for (String ruleNo : strategy.getRuleNoList()) {

        }

        return null;
    }

}
