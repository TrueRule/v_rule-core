package com.vgbhfive.v_rule.core.build.expression;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.Decision;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:22
 */
public interface DecisionExpression {

    /**
     * 最终结果
     * @param target
     * @param globalData
     * @return
     */
    Decision getDecision(Value target, GlobalData globalData) throws CoreException;

    /**
     * 返回结果值
     * @param target
     * @param globalData
     * @return
     */
    RunResult getValueDecision(Value target, GlobalData globalData) throws CoreException;

}
