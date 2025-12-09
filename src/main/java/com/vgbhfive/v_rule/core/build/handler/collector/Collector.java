package com.vgbhfive.v_rule.core.build.handler.collector;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.handler.Handler;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:37
 */
public interface Collector<T> extends Handler<T> {

    DataCategoryStruct getDataCategoryStruct(T data);

}
