package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:06
 */
@Service
public class CollectorCalculatorBuilder extends CalculatorBuilder {

    @Override
    public CalculatorType type() {
        return CalculatorType.COLLECT;
    }

    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        return null;
    }

}
