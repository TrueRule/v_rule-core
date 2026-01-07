package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.BuilderCache;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.common.enums.StrategyModelEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:08
 */
@Service
public class StrategyCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public CalculatorType type() {
        return CalculatorType.STRATEGY;
    }

    /**
     * 策略集
     * @param jsonStr
     * @param lingNo
     * @param field
     * @param manager
     * @param cacheMap
     * @return
     * @throws CoreException
     */
    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lingNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.Strategy strategy = gson.fromJson(jsonStr, SceneStruct.Strategy.class);
        StrategyCalculatorData strategyCalculatorData = new StrategyCalculatorData();
        strategyCalculatorData.setModel(Strings.isNotBlank(strategy.getModel()) ? strategy.getModel() : StrategyModelEnum.SERIAL.getModel());

        for (SceneStruct.StrategyDetail detail : strategy.getStrategyDetailList()) {
            String no = detail.getDetailNo();
            BaseCalculatorData tmpData;
            switch (detail.getRuleType()) {
                case "rule":
                    tmpData = CalculatorBuilder.buildCalculator(no, "rule", lingNo, field, manager, cacheMap);
                    break;
                case "rule_set":
                    tmpData = CalculatorBuilder.buildCalculator(no, "rule_set", lingNo, field, manager, cacheMap);
                    break;
                default:
                    throw new CoreException(199, "异常规则类型");
            }
            StrategyData strategyData = new StrategyData();
            //缓存
            StrategyData cache = BuilderCache.checkCache(StrategyData.class, lingNo, field, cacheMap, no);
            if (Objects.isNull(cache)){
                BuilderCache.addCache(strategyData, StrategyData.class, lingNo, field, cacheMap, no);
            }
            strategyCalculatorData.addStrategyDataList(strategyData);
        }

        strategyCalculatorData.setKey(strategy.getNo());
        strategyCalculatorData.setDesc(strategy.getName());
        return strategyCalculatorData;
    }

}
