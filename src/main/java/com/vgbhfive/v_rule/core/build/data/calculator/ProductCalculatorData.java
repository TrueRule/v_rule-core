package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

        private Expression expression;

        private Map<String, BaseCollectorData> collectorDataMap;

        private Map<String, Value> valueMap;

        private Map<String, String> extra;

        public ProductSet(ProductTypeEnum type, Expression expression, Map<String, BaseCollectorData> collectorDataMap, Map<String, Value> valueMap, Map<String, String> extra) {
            this.type = type;
            this.expression = expression;
            this.collectorDataMap = collectorDataMap;
            this.valueMap = valueMap;
            this.extra = extra;
        }

    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.PRODUCT;
    }

}
