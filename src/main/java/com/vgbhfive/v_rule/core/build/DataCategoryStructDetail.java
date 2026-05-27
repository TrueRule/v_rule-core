package com.vgbhfive.v_rule.core.build;

import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @Author vgbhfive
 * @Date 2026/5/27 11:41
 */
@Data
@AllArgsConstructor
public class DataCategoryStructDetail {

    private String key;

    private String valueType;

    private String value;

    private BaseCollectorData collectorData;

}
