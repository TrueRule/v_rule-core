package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.common.enums.ValueType;
import com.vgbhfive.v_rule.core.common.utils.StringUtil;
import lombok.Getter;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:21
 */
@Getter
public class DoubleRangeValue extends Value {

    private double from;

    private double to;

    @Override
    public boolean doGetBooleanValue() {
        super.error(ValueType.DOUBLE_RANGE);
        return false;
    }

    @Override
    public String doGetStringValue() {
        return String.format("[%s,%s]", StringUtil.toString(this.from), StringUtil.toString(this.to));
    }

    @Override
    public Object doGetObjectValue() {
        return this.doGetStringValue();
    }

    @Override
    public double doGetNumberValue() {
        return Double.NaN;
    }

    @Override
    public Date doGetDateValue(String pattern) {
        return null;
    }

    @Override
    public boolean isIn(Value value) {
//        RiskLogger.warn("double range Value[%s] can not do in", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean isNotIn(Value value) {
//        RiskLogger.warn("double range Value[%s] can not do not in", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean isInRange(Value value) {
//        RiskLogger.warn("double range Value:[%s] can not do range-compare", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean equals(Value value) {
//        RiskLogger.warn("double range Value[%s] can not do equals", this.doGetStringValue());
        return false;
    }

    @Override
    public int compare(Value value) {
        throw new ClassCastException(String.format("%s can not be compare", value));
    }

    @Override
    public boolean contain(Value value) {
//        RiskLogger.warn("double range Value[%s] can not do contain", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean notContain(Value value) {
//        RiskLogger.warn("double range Value[%s] can not do not contain", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean isEmpty(Value value) {
        return this.judgeIsNull();
    }

    @Override
    public boolean isNotEmpty(Value value) {
        return !this.judgeIsNull();
    }

    public DoubleRangeValue(double from, double to) {
        this.from = from;
        this.to = to;
        super.setValueType(ValueType.DOUBLE_RANGE);
    }

}
