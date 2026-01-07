package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.DataSourceBuilder;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.CollectorCalculatorData;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.CalculatorType;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:06
 */
@Service
public class CollectorCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public CalculatorType type() {
        return CalculatorType.COLLECT;
    }

    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.DataSource dataSource = gson.fromJson(jsonStr, SceneStruct.DataSource.class);

        List<BaseCollectorData> collectorDataList = new ArrayList<>();
        BaseCollectorData collectorData = DataSourceBuilder.buildDataCollector(dataSource.getDataCategoryNo(), lineNo, field, manager, cacheMap);
        collectorData.setValueType(dataSource.getType());
        collectorData.setFormat(dataSource.getFormat());
        collectorDataList.add(collectorData);

        CollectorCalculatorData collectorCalculatorData = new CollectorCalculatorData(collectorDataList);
        collectorCalculatorData.setKey(dataSource.getNo());
        collectorCalculatorData.setDesc(dataSource.getName());
        return collectorCalculatorData;
    }

}
