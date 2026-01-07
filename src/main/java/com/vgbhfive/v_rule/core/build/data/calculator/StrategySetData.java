package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:55
 */
@Getter
@Setter
public class StrategySetData extends BaseCalculatorData {

    private Mode mode;

    private List<Data> baseDataList;

    private Expression expression;

    public StrategySetData(Mode mode, BaseCalculatorData first, BaseCalculatorData second, Expression expression) {
        this.mode = mode;
        this.baseDataList = new ArrayList<>();
        this.baseDataList.add(first);
        this.baseDataList.add(second);
        this.expression = expression;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.RULE_SET;
    }

}
