package com.vgbhfive.v_rule.core.build.data.node;

import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:06
 */
@Getter
@Setter
@ToString
public class ProductNodeData extends BaseNodeData {

    private List<BaseCalculatorData> interestCalculatorData;

    private List<BaseCalculatorData> periodCalculatorData;

    private List<BaseCalculatorData> dynamicPeriodCalculatorData;

    private List<BaseCalculatorData> limitCalculatorData;

    private List<BaseCalculatorData> dynamicLimitCalculatorData;

    private List<BaseCalculatorData> customCalculatorData;

    public ProductNodeData(List<BaseCalculatorData> interestCalculatorData, List<BaseCalculatorData> periodCalculatorData,
                           List<BaseCalculatorData> dynamicPeriodCalculatorData, List<BaseCalculatorData> limitCalculatorData,
                           List<BaseCalculatorData> dynamicLimitCalculatorData, List<BaseCalculatorData> customCalculatorData) {
        super(NodeTypeEnum.PRODUCT);
        this.interestCalculatorData = interestCalculatorData;
        this.periodCalculatorData = periodCalculatorData;
        this.dynamicPeriodCalculatorData = dynamicPeriodCalculatorData;
        this.limitCalculatorData = limitCalculatorData;
        this.dynamicLimitCalculatorData = dynamicLimitCalculatorData;
        this.customCalculatorData = customCalculatorData;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.PRODUCT;
    }
}
