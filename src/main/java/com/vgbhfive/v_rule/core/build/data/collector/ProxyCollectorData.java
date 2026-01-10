package com.vgbhfive.v_rule.core.build.data.collector;

import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 12:07
 */
@Getter
public class ProxyCollectorData extends BaseCollectorData {

    private BaseCollectorData collectorData;

    public ProxyCollectorData(BaseCollectorData collectorData) {
        this.collectorData = collectorData;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.PROXY;
    }

}
