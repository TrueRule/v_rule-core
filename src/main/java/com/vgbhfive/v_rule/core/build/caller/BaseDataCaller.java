package com.vgbhfive.v_rule.core.build.caller;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.DataCategoryStructDetail;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;

import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:30
 */
public abstract class BaseDataCaller implements DataCaller {

    protected Value getDetailValue(GlobalData globalData, Map<String, DataCategoryStructDetail> detailMap, String key) throws CoreException {
        DataCategoryStructDetail dataStructureDetail = detailMap.get(key);
        if ("dataSource".equals(dataStructureDetail.getValueType())) {
            BaseCollectorData baseCollectorData = dataStructureDetail.getCollectorData();
            return HandlerFactory.getHandler(baseCollectorData.getDataType(), baseCollectorData.getServiceType())
                    .getValue(globalData, baseCollectorData)
                    .getValue();
        } else {
            return ValueBuilder.buildValue(dataStructureDetail.getValue());
        }
    }

    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct, Record record) {
        return null;
    }

    @Override
    public Object trial(List<SceneStruct.DataCategoryDetail> dataCategoryDetailList, List<SceneStruct.DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        return "";
    }

}
