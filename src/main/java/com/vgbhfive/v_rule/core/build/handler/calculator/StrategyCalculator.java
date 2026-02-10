package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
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
    public Value doValue(GlobalData globalData, Record record, StrategyCalculatorData data) throws CoreException {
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
     * 串行计算策略集
     * @param globalData
     * @param record
     * @param calculatorDataList
     * @return
     */
    private Value serial(GlobalData globalData, Record record, List<BaseCalculatorData> calculatorDataList) throws CoreException {
        boolean isReview = false;
        for (BaseCalculatorData calculatorData : calculatorDataList) {
            RunResult runResult = HandlerFactory.getHandler(calculatorData.getDataType(), calculatorData.getServiceType()).
                    getValue(globalData, calculatorData);
            record.addSubNodeResult(runResult.getRecord());
            Value value = runResult.getValue();
            if (value.equals(Decision.REJECT.getV())) {
                record.setDesc(runResult.getRecord().getDesc());
                record.setHitRule(runResult.getRecord().getHitRule());
                return value;
            } else if (value.equals(Decision.REVIEW.getV())) {
                record.setDesc(runResult.getRecord().getDesc());
                record.setHitRule(runResult.getRecord().getHitRule());
                isReview = true;
            }
        }

        if (isReview) {
            return Decision.REVIEW.getV();
        }
        record.setDesc("strategy accept");
        return Decision.ACCEPT.getV();
    }

    /**
     * 并行计算策略集
     * @param globalData
     * @param record
     * @param calculatorDataList
     * @return
     */
    private Value parallel(GlobalData globalData, Record record, List<BaseCalculatorData> calculatorDataList) throws CoreException {
        boolean isReview = false;
        boolean isReject = false;
        for (BaseCalculatorData calculatorData : calculatorDataList) {
            logger.info("strategy - dataType: " + calculatorData.getDataType() + ", serviceType: " +  calculatorData.getServiceType());
            RunResult runResult = HandlerFactory.getHandler(calculatorData.getDataType(), calculatorData.getServiceType()).
                    getValue(globalData, calculatorData);
            Value value = runResult.getValue();
            record.setResult(value);
            record.addSubNodeResult(runResult.getRecord());
            if (value.equals(Decision.REJECT.getV()) && !isReject) {
                record.setDesc(runResult.getRecord().getDesc());
                record.setHitRule(runResult.getRecord().getHitRule());
                isReject = true;
            } else if (value.equals(Decision.REVIEW.getV())) {
                if (!isReject) {
                    record.setDesc(runResult.getRecord().getDesc());
                    record.setHitRule(runResult.getRecord().getHitRule());
                }
                isReview = true;
            }
        }

        if (isReject) {
            return Decision.REJECT.getV();
        }
        if (isReview) {
            return Decision.REVIEW.getV();
        }
        record.setDesc("strategy accept");
        record.setResult(Decision.ACCEPT.getV());
        return Decision.ACCEPT.getV();
    }

}
