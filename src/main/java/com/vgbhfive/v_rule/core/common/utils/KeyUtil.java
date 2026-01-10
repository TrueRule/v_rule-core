package com.vgbhfive.v_rule.core.common.utils;

import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/1/11 1:03
 */
public class KeyUtil {

    /**
     * TODO
     * @param obj
     * @param key
     * @return
     */
    public static Object getKey(Object obj, String key) {
        Object r = obj;
        if (Objects.isNull(obj)) {
            throw new NullPointerException("obj can not be null");
        }
        if (Objects.isNull(key)) {
            throw new NullPointerException("key can not be null");
        }

        String[] keys = key.split("\\.");
        for (int i = 0; i < keys.length; i++) {

        }
        return r;
    }

}
