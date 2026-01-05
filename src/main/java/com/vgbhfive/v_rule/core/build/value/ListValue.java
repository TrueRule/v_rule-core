package com.vgbhfive.v_rule.core.build.value;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:05
 */
@Getter
@Setter
public class ListValue extends Value {

    private List<Value> valueList;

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
}
