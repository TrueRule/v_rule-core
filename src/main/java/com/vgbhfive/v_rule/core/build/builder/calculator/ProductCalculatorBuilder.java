package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.DataSourceBuilder;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.ProductCalculatorData;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.enums.ProductTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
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
        Map<String, BaseCollectorData> collectorDataMap = new HashMap<>();
        Map<String, Value> valueMapMap = new HashMap<>();
        switch (type) {
            case INTEREST:
                SceneStruct.ProductInterest interest = gson.fromJson(jsonStr, SceneStruct.ProductInterest.class);
                if (interest.getValueType().equals("dataSource")) {
                    collectorDataMap.put("interest", DataSourceBuilder.buildDataCollector(interest.getValue(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("interest", ValueBuilder.buildValue(interest.getValue()));
                }
                valueMapMap.put("unit", ValueBuilder.buildValue(interest.getUnit()));
                valueMapMap.put("remark", ValueBuilder.buildValue(interest.getRemark()));
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(collectorDataMap, valueMapMap));
                break;
            case PERIOD:
                SceneStruct.ProductPeriod period = gson.fromJson(jsonStr, SceneStruct.ProductPeriod.class);
                if (period.getValueType().equals("dataSource")) {
                    collectorDataMap.put("period", DataSourceBuilder.buildDataCollector(period.getValue(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("period", ValueBuilder.buildValue(period.getValue()));
                }
                valueMapMap.put("unit", ValueBuilder.buildValue(period.getPeriodType()));
                valueMapMap.put("remark", ValueBuilder.buildValue(period.getRemark()));
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(collectorDataMap, valueMapMap));
                break;
            case DYNAMIC_PERIOD:
                SceneStruct.ProductDynamicPeriod dynamicPeriod = gson.fromJson(jsonStr, SceneStruct.ProductDynamicPeriod.class);
                if (dynamicPeriod.getStartPeriodType().equals("dataSource")) {
                    collectorDataMap.put("startPeriod", DataSourceBuilder.buildDataCollector(dynamicPeriod.getStartPeriod(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("startPeriod", ValueBuilder.buildValue(dynamicPeriod.getStartPeriod()));
                }
                if (dynamicPeriod.getEndPeriodType().equals("dataSource")) {
                    collectorDataMap.put("endPeriod", DataSourceBuilder.buildDataCollector(dynamicPeriod.getEndPeriod(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("endPeriod", ValueBuilder.buildValue(dynamicPeriod.getEndPeriod()));
                }
                if (dynamicPeriod.getPeriodStepType().equals("dataSource")) {
                    collectorDataMap.put("periodStep", DataSourceBuilder.buildDataCollector(dynamicPeriod.getPeriodStep(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("periodStep", ValueBuilder.buildValue(dynamicPeriod.getPeriodStep()));
                }
                valueMapMap.put("unit", ValueBuilder.buildValue(dynamicPeriod.getPeriodType()));
                valueMapMap.put("remark", ValueBuilder.buildValue(dynamicPeriod.getRemark()));
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(collectorDataMap, valueMapMap));
                break;
            case LIMIT:
                SceneStruct.ProductLimit limit = gson.fromJson(jsonStr, SceneStruct.ProductLimit.class);
                if (limit.getValueType().equals("dataSource")) {
                    collectorDataMap.put("limit", DataSourceBuilder.buildDataCollector(limit.getValue(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("limit", ValueBuilder.buildValue(limit.getValue()));
                }
                valueMapMap.put("remark", ValueBuilder.buildValue(limit.getRemark()));
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(collectorDataMap, valueMapMap));
                break;
            case DYNAMIC_LIMIT:
                SceneStruct.ProductDynamicLimit dynamicLimit = gson.fromJson(jsonStr, SceneStruct.ProductDynamicLimit.class);
                if (dynamicLimit.getStartLimitType().equals("dataSource")) {
                    collectorDataMap.put("startLimit", DataSourceBuilder.buildDataCollector(dynamicLimit.getStartLimit(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("startLimit", ValueBuilder.buildValue(dynamicLimit.getStartLimit()));
                }
                if (dynamicLimit.getEndLimitType().equals("dataSource")) {
                    collectorDataMap.put("endLimit", DataSourceBuilder.buildDataCollector(dynamicLimit.getEndLimit(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("endLimit", ValueBuilder.buildValue(dynamicLimit.getEndLimit()));
                }
                if (dynamicLimit.getLimitStepType().equals("dataSource")) {
                    collectorDataMap.put("limitStep", DataSourceBuilder.buildDataCollector(dynamicLimit.getLimitStep(), lineNo, field, manager, cacheMap));
                } else {
                    valueMapMap.put("limitStep", ValueBuilder.buildValue(dynamicLimit.getLimitStep()));
                }
                valueMapMap.put("remark", ValueBuilder.buildValue(dynamicLimit.getRemark()));
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(collectorDataMap, valueMapMap));
                break;
            case CUSTOM:
                SceneStruct.ProductCustom custom = gson.fromJson(jsonStr, SceneStruct.ProductCustom.class);
                for (SceneStruct.ProductCustomDetail detail : custom.getDetailList()) {
                    if (detail.getValueType().equals("dataSource")) {
                        collectorDataMap.put(detail.getKey(), DataSourceBuilder.buildDataCollector(detail.getValue(), lineNo, field, manager, cacheMap));
                    } else {
                        valueMapMap.put(detail.getKey(), ValueBuilder.buildValue(detail.getValue()));
                    }
                }
                valueMapMap.put("remark", ValueBuilder.buildValue(custom.getRemark()));
                calculatorData.addProductSet(new ProductCalculatorData.ProductSet(collectorDataMap, valueMapMap));
                break;
            default:
                throw new CoreException(199, "异常的产品配置信息！");
        }

        calculatorData.setKey(product.getNo());
        calculatorData.setDesc(product.getName());
        return calculatorData;
    }

}
