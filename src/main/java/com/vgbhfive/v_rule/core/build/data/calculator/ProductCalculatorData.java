package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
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

    private List<ProductSet> productSetList;

    public ProductCalculatorData() {
        this.productSetList = new ArrayList<>();
    }

    public void addProductSet(ProductSet productSet) {
        this.productSetList.add(productSet);
    }

    @Getter
    public static class ProductSet {

        private ProductTypeEnum type;

        private List<Expression> expressionList;

        private List<BaseCollectorData> collectorDataList;

        public ProductSet(ProductTypeEnum type, List<Expression> expressionList) {
            this.type = type;
            this.expressionList = expressionList;
        }

    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.PRODUCT;
    }

}
