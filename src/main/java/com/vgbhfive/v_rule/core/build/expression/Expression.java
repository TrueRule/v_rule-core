package com.vgbhfive.v_rule.core.build.expression;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.NullValue;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.Method;
import lombok.Getter;
import lombok.Setter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:23
 */
@Getter
@Setter
public class Expression implements DecisionExpression {

    private static final Logger logger = LoggerFactory.getLogger(Expression.class);

    private Compare compare;

    public Expression(Compare compare) {
        this.compare = compare;
    }

    @Override
    public Decision getDecision(Value target, GlobalData globalData) throws CoreException {
        Value compareValue = this.compare.getCompareValue(globalData);
        Decision finalDecision = this.compare.getFinalDecision();
        Method method = this.compare.getMethod();

        Decision d = null;
        try {
            d = this.calcDecision(target, compareValue, method, finalDecision);
        } catch (Exception e) {
            return defaultDecision(finalDecision);
        }
        return d;
    }

    @Override
    public RunResult getValueDecision(Value target, GlobalData globalData) throws CoreException {
        Value comparedValue = this.compare.getCompareValue(globalData);
        RunResult runResult = this.compare.getFinalValue(globalData);
        Method method = this.compare.getMethod();

        Value value = this.calcDecisionValue(target, comparedValue, method, runResult.getValue());
        return new RunResult(value, runResult.getRecord());
    }


    @Override
    public String toString() {
        return String.format("%s %s 则 %s",
                this.compare.getMethod().getDesc(),
                ("dataSource".equals(this.compare.getCompareValueType())) ?
                        this.compare.getBaseCollectorData().getKey() :
                        this.compare.getCompareValue().doGetStringValue(),
                this.compare.getFinalDecision().getDesc());
    }

    private Decision calcDecision(Value target, Value compareValue, Method method, Decision finalDecision) {
        logger.info("target: " + target + ", value: " + compareValue + ", method: " + method + ", final: " + finalDecision);
        switch (method) {
            case IN:
                if (target.isIn(compareValue)) {
                    return finalDecision;
                }
                break;
            case NOT_IN:
                if (target.isNotIn(compareValue)) {
                    return finalDecision;
                }
                break;
            case EMPTY:
                if(target.isEmpty(compareValue)){
                    return finalDecision;
                }
                break;
            case NOT_EMPTY:
                if(target.isNotEmpty(compareValue)){
                    return finalDecision;
                }
                break;
            case EQUAL:
                if(target.equals(compareValue)){
                    return finalDecision;
                }
                break;
            case NOT_EQUAL:
                if(!target.equals(compareValue)){
                    return finalDecision;
                }
                break;
            case GREAT_THEN:
                if(target.compare(compareValue) > 0) {
                    return finalDecision;
                }
                break;
            case GREAT_EQUAL:
                if(target.compare(compareValue) >= 0){
                    return finalDecision;
                }
                break;
            case LESS_THEN:
                if(target.compare(compareValue) < 0){
                    return finalDecision;
                }
                break;
            case LESS_EQUAL:
                if(target.compare(compareValue) <= 0){
                    return finalDecision;
                }
                break;
            case BETWEEN:
                if(target.isInRange(compareValue)){
                    return finalDecision;
                }
                break;
            case EMPTY_RUN:
                return Decision.ACCEPT;
            case CONTAIN:
                if (target.contain(compareValue)) {
                    return finalDecision;
                }
                break;
            case NOT_CONTAIN:
                if (target.notContain(compareValue)) {
                    return finalDecision;
                }
                break;
        }
        return defaultDecision(finalDecision);
    }

    private Value calcDecisionValue(Value target, Value compareValue, Method method, Value finalValue) {
        switch (method) {
            case IN:
                if (target.isIn(compareValue)) {
                    return finalValue;
                }
                break;
            case NOT_IN:
                if (target.isNotIn(compareValue)) {
                    return finalValue;
                }
                break;
            case EMPTY:
                if(target.isEmpty(compareValue)){
                    return finalValue;
                }
                break;
            case NOT_EMPTY:
                if(target.isNotEmpty(compareValue)){
                    return finalValue;
                }
                break;
            case EQUAL:
                if(target.equals(compareValue)){
                    return finalValue;
                }
                break;
            case NOT_EQUAL:
                if(!target.equals(compareValue)){
                    return finalValue;
                }
                break;
            case GREAT_THEN:
                if(target.compare(compareValue) > 0) {
                    return finalValue;
                }
                break;
            case GREAT_EQUAL:
                if(target.compare(compareValue) >= 0){
                    return finalValue;
                }
                break;
            case LESS_THEN:
                if(target.compare(compareValue) < 0){
                    return finalValue;
                }
                break;
            case LESS_EQUAL:
                if(target.compare(compareValue) <= 0){
                    return finalValue;
                }
                break;
            case BETWEEN:
                if(target.isInRange(compareValue)){
                    return finalValue;
                }
                break;
            case EMPTY_RUN:
                return finalValue;
            case CONTAIN:
                if (target.contain(compareValue)) {
                    return finalValue;
                }
                break;
            case NOT_CONTAIN:
                if (target.notContain(compareValue)) {
                    return finalValue;
                }
                break;
        }
        return NullValue.NULL_Value;
    }

    private Decision defaultDecision(Decision d) {
        switch (d) {
            case ACCEPT:
                return Decision.REJECT;
            case REJECT:
            case REVIEW:
                return Decision.ACCEPT;
        }
        return Decision.ACCEPT;
    }

}
