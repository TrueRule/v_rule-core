package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.BuilderCache;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategySetData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.build.expression.ExpressionBuilder;
import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:07
 */
@Service
public class RuleSetCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.RULE_SET;
    }

    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.RuleSet ruleSet = gson.fromJson(jsonStr, SceneStruct.RuleSet.class);

        BaseCalculatorData first = getBuildData(ruleSet.getFirstType(), ruleSet.getFirstNo(), lineNo, field, manager, cacheMap);
        BaseCalculatorData second = getBuildData(ruleSet.getSecondType(), ruleSet.getSecondNo(), lineNo, field, manager, cacheMap);
        Mode mode = Mode.getInstance(ruleSet.getCombine()); // mode
        Expression expression = ExpressionBuilder.buildExpression(ruleSet.getThreshold(), ruleSet.getThresholdType(), ruleSet.getCond(), ruleSet.getResult(), lineNo, field, manager, cacheMap);

        StrategySetData strategySetData = new StrategySetData(mode, first, second, expression);
        strategySetData.setKey(ruleSet.getNo());
        strategySetData.setDesc(ruleSet.getName());

        //缓存
        StrategySetData cache = BuilderCache.checkCache(StrategySetData.class, lineNo, field, cacheMap, ruleSet.getNo());
        if (Objects.isNull(cache)){
            BuilderCache.addCache(strategySetData, StrategySetData.class, lineNo, field, cacheMap, ruleSet.getNo());
        }
        return strategySetData;
    }

    private BaseCalculatorData getBuildData(String type, String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        BaseCalculatorData calculatorData = null;
        switch (type) {
            case "rule":
                calculatorData = CalculatorBuilder.buildCalculator(no, type, lineNo, field, manager, cacheMap);
                break;
            case "rule_set":
                calculatorData = CalculatorBuilder.buildCalculator(no, type, lineNo, field, manager, cacheMap);
                break;
            default:
                throw new CoreException(199, String.format("异常的规则类型:[%s]", type));
        }
        return calculatorData;
    }

}
