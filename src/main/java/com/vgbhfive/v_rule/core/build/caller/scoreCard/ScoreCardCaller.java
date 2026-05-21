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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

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
        int baseScore = 0;
        String scoringMethod = "";
        Map<String, Integer> calcMapItem = new HashMap<>();
        for (DataCategoryDetail detail : dataCategoryDetailList) {
            if (detail.getKey().equals("baseScore")) {
                baseScore = Integer.parseInt(detail.getTrialValue());
            } else if (detail.getKey().equals("scoringMethod")) {
                scoringMethod = detail.getTrialValue();
            } else {
                calcMapItem.put(detail.getKey(), Integer.parseInt(detail.getTrialValue()));
            }
        }

        Map<String, List<DataCategoryCalcDetail>> calcDetailMapItem = dataCategoryCalcDetailList.stream().
                collect(Collectors.groupingBy(DataCategoryCalcDetail::getValue));

        List<Integer> resultList = new ArrayList<>();
        for (String data : calcMapItem.keySet()) {
            Integer trialValue = calcMapItem.get(data);
            List<DataCategoryCalcDetail> calcDetails = calcDetailMapItem.get(data);
            resultList.add(processCalc(trialValue, calcDetails));
        }

        return processFinalResult(scoringMethod, resultList, baseScore);
    }

    private Integer processCalc(Integer value, List<DataCategoryCalcDetail> calcDetails) {
        for (DataCategoryCalcDetail calcDetail : calcDetails) {
            String cond = calcDetail.getCond();
            Integer threshold = Integer.parseInt(calcDetail.getThreshold());
            Integer res = Integer.parseInt(calcDetail.getRes());
            switch (cond) {
                case ">":
                    if (value > threshold) {
                        return res;
                    }
                    break;
                case ">=":
                    if (value >= threshold) {
                        return res;
                    }
                    break;
                case "<":
                    if (value < threshold) {
                        return res;
                    }
                    break;
                case "<=":
                    if (value <= threshold) {
                        return res;
                    }
                    break;
                case "=":
                    if (value.equals(threshold)) {
                        return res;
                    }
                    break;
                case "!=":
                    if (!value.equals(threshold)) {
                        return res;
                    }
                    break;
                default:
                    break;
            }
        }
        return 0;
    }

    private Integer processFinalResult(String method, List<Integer> resList, Integer baseScore) {
        switch (method) {
            case "sum":
                return baseScore + resList.stream().mapToInt(Integer::intValue).sum();
            case "avg":
                return (int) (baseScore + resList.stream().mapToInt(Integer::intValue).average().orElse(0));
            default:
                break;
        }
        return baseScore;
    }

}
