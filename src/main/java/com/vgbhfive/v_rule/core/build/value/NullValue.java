package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.common.enums.ValueType;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 17:54
 */
public class NullValue extends Value {

    public final static Value NULL_Value = new NullValue();

    @Override
    public boolean doGetBooleanValue() {
        return false;
    }

    @Override
    public String doGetStringValue() {
        return "null";
    }

    @Override
    public Object doGetObjectValue() {
        return null;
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
        if (value.getValueType() == ValueType.LIST) {
            for (Value subValue : ((ListValue) value).getValueList()) {
                if (this.equals(subValue)) {
                    return true;
                }
            }
            return false;
        }
        return this.equals(value);
    }

    @Override
    public boolean isNotIn(Value value) {
        return !this.isIn(value);
    }

    @Override
    public boolean isInRange(Value value) {
        return false;
    }

    @Override
    public boolean judgeIsNull() {
        return true;
    }

    @Override
    public boolean equals(Value value) {
        return value.judgeIsNull();
    }

    @Override
    public int compare(Value value) {
        throw new ClassCastException(String.format("%s can not be compare", value));
    }

    @Override
    public boolean contain(Value value) {
        return false;
    }

    @Override
    public boolean notContain(Value value) {
        return false;
    }

    @Override
    public boolean isEmpty(Value value) {
        return true;
    }

    @Override
    public boolean isNotEmpty(Value value) {
        return false;
    }

    public NullValue() {
        super.setValueType(ValueType.NULL);
    }

}
