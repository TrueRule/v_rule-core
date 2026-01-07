package com.vgbhfive.v_rule.core.build.data.collector;

import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/8 23:18
 */
public class KeyValueCollectorData extends BaseCollectorData {

    private String sourceFrom;

    private String sourceType;

    public KeyValueCollectorData(String sourceFrom, String sourceType) {
        this.sourceFrom = sourceFrom;
        this.sourceType = sourceType;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return null;
    }

}
