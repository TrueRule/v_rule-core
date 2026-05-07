package com.vgbhfive.v_rule.core.build.caller.localTable;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.caller.scoreCard.ScoreCardCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/5/7 16:10
 */
@Service
@CallerService(sourceFrom = "localTable", sourceType = "default")
public class LocalTableCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(LocalTableCaller.class);

    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException {
        return null;
    }

}
