package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:51
 */
@Getter
@Setter
public class ProductCalculatorData extends BaseCalculatorData {

    private List<Expression> expressionList;

    public ProductCalculatorData() {
        this.expressionList = new ArrayList<>();
    }

    public void addExpression(Expression expression) {
        this.expressionList.add(expression);
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.PRODUCT;
    }

}
