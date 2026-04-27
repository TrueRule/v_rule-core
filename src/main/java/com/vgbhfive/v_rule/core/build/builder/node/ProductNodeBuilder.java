package com.vgbhfive.v_rule.core.build.builder.node;

import com.vgbhfive.v_rule.core.build.builder.calculator.CalculatorBuilder;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.data.node.ProductNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:33
 */
@Service
public class ProductNodeBuilder extends NodeBuilder {

    @Override
    public NodeTypeEnum type() {
        return NodeTypeEnum.PRODUCT;
    }

    /**
     * 产品节点
     */
    @Override
    protected BaseNodeData doBuildNode(String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        List<BaseCalculatorData> interestCalcData = new ArrayList<>();
        List<BaseCalculatorData> periodCalcData = new ArrayList<>();
        List<BaseCalculatorData> dynamicPeriodCalcData = new ArrayList<>();
        List<BaseCalculatorData> limitCalcData = new ArrayList<>();
        List<BaseCalculatorData> dynamicLimitCalcData = new ArrayList<>();
        List<BaseCalculatorData> customCalcData = new ArrayList<>();

        // no -> ZQ26010500001、ZD26010500002、DED26040500001
        String[] nos = no.split(",");
        for (String productNo : nos) {
            ProductTypeEnum typeEnum = ProductTypeEnum.getInstanceByPrevNo(productNo.substring(0, 2));
            switch (typeEnum) {
                case INTEREST:
                    BaseCalculatorData tmpInterestData = CalculatorBuilder.buildCalculator(productNo, "product", lineNo, field, manager, cacheMap);
                    interestCalcData.add(tmpInterestData);
                    break;
                case PERIOD:
                    BaseCalculatorData tmpPeriodData = CalculatorBuilder.buildCalculator(productNo, "product", lineNo, field, manager, cacheMap);
                    periodCalcData.add(tmpPeriodData);
                    break;
                case DYNAMIC_PERIOD:
                    BaseCalculatorData tmpDynamicPeriodData = CalculatorBuilder.buildCalculator(productNo, "product", lineNo, field, manager, cacheMap);
                    dynamicPeriodCalcData.add(tmpDynamicPeriodData);
                    break;
                case LIMIT:
                    BaseCalculatorData tmpLimitData = CalculatorBuilder.buildCalculator(productNo, "product", lineNo, field, manager, cacheMap);
                    limitCalcData.add(tmpLimitData);
                    break;
                case DYNAMIC_LIMIT:
                    BaseCalculatorData tmpDynamicLimitData = CalculatorBuilder.buildCalculator(productNo, "product", lineNo, field, manager, cacheMap);
                    dynamicLimitCalcData.add(tmpDynamicLimitData);
                    break;
                case CUSTOM:
                    BaseCalculatorData tmpCustomData = CalculatorBuilder.buildCalculator(productNo, "product", lineNo, field, manager, cacheMap);
                    customCalcData.add(tmpCustomData);
                    break;
                default:
                    throw new CoreException(199, "异常的产品配置信息！");
            }
        }

        return new ProductNodeData(interestCalcData, periodCalcData, dynamicPeriodCalcData, limitCalcData, dynamicLimitCalcData, customCalcData);
    }
}
