package com.vgbhfive.v_rule.core.build;

import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import lombok.Data;

import java.util.List;
import java.util.Map;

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

    private Map<String, DataCategoryStructDetail> detailMap;

    private Map<String, List<SceneStruct.DataCategoryCalcDetail>> calcDetailMap;

    public DataCategoryStruct(String name, String sourceFrom, String sourceType, Integer priority,
                              Map<String, DataCategoryStructDetail> detailMap, Map<String, List<SceneStruct.DataCategoryCalcDetail>> calcDetailMap) {
        this.name = name;
        this.sourceFrom = sourceFrom;
        this.sourceType = sourceType;
        this.priority = priority;
        this.detailMap = detailMap;
        this.calcDetailMap = calcDetailMap;
    }

}
