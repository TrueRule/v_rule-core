package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.BuilderCache;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.build.expression.ExpressionBuilder;
import com.vgbhfive.v_rule.core.common.enums.RuleDemotionStrategyType;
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
public class RuleCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.RULE;
    }

    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.Rule rule = gson.fromJson(jsonStr, SceneStruct.Rule.class);

        // dataSource
        BaseCalculatorData collectorData = CalculatorBuilder.buildCalculator(rule.getDataSourceNo(), "dataSource", lineNo, field, manager, cacheMap);

        // threshold
        BaseCalculatorData thresholdCollectorData = null;
        if ("dataSource".equals(rule.getThresholdType())) {
            thresholdCollectorData = CalculatorBuilder.buildCalculator(rule.getThreshold(), "dataSource", lineNo, field, manager, cacheMap);
        }

        // expression
        Expression expression = ExpressionBuilder.buildExpression(rule.getThreshold(), rule.getThresholdType(), rule.getCond(), rule.getResult(), lineNo, field, manager, cacheMap);

        StrategyData strategyData = new StrategyData(collectorData, thresholdCollectorData, expression, RuleDemotionStrategyType.getByType(rule.getDemotionStrategy()));
        strategyData.setKey(rule.getNo());
        strategyData.setDesc(rule.getName());

        //缓存
        StrategyData cache = BuilderCache.checkCache(StrategyData.class, lineNo, field, cacheMap, rule.getNo());
        if (Objects.isNull(cache)){
            BuilderCache.addCache(strategyData, StrategyData.class, lineNo, field, cacheMap, rule.getNo());
        }
        return strategyData;
    }
}
