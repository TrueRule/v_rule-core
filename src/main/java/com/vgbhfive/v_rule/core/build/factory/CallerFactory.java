package com.vgbhfive.v_rule.core.build.factory;

import com.vgbhfive.v_rule.core.build.caller.DataCaller;
import com.vgbhfive.v_rule.core.common.aop.CallerService;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:31
 */
public class CallerFactory {

    private static Map<String, DataCaller> callerMap = new HashMap<>();

    public static DataCaller getCaller(String sourceFrom, String sourceType) {
        String key = getKey(sourceFrom, sourceType);
        DataCaller dataCaller = callerMap.get(key);
        if (Objects.isNull(dataCaller)) {
            dataCaller = callerMap.get(getKey(sourceFrom, "default"));
        }
        if (Objects.isNull(dataCaller)) {
            dataCaller = callerMap.get(getKey("default", "default"));
        }
        return dataCaller;
    }

    public static void register(CallerService callerService, DataCaller dataCaller) {
        String key = getKey(callerService.sourceFrom(), callerService.sourceType());
        callerMap.put(key, dataCaller);
    }

    public static Map<String, DataCaller> getCallerMap() {
        return CallerFactory.callerMap;
    }

    private static String getKey(String sourceFrom, String sourceType) {
        return String.format("%s_%s", sourceFrom, sourceType);
    }

}
