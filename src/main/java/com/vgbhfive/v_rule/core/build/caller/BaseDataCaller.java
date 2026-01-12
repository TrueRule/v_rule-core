package com.vgbhfive.v_rule.core.build.caller;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:30
 */
public abstract class BaseDataCaller implements DataCaller {

    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct, Record record) {
        return null;
    }

}
