package com.vgbhfive.v_rule.core.build.caller;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:30
 */
public interface DataCaller {

    Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException;

    Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct, Record record);

    Object trial(List<SceneStruct.DataCategoryDetail> dataCategoryDetailList, List<SceneStruct.DataCategoryCalcDetail> dataCategoryCalcDetailList);

}
