package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyCalculatorData;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.StrategyModelEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 策略集
 * @Author vgbhfive
 * @Date 2025/12/8 11:39
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.STRATEGY)
public class StrategyCalculator extends BaseCalculator<StrategyCalculatorData> {

    private static final Logger logger = LoggerFactory.getLogger(StrategyCalculator.class);

    @Override
    public Value doValue(GlobalData globalData, Record record, StrategyCalculatorData data) {
        StrategyModelEnum strategyModel = StrategyModelEnum.getInstance(data.getModel());
        Value value = null;
        switch (strategyModel) {
            case SERIAL:
                value = serial(globalData, record, data.getStrategyDataList());
                break;
            case PARALLEL:
                value = parallel(globalData, record, data.getStrategyDataList());
                break;
            default:
                value = Decision.REJECT.getV();
                logger.error("strategy error run model: %s", data.getModel());
                break;
        }
        return value;
    }

    /**
     * TODO
     * @param globalData
     * @param record
     * @param calculatorDataList
     * @return
     */
    private Value serial(GlobalData globalData, Record record, List<BaseCalculatorData> calculatorDataList) {

        return null;
    }

    /**
     * TODO
     * @param globalData
     * @param record
     * @param calculatorDataList
     * @return
     */
    private Value parallel(GlobalData globalData, Record record, List<BaseCalculatorData> calculatorDataList) {

        return null;
    }

}
