package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyTreeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 12:20
 */
@Service
@CoreService(dataType = DataTypeEnum.CALCULATOR, serviceType = ServiceTypeEnum.RULE_TREE)
public class RuleTreeCalculator extends BaseCalculator<StrategyTreeData> {

    /**
     * TODO
     * @param globalData
     * @param record
     * @param data
     * @return
     * @throws CoreException
     */
    @Override
    public Value doValue(GlobalData globalData, Record record, StrategyTreeData data) throws CoreException {
        return null;
    }

}
