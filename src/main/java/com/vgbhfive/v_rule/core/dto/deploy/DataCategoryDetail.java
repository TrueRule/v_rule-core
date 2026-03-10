package com.vgbhfive.v_rule.core.dto.deploy;

import lombok.Data;

/**
 * @Author vgbhfive
 * @Date 2026/3/9 17:06
 */
@Data
public class DataCategoryDetail {

    /**
     * 字段名
     */
    private String key;

    /**
     * 数据源类型
     * fixed-固定值，dataSource-数据源
     */
    private String valueType;

    /**
     * 值
     */
    private String value;

    /**
     * 试算值
     */
    private String trialValue;

}
