package com.vgbhfive.v_rule.core.builder.data.node;

import com.vgbhfive.v_rule.core.builder.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.common.enums.NodeType;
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

    private List<BaseCalculatorData> limitCalculatorData;

    private List<BaseCalculatorData> customCalculatorData;

    public ProductNodeData(List<BaseCalculatorData> interestCalculatorData, List<BaseCalculatorData> periodCalculatorData,
                       List<BaseCalculatorData> limitCalculatorData, List<BaseCalculatorData> customCalculatorData) {
        super(NodeType.PRODUCT);
        this.interestCalculatorData = interestCalculatorData;
        this.periodCalculatorData = periodCalculatorData;
        this.limitCalculatorData = limitCalculatorData;
        this.customCalculatorData = customCalculatorData;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return null;
    }
}
