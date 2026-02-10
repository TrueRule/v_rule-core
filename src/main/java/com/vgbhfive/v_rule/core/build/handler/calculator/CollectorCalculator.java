package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.calculator.CollectorCalculatorData;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.handler.Handler;
import com.vgbhfive.v_rule.core.build.value.NullValue;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 采集数据，连接calculator 和collector
 * @Author vgbhfive
 * @Date 2025/12/9 11:55
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.COLLECT)
public class CollectorCalculator extends BaseCalculator<CollectorCalculatorData> {

    private static final Logger logger = LoggerFactory.getLogger(CollectorCalculator.class);

    @Override
    public Value doValue(GlobalData globalData, Record record, CollectorCalculatorData data) {
        BaseCollectorData collectorData = data.getCollectorData();
        logger.info("collect - dataType: " + collectorData.getDataType() + ", serviceType: " +  collectorData.getServiceType());
        Handler calculator = HandlerFactory.getHandler(collectorData.getDataType(), collectorData.getServiceType());
        try {
            RunResult runResult = calculator.getValue(globalData, collectorData);
            Record subRecord = runResult.getRecord();
            if (Objects.isNull(subRecord)) {
                record.addSubNodeResult(subRecord);
            }
            record.setResult(runResult.getValue().doGetStringValue());
            record.setDesc(data.getDesc());
            return runResult.getValue();
        } catch (CoreException e) {
            Record subRecord = new Record(data.getKey(), calculator.getClass().getSimpleName());
            subRecord.setDesc(e.getMessage()).setResult(NullValue.NULL_Value);
            record.addSubNodeResult(subRecord);
        }
        return NullValue.NULL_Value;
    }

}
