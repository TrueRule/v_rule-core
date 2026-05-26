package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.data.DiversionItem;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:46
 */
public abstract class BaseNode<T extends BaseNodeData> implements Node<T> {

    protected abstract Value doRun(GlobalData globalData, Record record, T data) throws CoreException;

    @Override
    public final RunResult getValue(GlobalData globalData, T data) throws CoreException {
        Record record = new Record(data.getKey(), this.getClass().getSimpleName());
        Value value = null;
        try {
            value = this.doRun(globalData, record, data);
        } catch (CoreException e) {
            e.setRecord(record);
            throw e;
        } catch (Exception e) {
            throw e;
        }
        return new RunResult(value, record);
    }

    @Override
    public final Node addDiversionItem(DiversionItem item, T data) {
        data.getDiversionMap().put(item.getName(), item);
        return this;
    }

    @Override
    public DiversionItem getDiversionItemByValue(Value v, T data) {
        if (!data.getNodeType().isDiversion()) {
            Decision d = Decision.valueOf(v);
            if (d == null) {
                d = Decision.ACCEPT;
            }
            return data.getDiversionMap().get(d.getName());
        }
        if (v == null) {
            return null;
        }
        String str = v.doGetStringValue();
        DiversionItem item = data.getDiversionMap().get(str);
        return item;
    }

    @Override
    public final Node setKey(String id, T data) {
        data.setKey(id);
        return this;
    }

    @Override
    public String getKey(T data) {
        return data.getKey();
    }

    @Override
    public final String getDesc(T data) {
        if (data.getDesc() == null) {
            return data.getClass().getSimpleName();
        }
        return data.getDesc();
    }

}
