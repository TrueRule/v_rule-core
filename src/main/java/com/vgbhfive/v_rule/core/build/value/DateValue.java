package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.common.enums.ValueType;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:39
 */
public class DateValue extends Value {

    private Date value;

    private String pattern;

    @Override
    public boolean doGetBooleanValue() {
        super.error(ValueType.DATE);
        return false;
    }

    @Override
    public String doGetStringValue() {
        if (Objects.isNull(value)) {
            return "null";
        }
        return value.toString();
    }

    @Override
    public Object doGetObjectValue() {
        return this.value;
    }

    @Override
    public double doGetNumberValue() {
        return Double.NaN;
    }

    @Override
    public Date doGetDateValue(String pattern) {
        return this.value;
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
//        RiskLogger.warn("date Value:[%s] can not do range-compare", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean equals(Value value) {
        if (value.isTypeOf(ValueType.DATE)) {
            return this.equals(value);
        }
        return false;
    }

    @Override
    public int compare(Value value) {
        throw new ClassCastException(String.format("%s can not be compare", value));
    }

    @Override
    public boolean contain(Value value) {
//        RiskLogger.warn("date Value:[%s] can not do contain", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean notContain(Value value) {
//        RiskLogger.warn("date Value:[%s] can not do contain", this.doGetStringValue());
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

    public DateValue(Object value, String pattern) {
        if (value instanceof Date) {
            this.value = (Date) value;
        } else if (value instanceof String) {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            try {
                this.value = sdf.parse(value.toString());
            } catch (ParseException e) {
//                RiskLogger.error("get date value error, value:{}, pattern:{}", value, pattern, e);
                this.value = null;
            }
        }
        this.pattern = pattern;
        super.setValueType(ValueType.DATE);
    }

}
