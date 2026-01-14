package com.vgbhfive.v_rule.core.build.expression;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.Method;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 16:25
 */
@Getter
@Setter
public class Compare {

    private Method method;

    private Value compareValue;

    private String compareValueType;

    // 数据源
    private BaseCollectorData baseCollectorData;

    private Decision finalDecision;

    private Value finalValue;

    private String finalValueType;

    private BaseCollectorData finalValueCollectorData;

    /**
     * 值比较
     * @param method
     * @param compareValue
     * @param compareValueType
     * @param finalDecision
     */
    public Compare(Method method, Value compareValue, String compareValueType, Decision finalDecision) throws CoreException {
        if (Objects.isNull(method)) {
            throw new CoreException(199, "未知类型的比较规则");
        }
        this.method = method;
        this.compareValue = compareValue;
        this.compareValueType = compareValueType;
        this.finalDecision = finalDecision;
    }

    /**
     * 源比较
     * @param method
     * @param baseCollectorData
     * @param compareValueType
     * @param finalDecision
     */
    public Compare(Method method, BaseCollectorData baseCollectorData, String compareValueType, Decision finalDecision) throws CoreException {
        if (Objects.isNull(method)) {
            throw new CoreException(199, "未知类型的比较规则");
        }
        this.method = method;
        this.baseCollectorData = baseCollectorData;
        this.compareValueType = compareValueType;
        this.finalDecision = finalDecision;
    }

    /**
     * 产品值比较
     * @param method
     * @param compareValue
     * @param compareValueType
     * @param finalValueType
     * @param finalValue
     * @param finalValueCollectorData
     * @throws CoreException
     */
    public Compare(Method method, Value compareValue, String compareValueType, String finalValueType, Value finalValue, BaseCollectorData finalValueCollectorData) throws CoreException {
        if (Objects.isNull(method)) {
            throw new CoreException(199, "未知类型的比较规则");
        }
        this.method = method;
        this.compareValue = compareValue;
        this.compareValueType = compareValueType;
        this.finalValueType = finalValueType;
        this.finalValue = finalValue;
        this.finalValueCollectorData = finalValueCollectorData;
    }

    /**
     * 产品源比较
     * @param method
     * @param baseCollectorData
     * @param compareValueType
     * @param finalValueType
     * @param finalValue
     * @param finalValueCollectorData
     * @throws CoreException
     */
    public Compare(Method method, BaseCollectorData baseCollectorData, String compareValueType, String finalValueType, Value finalValue, BaseCollectorData finalValueCollectorData) throws CoreException {
        if (Objects.isNull(method)) {
            throw new CoreException(199, "未知类型的比较规则");
        }
        this.method = method;
        this.baseCollectorData = baseCollectorData;
        this.compareValueType = compareValueType;
        this.finalValueType = finalValueType;
        this.finalValue = finalValue;
        this.finalValueCollectorData = finalValueCollectorData;
    }

    public Value getCompareValue(GlobalData globalData) throws CoreException {
        if (this.compareValueType.equals("dataSource")) {
            RunResult runResult = HandlerFactory.getHandler(this.baseCollectorData.getDataType(), this.baseCollectorData.getServiceType()).
                    getValue(globalData, this.baseCollectorData);
            return runResult.getValue();
        } else {
            return compareValue;
        }
    }

    public RunResult getFinalValue(GlobalData globalData) throws CoreException {
        if (this.finalValueType.equals("dataSource")) {
            return HandlerFactory.getHandler(this.finalValueCollectorData.getDataType(), this.finalValueCollectorData.getServiceType()).
                    getValue(globalData, this.finalValueCollectorData);
        } else {
            return new RunResult(finalValue, null);
        }
    }

}
