package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:32
 */
@Getter
@AllArgsConstructor
public enum Mode {

    AND("AND"),
    OR("OR");

    String key;

    public static Mode getInstance(String key) {
        for (Mode mode : Mode.values()) {
            if (key.equals(mode.getKey())) {
                return mode;
            }
        }
        return null;
    }

}
