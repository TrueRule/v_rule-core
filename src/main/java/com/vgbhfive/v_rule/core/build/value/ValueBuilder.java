package com.vgbhfive.v_rule.core.build.value;

import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 17:13
 */
public class ValueBuilder {

    public static Value buildValue(String str) {
        if (Objects.isNull(str)) {
            return NullValue.NULL_Value;
        }


        return null;
    }

}
