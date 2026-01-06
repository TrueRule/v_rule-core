package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.build.exception.TypeErrorException;
import com.vgbhfive.v_rule.core.common.enums.ValueType;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 11:20
 */
@Getter
@Setter
public class StringValue extends Value {

    private String value;

    @Override
    public boolean doGetBooleanValue() {
        String lowerCase = this.value.toLowerCase();
        if (this.value.isEmpty() || lowerCase.equals("false") || lowerCase.equals("f") || lowerCase.equals("reject")) {
            return false;
        } else {
            return true;
        }
    }

    @Override
    public String doGetStringValue() {
        return this.value;
    }

    @Override
    public Object doGetObjectValue() {
        return this.value;
    }

    @Override
    public double doGetNumberValue() {
        try {
            return Double.parseDouble(this.value);
        } catch (NumberFormatException e) {
            return Double.NaN;
        }
    }

    @Override
    public Date doGetDateValue(String pattern) {
        try {
            return new SimpleDateFormat(pattern).parse(this.value);
        } catch (ParseException e) {
            return null;
        }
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
        if (value.getValueType() == ValueType.STRING) {
            return value.doGetStringValue().contains(this.value);
        }
        return this.equals(value);
    }

    @Override
    public boolean isNotIn(Value value) {
        return !this.isEmpty(value);
    }

    @Override
    public boolean isInRange(Value value) {
        try {
            double d = Double.parseDouble(this.value);
            switch (value.getValueType()) {
                case INT_RANGE:
                    IntRangeValue intRangeValue = (IntRangeValue) value;
                    return d >= intRangeValue.getFrom() && d <= intRangeValue.getTo();
                case LONG_RANGE:
                    LongRangeValue longRangeValue = (LongRangeValue) value;
                    return d >= longRangeValue.getFrom() && d <= longRangeValue.getTo();
                case DOUBLE_RANGE:
                    DoubleRangeValue doubleRangeValue = (DoubleRangeValue) value;
                    return d >= doubleRangeValue.getFrom() && d <= doubleRangeValue.getTo();
                default:
                    return false;
            }
        } catch (NumberFormatException e) {
//            RiskLogger.warn("string value can not do equals with value type:[%s]", value.getValueType());
        }

        return false;
    }

    @Override
    public boolean equals(Value value) {
        switch (value.getValueType()) {
            case INT:
            case DOUBLE:
                double d;
                try {
                    d = Double.parseDouble(this.value);
                } catch (NumberFormatException e) {
                    return false;
                }
                return d == value.doGetNumberValue();
            case LONG:
                long l;
                try {
                    l = Long.parseLong(this.value);
                } catch (NumberFormatException e) {
                    return false;
                }
                return l == ((LongValue) value).getValue();
            case BOOLEAN:
                boolean booleanValue = value.doGetBooleanValue();
                boolean objTrue = this.value.equals("t") || this.value.equals("true") || this.value.equals("accept");
                boolean objFalse = this.value.length() == 0 || this.value.equals("f") || this.value.equals("false") || this.value.equals("reject");
                return objTrue && booleanValue || objFalse && !booleanValue;
            case STRING:
                return this.value.equals(value.doGetStringValue());
            case NULL:
                return this.judgeIsNull();
            case LIST:
                ListValue listValue = (ListValue) value;
                return this.doGetListValue().containsAll(listValue.getValueList())
                        && listValue.getValueList().containsAll(this.doGetListValue());
            default:
//                RiskLogger.warn("string value can not do equals with value type:[%s]", value.getValueType());
                return false;
        }
    }

    @Override
    public int compare(Value value) {
        switch (value.getValueType()) {
            case INT:
            case DOUBLE:
            case BOOLEAN:
            case STRING:
                if (Double.isNaN(this.doGetNumberValue())) {
                    throw new ClassCastException(String.format("%s can not be compare", this));
                } else if (Double.isNaN(value.doGetNumberValue())) {
                    throw new ClassCastException(String.format("%s can not be compare", value));
                }
                return Double.compare(this.doGetNumberValue(), value.doGetNumberValue());
            case LONG:
                long l;
                try {
                    l = Long.parseLong(this.value);
                } catch (NumberFormatException e) {
                    throw new ClassCastException(String.format("%s can not be compare", this));
                }
                return Long.compare(l, ((LongValue) value).getValue());
            default:
                throw new TypeErrorException("string Value can not compare to type:" + value.getValueType());
        }
    }

    @Override
    public boolean contain(Value value) {
        switch (value.getValueType()) {
            case INT:
            case DOUBLE:
            case LONG:
            case STRING:
                return this.value.contains(value.doGetStringValue());
            default:
//                RiskLogger.warn("string Value can not do contain to type:" + value.getValueType());
                return false;
        }
    }

    @Override
    public boolean notContain(Value value) {
        switch (value.getValueType()) {
            case INT:
            case DOUBLE:
            case LONG:
            case STRING:
                return !this.value.contains(value.doGetStringValue());
            default:
//                RiskLogger.warn("string Value can not do not contain to type:" + value.getValueType());
                return false;
        }
    }

    @Override
    public boolean isEmpty(Value value) {
        return StringUtils.isBlank(this.value);
    }

    @Override
    public boolean isNotEmpty(Value value) {
        return StringUtils.isNotBlank(this.value);
    }

    public StringValue(String value) {
        this.value = value;
        super.setValueType(ValueType.STRING);
    }

}
