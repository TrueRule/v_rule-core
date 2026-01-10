package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 11:55
 */
@Getter
@Setter
public class CollectorCalculatorData extends BaseCalculatorData {

    private BaseCollectorData collectorData;

    public CollectorCalculatorData(BaseCollectorData collectorData) {
        this.collectorData = collectorData;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.COLLECT;
    }

}
