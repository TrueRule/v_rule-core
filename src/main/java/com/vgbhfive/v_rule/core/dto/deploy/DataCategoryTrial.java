package com.vgbhfive.v_rule.core.dto.deploy;

import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import lombok.Data;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/3/9 17:04
 */
@Data
public class DataCategoryTrial {

    /**
     * 一级来源
     */
    private String sourceFrom;

    /**
     * 二级来源
     */
    private String sourceType;

    private List<SceneStruct.DataCategoryDetail> detailList;

    private List<SceneStruct.DataCategoryCalcDetail> detailCalcList;

}
