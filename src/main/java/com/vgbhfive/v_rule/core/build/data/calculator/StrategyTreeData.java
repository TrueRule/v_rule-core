package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 12:20
 */
@Getter
@Setter
public class StrategyTreeData extends BaseCalculatorData {

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.RULE_TREE;
    }

}
