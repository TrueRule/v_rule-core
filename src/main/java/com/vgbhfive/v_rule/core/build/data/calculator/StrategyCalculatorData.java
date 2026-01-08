package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:56
 */
@Getter
@Setter
public class StrategyCalculatorData extends BaseCalculatorData {

    private String model;

    private List<BaseCalculatorData> strategyDataList;

    public StrategyCalculatorData() {
        this.strategyDataList = new ArrayList<>();
    }

    public void addStrategyDataList(BaseCalculatorData data) {
        this.strategyDataList.add(data);
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.STRATEGY;
    }

}
