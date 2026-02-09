package com.vgbhfive.v_rule.core.build.handler.collector;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.collector.KeyValueCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.common.utils.KeyUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:39
 */
@Service
@CoreService(dataType = DataTypeEnum.COLLECTOR, serviceType = ServiceTypeEnum.KEY_VALUE)
public class KeyValueCollector extends BaseCollector<KeyValueCollectorData> {

    private static final Logger logger = LoggerFactory.getLogger(KeyValueCollector.class);

    @Override
    public RunResult doValue(GlobalData globalData, KeyValueCollectorData data) throws CoreException {
        DataCategoryStruct dataCategoryStruct = super.getDataCategoryStruct(data);
        logger.info("keyValue from: " + dataCategoryStruct.getSourceFrom() + ", type: " + dataCategoryStruct.getSourceType() + ", field: " + data.getField());

        Object obj = super.getHandler(globalData, dataCategoryStruct, null);
        return new RunResult(extractValue(obj, data));
    }

    private Value extractValue(Object obj, KeyValueCollectorData data) {
        Object r = KeyUtil.getKey(obj, data.getField());
        return ValueBuilder.buildValue(r, data.getValueType(), data.getField(), data.getFormat());
    }

}
