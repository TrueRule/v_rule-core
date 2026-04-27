package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 12:14
 */
@Service
public class RuleTreeCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.RULE_TREE;
    }

    /**
     * TODO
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
        SceneStruct.RuleTree ruleTree = gson.fromJson(jsonStr, SceneStruct.RuleTree.class);

        return null;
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
            case "rule_tree":
                calculatorData = CalculatorBuilder.buildCalculator(no, type, lineNo, field, manager, cacheMap);
                break;
            default:
                throw new CoreException(199, String.format("异常的规则类型:[%s]", type));
        }
        return calculatorData;
    }

}
