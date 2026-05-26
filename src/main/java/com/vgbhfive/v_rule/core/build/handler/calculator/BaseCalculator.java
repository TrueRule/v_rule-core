package com.vgbhfive.v_rule.core.build.handler.calculator;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:37
 */
public abstract class BaseCalculator<T extends BaseCalculatorData> implements Calculator<T> {

    @Override
    public RunResult getValue(GlobalData globalData, T data) throws CoreException {
        Record record = new Record(data.getKey(), this.getClass().getSimpleName());
        Value value = null;
        try {
            value = this.doValue(globalData, record, data);
        } catch (CoreException e) {
            e.setRecord(record);
            throw e;
        } catch (Exception e) {
            throw e;
        }
        return new RunResult(value, record);
    }

    public abstract Value doValue(GlobalData globalData, Record record, T data) throws CoreException;

    @Override
    public String getDesc(T data) {
        return data.getDesc();
    }

    @Override
    public String getKey(T data) {
        return data.getKey();
    }

}
