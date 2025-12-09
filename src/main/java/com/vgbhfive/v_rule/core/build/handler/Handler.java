package com.vgbhfive.v_rule.core.build.handler;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.exception.CoreException;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:34
 */
public interface Handler<T> {

    RunResult getValue(GlobalData globalData, T data) throws CoreException;

    /**
     * 获取计算逻辑描述
     * @return
     */
    String getDesc(T data);

    /**
     * 获取计算逻辑的key
     * @return
     */
    String getKey(T data);

}
