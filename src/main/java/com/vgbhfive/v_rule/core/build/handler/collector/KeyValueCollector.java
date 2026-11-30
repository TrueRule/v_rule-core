package com.vgbhfive.v_rule.core.build.handler.collector;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.collector.KeyValueCollectorData;
import com.vgbhfive.v_rule.core.build.data.collector.ValueFuncData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.handler.collector.func.ValueFuncDo;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.common.utils.KeyUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:39
 */
@Service
@CoreService(dataType = DataTypeEnum.COLLECTOR, serviceType = ServiceTypeEnum.KEY_VALUE)
public class KeyValueCollector extends BaseCollector<KeyValueCollectorData> {

    private static final Logger logger = LoggerFactory.getLogger(KeyValueCollector.class);

    @Resource
    private ValueFuncDo valueFuncDo;

    @Override
    public RunResult doValue(GlobalData globalData, KeyValueCollectorData data) throws CoreException {
        DataCategoryStruct dataCategoryStruct = super.getDataCategoryStruct(data);

        Object obj = super.getHandler(globalData, dataCategoryStruct, null);
        return new RunResult(extractValue(obj, data));
    }

    private Value extractValue(Object obj, KeyValueCollectorData data) throws CoreException {
        Object r = KeyUtil.getKey(obj, data.getField());

        ValueFuncData funcData = data.getFunc();
        if (Objects.nonNull(funcData)) {
            Object ret = valueFuncDo.func(r, funcData, data.getFormat());
            logger.info(String.format("old_value: %s  new_value: %s - keyExtractData: %s", r, ret, data));
            return ValueBuilder.buildValue(ret, funcData.getRetType(), data.getField(), data.getFormat());
        }
        return ValueBuilder.buildValue(r, data.getValueType(), data.getField(), data.getFormat());
    }

}
