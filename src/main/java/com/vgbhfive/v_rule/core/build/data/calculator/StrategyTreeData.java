package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 12:20
 */
@Getter
@Setter
public class StrategyTreeData extends BaseCalculatorData {

    private Mode mode;

    private Map<String, BaseCalculatorData> baseCalculatorDataMap;

    private StrategyTreeDetailData sortDetail;

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.RULE_TREE;
    }

    public StrategyTreeData(Mode mode, Map<String, BaseCalculatorData> baseCalculatorDataMap, StrategyTreeDetailData sortDetail) {
        this.mode = mode;
        this.baseCalculatorDataMap = baseCalculatorDataMap;
        this.sortDetail = sortDetail;
    }

}
