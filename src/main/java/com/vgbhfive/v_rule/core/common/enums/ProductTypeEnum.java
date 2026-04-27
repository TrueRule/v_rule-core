package com.vgbhfive.v_rule.core.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2026/1/8 11:29
 */
@Getter
@AllArgsConstructor
public enum ProductTypeEnum {

    INTEREST(1, "interest", "LL"),
    PERIOD(2, "period", "ZQ"),
    DYNAMIC_PERIOD(3, "dynamic_period", "DZ"),
    LIMIT(4, "limit", "ED"),
    DYNAMIC_LIMIT(5, "dynamic_limit", "DE"),
    CUSTOM(6, "custom", "ZD");

    private Integer id;

    private String type;

    private String prevNo;

    public static ProductTypeEnum getInstanceByType(String type) {
        for (ProductTypeEnum typeEnum : ProductTypeEnum.values()) {
            if (type.equals(typeEnum.getType())) {
                return typeEnum;
            }
        }
        return null;
    }

    public static ProductTypeEnum getInstanceByPrevNo(String prevNo) {
        for (ProductTypeEnum typeEnum : ProductTypeEnum.values()) {
            if (prevNo.equals(typeEnum.getPrevNo())) {
                return typeEnum;
            }
        }
        return null;
    }

}
