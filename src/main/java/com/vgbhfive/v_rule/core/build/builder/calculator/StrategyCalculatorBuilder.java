package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.StrategyModelEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.util.Strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:08
 */
@Service
public class StrategyCalculatorBuilder extends CalculatorBuilder {

    private static final Logger logger = LoggerFactory.getLogger(StrategyCalculatorBuilder.class);

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.STRATEGY;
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
            BaseCalculatorData calculatorData;
            switch (detail.getRuleType()) {
                case "rule":
                    calculatorData = CalculatorBuilder.buildCalculator(no, "rule", lingNo, field, manager, cacheMap);
                    break;
                case "rule_set":
                    calculatorData = CalculatorBuilder.buildCalculator(no, "rule_set", lingNo, field, manager, cacheMap);
                    break;
                case "rule_tree":
                    calculatorData = CalculatorBuilder.buildCalculator(no, "rule_tree", lingNo, field, manager, cacheMap);
                    break;
                default:
                    logger.info("error ruleType: {}", detail.getRuleType());
                    throw new CoreException(199, "异常规则类型");
            }
            strategyCalculatorData.addStrategyDataList(calculatorData);
        }

        strategyCalculatorData.setKey(strategy.getNo());
        strategyCalculatorData.setDesc(strategy.getName());
        return strategyCalculatorData;
    }

}
