package com.vgbhfive.v_rule.core.build.handler.collector.func;

import com.vgbhfive.v_rule.core.build.data.collector.ValueFuncData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 16:37
 */
@Service
public class ValueFuncDo {

    @Resource
    private NumFuncCalcDo numFuncCalcDo;

    /**
     * 数据源函数计算
     * @param r
     * @param dataManagerFunc
     * @param pattern
     * @return
     * @throws CoreException
     */
    public Object func(Object r, ValueFuncData dataManagerFunc, String pattern) throws CoreException {
        String funcType = dataManagerFunc.getType();
        String funcName = dataManagerFunc.getFunc();
        String funcParams = dataManagerFunc.getParams();

        return "";
    }

}
