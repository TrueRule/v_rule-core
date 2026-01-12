package com.vgbhfive.v_rule.core.common.utils;

import com.alibaba.fastjson.JSON;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author: vgbhfive
 * @date: 2026/1/11 1:03
 */
public class KeyUtil {

    private static final Pattern ARRAY_PATTERN = Pattern.compile("(\\w+)\\[(\\-\\d+|\\d+)\\]");

    private static final Pattern ARRAY_FILTER_PATTERN = Pattern.compile("(\\w+)\\[(\\w+)=([\\w-+]+)\\]");

    /**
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
            String k = keys[i];
            int isList = -11;
            String filterKey = null;
            String filterVal = null;
            if (k.indexOf("[") > 0) {
                Matcher matcher = ARRAY_PATTERN.matcher(k);
                if (matcher.matches()) {
                    k = matcher.group(1);
                    isList = Integer.parseInt(matcher.group(2));
                } else {
                    Matcher filterMatcher = ARRAY_FILTER_PATTERN.matcher(k);
                    if (filterMatcher.matches()) {
                        k = filterMatcher.group(1);
                        filterKey = filterMatcher.group(2);
                        filterVal = filterMatcher.group(3);
                    }
                }
            }
            r = getByField(r, k);
            if (r == null) {
                return null;
            }
            if (isList > -11) {
                if (r instanceof String) {
                    try {
                        r = JSON.parseArray(r.toString());
                    } catch (Exception e) {
                    }
                }
                if (r instanceof List) {
                    List listR = (List) r;
                    if (isList == -1) {
                        r = listR;
                        if (i == keys.length - 2) {
                            List<Object> list = new ArrayList<>();
                            for (Object o : listR) {
                                list.add(getKey(o, keys[i + 1]));
                            }
                            return list;
                        }
                    }
                    // 避免下标越界
                    else if (isList < listR.size()) {
                        r = listR.get(isList);
                    } else {
                        return null;
                    }
                } else {
                    return null;
                }
            } else if (filterKey != null) {
                if (r instanceof String) {
                    try {
                        r = JSON.parseArray(r.toString());
                    } catch (Exception e) {
                    }
                }
                if (r instanceof List) {
                    List listR = (List) r;
                    boolean match = false;
                    for (Object item : listR) {
                        Object itemVal = getByField(item, filterKey);
                        if (itemVal != null && itemVal.toString().equals(filterVal)) {
                            match = true;
                            r = item;
                            break;
                        }
                    }
                    if (!match) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
        }
        return r;
    }

    private static Object getByField(Object obj, String key) {
        if (obj == null || key == null) return null;
        if (obj instanceof String) {
            try {
                obj = JSON.parseObject(obj.toString());
            } catch (Exception e) {
            }
        }
        if (obj instanceof Map) {
            Map m = (Map) obj;
            return m.get(key);
        } else {
            try {
                return obj.getClass().getField(key).get(obj);
            } catch (Exception e) {
            }
            if (key.length() > 1) {
                String methodName = String.format("get%s%s", key.substring(0, 1).toUpperCase(), key.substring(1));
                try {
                    Method method = obj.getClass().getMethod(methodName);
                    return method.invoke(obj);
                } catch (Exception e) {
                }
            }
            return null;
        }
    }

}
