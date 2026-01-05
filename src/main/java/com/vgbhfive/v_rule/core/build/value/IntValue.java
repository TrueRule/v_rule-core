package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.common.enums.ValueType;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:36
 */
public class IntValue extends Value {

    private int value;

    @Override
    public boolean doGetBooleanValue() {
        return false;
    }

    @Override
    public String doGetStringValue() {
        return "";
    }

    @Override
    public Object doGetObjectValue() {
        return null;
    }

    @Override
    public double doGetNumberValue() {
        return 0;
    }

    @Override
    public Date doGetDateValue(String pattern) {
        return null;
    }

    @Override
    public boolean isIn(Value value) {
        return false;
    }

    @Override
    public boolean isNotIn(Value value) {
        return false;
    }

    @Override
    public boolean isInRange(Value value) {
        return false;
    }

    @Override
    public boolean equals(Value value) {
        return false;
    }

    @Override
    public int compare(Value value) {
        return 0;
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
        return false;
    }

    @Override
    public boolean isNotEmpty(Value value) {
        return false;
    }

    public IntValue(int value) {
        this.value = value;
        super.setValueType(ValueType.INT);
    }

}
