package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.ProductCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.build.expression.ExpressionBuilder;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:05
 */
@Service
public class ProductCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.PRODUCT;
    }

    /**
     * TODO
     * @param jsonStr
     * @param lineNo
     * @param field
     * @param manager
     * @param cacheMap
     * @return
     * @throws CoreException
     */
    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.Product product = gson.fromJson(jsonStr, SceneStruct.ProductInterest.class);

        ProductCalculatorData calculatorData = new ProductCalculatorData();
        ProductTypeEnum type = ProductTypeEnum.getInstanceByType(product.getType());
        // 构建产品 Expression
        switch (type) {
            case INTEREST:
                SceneStruct.ProductInterest interest = gson.fromJson(jsonStr, SceneStruct.ProductInterest.class);
                Expression interestExpression = ExpressionBuilder.buildValueExpression(
                        ProductTypeEnum.INTEREST, "", interest.getValue(), interest.getValueType(), interest.getUnit(), "", "", "");
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.INTEREST, Arrays.asList(interestExpression)));
                break;
            case PERIOD:
                SceneStruct.ProductPeriod period = gson.fromJson(jsonStr, SceneStruct.ProductPeriod.class);
                Expression periodExpression = ExpressionBuilder.buildValueExpression(
                        ProductTypeEnum.PERIOD, "", period.getValue(), period.getValueType(), period.getPeriodType(), "", "", "");
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.PERIOD, Arrays.asList(periodExpression)));
                break;
            case LIMIT:
                SceneStruct.ProductLimit limit = gson.fromJson(jsonStr, SceneStruct.ProductLimit.class);
                Expression limitExpression = ExpressionBuilder.buildValueExpression(
                        ProductTypeEnum.LIMIT, "", limit.getValue(), limit.getValueType(), "", "", "", "");
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.LIMIT, Arrays.asList(limitExpression)));
                break;
            case CUSTOM:
                SceneStruct.ProductCustom custom = gson.fromJson(jsonStr, SceneStruct.ProductCustom.class);
                List<Expression> expressionList = new ArrayList<>();
                for (SceneStruct.ProductCustomDetail detail : custom.getDetailList()) {
                    Expression detailExpression = ExpressionBuilder.buildValueExpression(
                            ProductTypeEnum.CUSTOM, detail.getKey(), detail.getValue(), detail.getValueType(), "", "", "", "");
                    expressionList.add(detailExpression);
                }
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(ProductTypeEnum.CUSTOM, expressionList));
                break;
            default:
                throw new CoreException(199, "异常的产品配置信息！");
        }

        return calculatorData;
    }

}
