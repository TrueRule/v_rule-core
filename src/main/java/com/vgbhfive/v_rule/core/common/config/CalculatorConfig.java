package com.vgbhfive.v_rule.core.common.config;

import com.vgbhfive.v_rule.core.build.builder.calculator.CalculatorBuilder;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:03
 */
@Component
public class CalculatorConfig implements ApplicationRunner {

    @Resource
    private List<CalculatorBuilder> calculatorBuilderList;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        for (CalculatorBuilder calculatorBuilder : calculatorBuilderList) {
            calculatorBuilder.register(calculatorBuilder.type(), calculatorBuilder);
        }
    }
}
