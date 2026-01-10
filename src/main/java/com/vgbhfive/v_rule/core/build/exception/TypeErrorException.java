package com.vgbhfive.v_rule.core.build.exception;

import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.ValueType;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 18:30
 */
public class TypeErrorException extends RuntimeException {

    private Value value;

    private ValueType errorType = null;

    private String msg = null;

    public TypeErrorException(String msg) {
        this.msg = msg;
    }

    public TypeErrorException(Value v, ValueType errorType) {
        this.value = v;
        this.errorType = errorType;
    }

}
