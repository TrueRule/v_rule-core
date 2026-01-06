package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.common.enums.ValueType;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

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
        super.error(ValueType.LIST);
        return false;
    }

    @Override
    public String doGetStringValue() {
        return valueList.stream().map(Value::doGetStringValue).collect(Collectors.joining(","));
    }

    @Override
    public Object doGetObjectValue() {
        return this.doGetStringValue();
    }

    public List<Object> doGetTrueObjectValue() {
        List<Object> data = new LinkedList<>();
        for (Value value : this.valueList) {
            if (value.getValueType().equals(ValueType.LIST)) {
                data.add(((ListValue) value).doGetTrueObjectValue());
            } else {
                data.add(value.doGetObjectValue());
            }
        }
        return data;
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
            return value.doGetListValue().containsAll(this.valueList);
        }
        return this.equals(value);
    }

    @Override
    public boolean isNotIn(Value value) {
        return !this.isIn(value);
    }

    @Override
    public boolean isInRange(Value value) {
//        RiskLogger.warn("list Value can not do range-compare");
        return false;
    }

    @Override
    public boolean equals(Value value) {
        return this.valueList.containsAll(value.doGetListValue()) && value.doGetListValue().containsAll(this.valueList);
    }

    @Override
    public int compare(Value value) {
        throw new ClassCastException(String.format("%s can not be compare", value));
    }

    @Override
    public boolean contain(Value value) {
        for (Value fromValue : this.valueList) {
            if (fromValue.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean notContain(Value value) {
        return !this.contain(value);
    }

    @Override
    public boolean isEmpty(Value value) {
        return Objects.isNull(this.valueList) || this.valueList.isEmpty();
    }

    @Override
    public boolean isNotEmpty(Value value) {
        return !this.isEmpty(value);
    }

    public ListValue(List<Value> valueList) {
        this.valueList = valueList;
        super.setValueType(ValueType.LIST);
    }

}
