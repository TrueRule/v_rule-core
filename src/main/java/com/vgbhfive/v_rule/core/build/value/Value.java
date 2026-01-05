package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.build.exception.TypeErrorException;
import com.vgbhfive.v_rule.core.common.enums.ValueType;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 弱化Java 的强类型机制
 * @author: vgbhfive
 * @date: 2025/12/8 23:56
 */
@Setter
@Getter
public abstract class Value {

    public ValueType valueType;

    public abstract boolean doGetBooleanValue();

    public abstract String doGetStringValue();

    public abstract Object doGetObjectValue();

    public abstract double doGetNumberValue();

    public abstract Date doGetDateValue(String pattern);

    public abstract boolean isIn(Value value);

    public abstract boolean isNotIn(Value value);

    public abstract boolean isInRange(Value value);

    public boolean judgeIsNull() {
        return doGetStringValue().equals("null");
    }

    public abstract boolean equals(Value value);

    public abstract int compare(Value value);

    public abstract boolean contain(Value value);

    public abstract boolean notContain(Value value);

    public abstract boolean isEmpty(Value value);

    public abstract boolean isNotEmpty(Value value);

    public boolean isTypeOf(ValueType type) {
        return this.valueType.equals(type);
    }

    public List<Value> doGetListValue() {
        if (this.valueType != ValueType.LIST) {
            ArrayList<Value> list = new ArrayList<>();
            list.add(this);
            return list;
        }
        return ((ListValue) this).getValueList();
    }

    @Override
    public int hashCode() {
        return this.doGetStringValue().hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Value value = (Value) o;
        return this.equals(value);
    }

    @Override
    public String toString() {
        return this.doGetStringValue();
    }

    protected void error(ValueType errorType) {
        throw new TypeErrorException(this, errorType);
    }

}
