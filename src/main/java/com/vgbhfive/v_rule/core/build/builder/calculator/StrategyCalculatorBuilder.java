package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.BuilderCache;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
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

    @Override
    public BaseCalculatorData doBuildCalculator(String no, String lingNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        BaseCalculatorData cache = BuilderCache.checkCache(BaseCalculatorData.class, lingNo, field, cacheMap, no);
        if (Objects.nonNull(cache)) {
            return cache;
        }






        BuilderCache.addCache(null, BaseCalculatorData.class, lingNo, field, cacheMap, no);
        return null;
    }

}
