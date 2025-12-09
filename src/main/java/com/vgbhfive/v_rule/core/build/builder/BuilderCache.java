package com.vgbhfive.v_rule.core.build.builder;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 12:08
 */
public class BuilderCache {

    public static <T> T checkCache(Class<T> c, String lineNo, String scene, Map<String, Map<String, Object>> cacheMap, String... args) {
        String lineScene = String.format("%s_%s", lineNo, scene);
        Object obj = null;
        if (cacheMap.containsKey(lineScene)) {
            String key = cacheKey(c, args);
            obj = cacheMap.get(lineScene).get(key);
        }
        if (Objects.isNull(obj)) {
            return null;
        }
        return (T) obj;
    }

    public static void addCache(Object obj, Class c, String lineNo, String scene, Map<String, Map<String, Object>> cacheMap, String... args) {
        if (Objects.isNull(obj)) {
            return;
        }
        String lineScene = String.format("%s_%s", lineNo, scene);
        String key = cacheKey(c, args);
        if (!cacheMap.containsKey(lineScene)) {
            Map<String, Object> tmp = new HashMap<>(64);
            tmp.put(key, obj);
        }
        cacheMap.get(lineScene).put(key, obj);
    }

    private static String cacheKey(Class c, String... args) {
        StringBuilder builder = new StringBuilder(c.getSimpleName());
        for (String s : args) {
            builder.append("-").append(s);
        }
        return builder.toString();
    }

}
