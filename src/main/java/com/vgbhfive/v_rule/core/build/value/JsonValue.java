package com.vgbhfive.v_rule.core.build.value;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.common.enums.ValueType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:38
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class JsonValue extends Value {

    private Object value;

    @Override
    public boolean doGetBooleanValue() {
        super.error(ValueType.JSON);
        return false;
    }

    @Override
    public String doGetStringValue() {
        return new Gson().toJson(value);
    }

    @Override
    public Object doGetObjectValue() {
        return value;
    }

    @Override
    public double doGetNumberValue() {
        super.error(ValueType.JSON);
        return Double.NaN;
    }

    @Override
    public Date doGetDateValue(String pattern) {
        super.error(ValueType.JSON);
        return null;
    }

    @Override
    public boolean isIn(Value value) {
//        RiskLogger.warn("json Value can not do is in");
        return false;
    }

    @Override
    public boolean isNotIn(Value value) {
//        RiskLogger.warn("json Value can not do is not in");
        return false;
    }

    @Override
    public boolean isInRange(Value value) {
//        RiskLogger.warn("json Value can not do is in range");
        return false;
    }

    @Override
    public boolean equals(Value value) {
        return this.value.equals(value.doGetObjectValue());
    }

    @Override
    public int compare(Value value) {
        throw new ClassCastException(String.format("json value:[%s] can not be compare", value));
    }

    @Override
    public boolean contain(Value value) {
//        RiskLogger.warn("json Value can not do contain");
        return false;
    }

    @Override
    public boolean notContain(Value value) {
//        RiskLogger.warn("json Value can not do not contain");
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

}
