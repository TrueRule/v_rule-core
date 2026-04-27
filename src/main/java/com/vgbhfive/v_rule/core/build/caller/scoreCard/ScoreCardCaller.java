package com.vgbhfive.v_rule.core.build.caller.scoreCard;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryCalcDetail;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryDetail;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2026/4/23 11:45
 */
@Service
@CallerService(sourceFrom = "scoreCard", sourceType = "default")
public class ScoreCardCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(ScoreCardCaller.class);

    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException {
        return null;
    }

    @Override
    public Object trial(List<DataCategoryDetail> dataCategoryDetailList, List<DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        logger.info("detail: {}, detailCalc: {}", dataCategoryDetailList, dataCategoryCalcDetailList);

        return "";
    }

}
