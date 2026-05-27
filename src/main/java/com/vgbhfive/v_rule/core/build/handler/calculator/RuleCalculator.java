package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 规则
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.RULE)
public class RuleCalculator extends BaseCalculator<StrategyData> {

    private static final Logger logger = LoggerFactory.getLogger(RuleCalculator.class);

    @Override
    public Value doValue(GlobalData globalData, Record record, StrategyData data) throws CoreException {
        Data baseData = data.getData();
        try {
            RunResult runResult = HandlerFactory.getHandler(baseData.getDataType(), baseData.getServiceType()).
                    getValue(globalData, baseData);
            Value value = runResult.getValue();
            record.addSubNodeResult(runResult.getRecord());
            record.setHitRule(Objects.isNull(runResult.getRecord()) ? baseData.getKey() : runResult.getRecord().getHitRule());
            if (Objects.isNull(value)) {
                record.setDesc(String.format("%s is null, reject!", baseData.getDesc()));
                record.setResult(Decision.REJECT.getV());
                return Decision.REJECT.getV();
            }
            globalData.setRuleList(record.getId());
            Decision d = data.getExpression().getDecision(value, globalData);
            record.setResult(d.getV());
            record.setDesc(String.format("%s = %s，%s", baseData.getDesc(), value, data.getExpression()));
            return d.getV();
        } catch (Exception e) {
            // 异常降级策略
            switch (data.getType()) {
                case ERROR_ACCEPT:
                    return Decision.ACCEPT.getV();
                case ERROR_REJECT:
                    return Decision.REJECT.getV();
                case NO_PROCESS:
                default:
                    throw e;
            }
        }
    }
}
