package com.vgbhfive.v_rule.core.build.handler.collector;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.caller.DataCaller;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.CallerFactory;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;

import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:37
 */
public abstract class BaseCollector<T extends BaseCollectorData> implements Collector<T> {

    @Override
    public RunResult getValue(GlobalData globalData, T data) throws CoreException {
        return this.doValue(globalData, data);
    }

    public abstract RunResult doValue(GlobalData globalData, T data) throws CoreException;

    protected Object getHandler(GlobalData globalData, DataCategoryStruct dataCategoryStruct, Record record) throws CoreException {
        // 并发 TODO
        DataCaller caller = CallerFactory.getCaller(dataCategoryStruct.getSourceFrom(), dataCategoryStruct.getSourceType());
        if (Objects.isNull(record)) {
            return caller.getData(globalData, dataCategoryStruct);
        } else {
            return caller.getData(globalData, dataCategoryStruct, record);
        }
    }

    @Override
    public final DataCategoryStruct getDataCategoryStruct(T data) {
        return data.getDataCategoryStruct();
    }

    @Override
    public String getDesc(T data) {
        return data.getDesc();
    }

    @Override
    public String getKey(T data) {
        return data.getKey();
    }

}
