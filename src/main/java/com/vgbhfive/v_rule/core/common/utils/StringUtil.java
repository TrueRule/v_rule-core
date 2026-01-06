package com.vgbhfive.v_rule.core.common.utils;

import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/6 10:49
 */
public class StringUtil {

    public static String toString(Object obj) {
        if (Objects.isNull(obj)) {
            return "null";
        }
        return obj.toString();
    }

}
