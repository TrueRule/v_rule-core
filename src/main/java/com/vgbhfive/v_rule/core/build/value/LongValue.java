package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.build.exception.TypeErrorException;
import com.vgbhfive.v_rule.core.common.enums.ValueType;
import com.vgbhfive.v_rule.core.common.utils.StringUtil;
import lombok.Getter;

import java.util.Date;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:26
 */
@Getter
public class LongValue extends Value {

    private long value;

    @Override
    public boolean doGetBooleanValue() {
        return value != 0;
    }

    @Override
    public String doGetStringValue() {
        return StringUtil.toString(this.value);
    }

    @Override
    public Object doGetObjectValue() {
        return value;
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
        switch (value.getValueType()) {
            case INT_RANGE:
                IntRangeValue intRangeValue = (IntRangeValue) value;
                return this.value >= intRangeValue.getFrom() && this.value <= intRangeValue.getTo();
            case LONG_RANGE:
                LongRangeValue longRangeValue = (LongRangeValue) value;
                return this.value >= longRangeValue.getFrom() && this.value <= longRangeValue.getTo();
            default:
//                RiskLogger.warn("compare value type is not range:%s", value.doGetStringValue());
                return false;
        }
    }

    @Override
    public boolean equals(Value value) {
        switch (value.getValueType()) {
            case INT:
                IntValue intValue = (IntValue) value;
                return this.value == intValue.getValue();
            case LONG:
                LongValue longValue = (LongValue) value;
                return this.value == longValue.getValue();
            case STRING:
                long l;
                try {
                    l = Long.parseLong(((StringValue) value).getValue());
                } catch (NumberFormatException e) {
                    return false;
                }
                return this.value == l;
            case BOOLEAN:
                return (this.value != 0) == value.doGetBooleanValue();
            default:
//                RiskLogger.warn("long value can not do equals with value type:[%s]", value.getValueType());
                return false;
        }
    }

    @Override
    public int compare(Value value) {
        if (Objects.isNull(value)) {
            throw new NullPointerException("Value can not compare to null");
        }
        switch (value.getValueType()) {
            case INT:
                IntValue intValue = (IntValue) value;
                return Long.compare(this.value, intValue.getValue());
            case LONG:
                LongValue longValue = (LongValue) value;
                return Long.compare(this.value, longValue.getValue());
            case STRING:
                long l;
                try {
                    l = Long.parseLong(((StringValue) value).getValue());
                } catch (NumberFormatException e) {
                    throw new ClassCastException(String.format("%s can not be compare", this));
                }
                return Long.compare(this.value, l);
            case BOOLEAN:
                BooleanValue booleanValue = (BooleanValue) value;
                return Long.compare(this.value, booleanValue.getValue() ? 1 : 0);
            default:
                throw new TypeErrorException("long Value can not compare to type:" + value.getValueType());
        }
    }

    @Override
    public boolean contain(Value value) {
//        RiskLogger.warn("long Value[%s] can not do contain", this.doGetStringValue());
        return false;
    }

    @Override
    public boolean notContain(Value value) {
//        RiskLogger.warn("long Value[%s] can not do contain", this.doGetStringValue());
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

    public LongValue(long value) {
        this.value = value;
        super.setValueType(ValueType.LONG);
    }

}
