package com.vgbhfive.v_rule.core.service;

import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.entity.DataCacheEntity;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2026/1/13 22:22
 */
public interface DataCacheService {

    ResponseContent cache(String reqId);

    DataCacheEntity queryDataCache(DataCacheEntity checkEntity);

    void insertDataCacheEntity(DataCacheEntity checkEntity, RunModeEnum runMode);

}
