package com.vgbhfive.v_rule.core.build.handler.collector.func;

import org.apache.logging.log4j.util.Strings;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 16:21
 */
@Service
public class NumFuncCalcDo extends AbstractFuncCalcDo {

    @Override
    public Object[] parseParams(String funcName, String funcParams, Object value, String pattern) {
        String[] params = Strings.isBlank(funcParams) ? new String[0] : funcParams.split(",");
        Object[] args = new Object[params.length + 1];
        if (value instanceof Long) {
            args[0] = value;
        } else {
            args[0] = Long.parseLong(String.valueOf(value).split("\\.")[0]);
        }

        for (int i = 0; i < params.length; i++) {
            args[i+1] = Long.parseLong(params[i].split("\\.")[0]);
        }
        return args;
    }

}
