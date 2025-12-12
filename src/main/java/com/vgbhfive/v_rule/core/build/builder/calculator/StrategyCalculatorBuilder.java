package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:08
 */
@Service
public class StrategyCalculatorBuilder extends CalculatorBuilder {

    @Override
    public CalculatorType type() {
        return null;
    }

    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String partnerId, String scene, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        return null;
    }

}
