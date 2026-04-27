package com.vgbhfive.v_rule.core.build.handler.collector.func;

import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.utils.ClazzUtil;

import java.lang.reflect.Method;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 16:15
 */
public abstract class AbstractFuncCalcDo implements BaseFuncCalcDo {

    /**
     * 检查对应的参数是否符合规范
     * @param method
     * @param args
     * @return
     * @throws CoreException
     */
    public void checkout(Method method, Object[] args) throws CoreException {
        if (Objects.isNull(method)) {
            throw new CoreException(-199, "函数试算方法不存在");
        }
        if (!ClazzUtil.checkMethodArgsLength(method, args)) {
            throw new CoreException(-199, "函数方法参数长度不符");
        }
        if (!ClazzUtil.checkMethodArgsType(method, args)) {
            throw new CoreException(-199, "函数方法参数类型不符");
        }
    }

    /**
     * 检查合法性并计算结果
     * @param funcName 函数方法
     * @param funcParams 函数参数
     * @param value 试算值，作为方法的第一个参数或者为数据源的原始返回值
     * @return
     */
    @Override
    public Object checkParamsAndGetResult(String funcName, String funcParams, Object value, String pattern) throws CoreException {
        // 检查参数正确
        Object[] args = this.parseParams(funcName, funcParams, value, pattern);
        Method method = ClazzUtil.getInvokeMethod(this, funcName);
        this.checkout(method, args);

        // 执行对应的函数方法并拿到结果
        try {
            return ClazzUtil.invokeMethod(this, method, args);
        } catch (Exception e) {
            throw new CoreException(-199, "函数方法试算失败");
        }
    }

}
