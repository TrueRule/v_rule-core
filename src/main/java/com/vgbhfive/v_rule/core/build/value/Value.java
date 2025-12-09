package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.common.enums.ValueType;

/**
 * 弱化Java 的强类型机制
 * @author: vgbhfive
 * @date: 2025/12/8 23:56
 */
public abstract class Value {

    private ValueType valueType;

    public abstract String doGetStringValue();

}
