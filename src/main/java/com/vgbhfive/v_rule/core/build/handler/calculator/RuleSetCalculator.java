package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategySetData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 规则集
 * @Author vgbhfive
 * @Date 2025/12/8 11:40
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.RULE_SET)
public class RuleSetCalculator extends BaseCalculator<StrategySetData> {

    @Override
    public Value doValue(GlobalData globalData, Record record, StrategySetData data) throws CoreException {
        List<RunResult> values = new ArrayList<>();
        for (Data baseData : data.getBaseDataList()) {
            RunResult runResult = HandlerFactory.getHandler(baseData.getDataType(), baseData.getServiceType()).
                    getValue(globalData, baseData);
            Value value = runResult.getValue();
            record.addSubNodeResult(runResult.getRecord());
            values.add(runResult);

            // AND
            if (data.getMode().equals(Mode.AND) && !value.equals(Decision.ACCEPT.getV())) {
                record.setResult(value).setDesc(runResult.getRecord().getDesc());
                record.setHitRule(runResult.getRecord().getHitRule());
                return value;
            }
        }

        // OR
        if (data.getMode().equals(Mode.OR)) {
            RunResult A = values.get(0);
            RunResult B = values.get(1);
            Value a = A.getValue();
            Value b = B.getValue();
            record.setDesc(String.format("[%s] %s [%s]", A.getRecord().getDesc(), data.getMode(), B.getRecord().getDesc()));
            if (a.equals(Decision.ACCEPT.getV()) || b.equals(Decision.ACCEPT.getV())) {
                // accept
            } else if (a.equals(Decision.REJECT.getV()) || b.equals(Decision.REJECT.getV())) {
                // reject
                record.setHitRule(a.equals(Decision.REJECT.getV()) ? A.getRecord().getHitRule() : B.getRecord().getHitRule());
                record.setResult(Decision.REJECT.getV());
                return Decision.REJECT.getV();
            } else {
                // review
                record.setHitRule(a.equals(Decision.REVIEW.getV()) ? A.getRecord().getHitRule() : B.getRecord().getHitRule());
                record.setResult(Decision.REVIEW.getV());
                return Decision.REVIEW.getV();
            }
        }

        globalData.setRuleList(data.getKey());
        record.setDesc(String.format("ruleSet: %s accept", data.getKey()));
        record.setResult(Decision.ACCEPT.getV());
        return Decision.ACCEPT.getV();
    }

}
