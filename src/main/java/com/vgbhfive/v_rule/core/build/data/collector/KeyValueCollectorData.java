package com.vgbhfive.v_rule.core.build.data.collector;

import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:18
 */
@Getter
public class KeyValueCollectorData extends BaseCollectorData {

    private String sourceFrom;

    private String sourceType;

    private String field;

    private ValueFuncData func;

    public KeyValueCollectorData(String sourceFrom, String sourceType, String field) {
        this.sourceFrom = sourceFrom;
        this.sourceType = sourceType;
        this.field = field;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.KEY_VALUE;
    }

}
