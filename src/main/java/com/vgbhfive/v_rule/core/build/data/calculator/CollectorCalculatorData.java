package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 11:55
 */
@Getter
@Setter
public class CollectorCalculatorData extends BaseCalculatorData {

    private List<BaseCollectorData> dataCollectorList;

    public CollectorCalculatorData(List<BaseCollectorData> dataCollectorList) {
        this.dataCollectorList = dataCollectorList;
    }

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.COLLECT;
    }

}
