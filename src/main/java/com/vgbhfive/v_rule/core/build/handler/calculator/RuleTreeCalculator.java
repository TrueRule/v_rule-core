package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyTreeData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyTreeDetailData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import jep.Run;
import org.mockito.Mock;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 12:20
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.RULE_TREE)
public class RuleTreeCalculator extends BaseCalculator<StrategyTreeData> {

    /**
     * @param globalData
     * @param record
     * @param data
     * @return
     * @throws CoreException
     */
    @Override
    public Value doValue(GlobalData globalData, Record record, StrategyTreeData data) throws CoreException {
        StrategyTreeDetailData sortDetail = data.getSortDetail();
        Map<String, BaseCalculatorData> baseCalculatorDataMap = data.getBaseCalculatorDataMap();

        globalData.setRuleList(data.getKey());
        return execDetails(data.getMode(), record, new ArrayList<>(), globalData, sortDetail, baseCalculatorDataMap);
    }

    private Value execDetails(Mode mode, Record record, List<RunResult> values, GlobalData globalData,
                              StrategyTreeDetailData start, Map<String, BaseCalculatorData> rules) throws CoreException {
        List<StrategyTreeDetailData> useDetails = start.getSortDetails();
        for (StrategyTreeDetailData detail : useDetails) {
            RunResult runResult = null;
            switch (detail.getType()) {
                case "rule":
                    BaseCalculatorData baseData = rules.get(detail.getRuleNo());
                    runResult = HandlerFactory.getHandler(baseData.getDataType(), baseData.getServiceType()).
                            getValue(globalData, baseData);
                    break;
                case "rule_set":
                    BaseCalculatorData baseSetData = rules.get(detail.getRuleNo());
                    runResult = HandlerFactory.getHandler(baseSetData.getDataType(), baseSetData.getServiceType()).
                            getValue(globalData, baseSetData);
                    break;
                case "rule_tree":
                    StrategyTreeData strategyTreeData = (StrategyTreeData) rules.get(detail.getRuleNo());
                    runResult = HandlerFactory.getHandler(strategyTreeData.getDataType(), strategyTreeData.getServiceType()).
                            getValue(globalData, strategyTreeData);
                    break;
                case "and":
                case "or":
                    Mode tmpMode = "or".equalsIgnoreCase(detail.getType()) ? Mode.OR : Mode.AND;
                    Record tmpRecord = new Record(detail.getSortDetails().get(0).getRuleNo(), detail.getType());
                    Value tmpValue = this.execDetails(tmpMode, tmpRecord, new ArrayList<>(), globalData, detail, rules);
                    runResult = new RunResult(tmpValue, tmpRecord);
                    break;
                default:
                    throw new CoreException(-199, "不支持的type");
            }

            record.addSubNodeResult(runResult.getRecord());
            Value v = runResult.getValue();
            values.add(runResult);
            // AND 模式
            if (mode == Mode.AND && !v.equals(Decision.ACCEPT.getV())) {
                record.setResult(v).setDesc(runResult.getRecord().getDesc());
                // 返回最深层次原因
                record.setHitRule(runResult.getRecord().getHitRule());
                return v;
            }
        }

        // OR 模式
        if (mode == Mode.OR) {
            boolean isReject = false;
            RunResult reviewRunResult = values.get(0);
            RunResult rejectRunResult = values.get(0);
            for (RunResult result : values) {
                Value a = result.getValue();
                if (a.equals(Decision.ACCEPT.getV())) {
                    // accept
                    record.setResult(Decision.ACCEPT.getV());
                    record.setDesc(String.format("规则树通过(%s)", mode));
                    record.setHitRule(result.getRecord().getHitRule());
                    return Decision.ACCEPT.getV();
                } else if (a.equals(Decision.REJECT.getV())) {
                    // reject
                    isReject = true;
                    rejectRunResult = result;
                } else {
                    // review
                    reviewRunResult = result;
                }
            }

            if (isReject) {
                record.setResult(Decision.REJECT.getV());
                record.setDesc(String.format("规则树拒绝(%s)", mode));
                record.setHitRule(rejectRunResult.getRecord().getHitRule());
                return Decision.REJECT.getV();
            } else {
                record.setResult(Decision.REVIEW.getV());
                record.setDesc(String.format("规则树人审(%s)", mode));
                record.setHitRule(reviewRunResult.getRecord().getHitRule());
                return Decision.REVIEW.getV();
            }
        }

        record.setResult(Decision.ACCEPT.getV());
        record.setDesc(String.format("规则树通过(%s)", mode));
        return Decision.ACCEPT.getV();
    }

}
