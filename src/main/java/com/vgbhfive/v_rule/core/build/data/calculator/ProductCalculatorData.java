package com.vgbhfive.v_rule.core.build.data.calculator;

import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:51
 */
@Service
public class ProductCalculatorData extends BaseCalculatorData {

    @Override
    public ServiceTypeEnum getServiceType() {
        return ServiceTypeEnum.PRODUCT;
    }

}
