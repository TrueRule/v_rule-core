package com.vgbhfive.v_rule.core.build.handler.collector.func;

import com.vgbhfive.v_rule.core.build.exception.CoreException;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 16:14
 */
public interface BaseFuncCalcDo {

    Object checkParamsAndGetResult(String funcName, String funcParams, Object value, String pattern) throws CoreException;

    /**
     * 解析参数
     * @param funcName
     * @param funcParams
     * @param value
     * @return
     */
    Object[] parseParams(String funcName, String funcParams, Object value, String pattern);

}
