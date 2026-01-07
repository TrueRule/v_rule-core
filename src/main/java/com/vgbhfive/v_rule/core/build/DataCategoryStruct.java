package com.vgbhfive.v_rule.core.build;

import lombok.Data;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:22
 */
@Data
public class DataCategoryStruct {

    private String name;

    private String sourceFrom;

    private String sourceType;

    private int priority;

    public DataCategoryStruct(String name, String sourceFrom, String sourceType, Integer priority) {
        this.name = name;
        this.sourceFrom = sourceFrom;
        this.sourceType = sourceType;
        this.priority = priority;
    }

}
