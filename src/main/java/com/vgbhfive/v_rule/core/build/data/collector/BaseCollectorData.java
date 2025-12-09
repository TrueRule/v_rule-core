package com.vgbhfive.v_rule.core.build.data.collector;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import lombok.Getter;
import lombok.Setter;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:18
 */
@Getter
@Setter
public abstract class BaseCollectorData extends Data {

    private String valueType;

    private String format;

    private DataCategoryStruct dataCategoryStruct;

    @Override
    public DataTypeEnum getDataType() {
        return DataTypeEnum.COLLECTOR;
    }

}
