package com.vgbhfive.v_rule.core.build.caller.scoreCard;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.DataCategoryStructDetail;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.entity.DataCacheEntity;
import com.vgbhfive.v_rule.core.service.DataCacheService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author vgbhfive
 * @Date 2026/4/23 11:45
 */
@Service
@CallerService(sourceFrom = "scoreCard", sourceType = "default")
public class ScoreCardCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(ScoreCardCaller.class);

    @Autowired
    private Gson gson;
    @Autowired
    private DataCacheService dataCacheService;

    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException {
        // check cache
        String sourceFrom = dataCategoryStruct.getSourceFrom();
        String sourceType = dataCategoryStruct.getSourceType();
        DataCacheEntity checkEntity = new DataCacheEntity();
        checkEntity.setReqId(globalData.getReqId());
        checkEntity.setSourceFrom(sourceFrom);
        checkEntity.setSourceType(sourceType);

        DataCacheEntity dataCache = dataCacheService.queryDataCache(checkEntity);
        // 三方返回结果转换后的对象
        if (Objects.nonNull(dataCache) && !"".equals(dataCache.getResult())) {
            String result = dataCache.getResult();
            return gson.fromJson(result, Map.class);
        }

        Map<String, DataCategoryStructDetail> detailMap = dataCategoryStruct.getDetailMap();
        Double baseScore = 0D;
        String scoringMethod = "";
        Map<String, Double> calcMapItem = new HashMap<>();
        Long start = System.currentTimeMillis();
        for (String key : detailMap.keySet()) {
            DataCategoryStructDetail detail = detailMap.get(key);
            if ("baseScore".equals(key)) {
                baseScore = Double.parseDouble(detail.getValue());
            } else if (detail.getKey().equals("scoringMethod")) {
                scoringMethod = detail.getValue();
            } else {
                calcMapItem.put(detail.getKey(), super.getDetailValue(globalData, detailMap, key).doGetNumberValue());
            }
        }
        Map<String, List<SceneStruct.DataCategoryCalcDetail>> calcDetailMapItem = dataCategoryStruct.getCalcDetailMap();
        List<Double> resultList = new ArrayList<>();
        for (String data : calcMapItem.keySet()) {
            Double trialValue = calcMapItem.get(data);
            List<SceneStruct.DataCategoryCalcDetail> calcDetails = calcDetailMapItem.get(data);
            resultList.add(processCalc(trialValue, calcDetails));
        }

        Double score = processFinalResult(scoringMethod, baseScore, resultList);
        Map<String, Object> res = new HashMap<>();
        res.put("score", score);

        // add cache
        insertDataCache(globalData, dataCategoryStruct, checkEntity, res, start);
        return res;
    }

    @Override
    public Object trial(List<SceneStruct.DataCategoryDetail> dataCategoryDetailList, List<SceneStruct.DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        Double baseScore = 0D;
        String scoringMethod = "";
        Map<String, Double> calcMapItem = new HashMap<>();
        for (SceneStruct.DataCategoryDetail detail : dataCategoryDetailList) {
            if (detail.getKey().equals("baseScore")) {
                baseScore = Double.parseDouble(detail.getTrialValue());
            } else if (detail.getKey().equals("scoringMethod")) {
                scoringMethod = detail.getTrialValue();
            } else {
                calcMapItem.put(detail.getKey(), Double.parseDouble(detail.getTrialValue()));
            }
        }

        Map<String, List<SceneStruct.DataCategoryCalcDetail>> calcDetailMapItem = dataCategoryCalcDetailList.stream().
                collect(Collectors.groupingBy(SceneStruct.DataCategoryCalcDetail::getValue));

        List<Double> resultList = new ArrayList<>();
        for (String data : calcMapItem.keySet()) {
            Double trialValue = calcMapItem.get(data);
            List<SceneStruct.DataCategoryCalcDetail> calcDetails = calcDetailMapItem.get(data);
            resultList.add(processCalc(trialValue, calcDetails));
        }

        return processFinalResult(scoringMethod, baseScore, resultList);
    }

    private Double processCalc(Double value, List<SceneStruct.DataCategoryCalcDetail> calcDetails) {
        for (SceneStruct.DataCategoryCalcDetail calcDetail : calcDetails) {
            String cond = calcDetail.getCond();
            Integer threshold = Integer.parseInt(calcDetail.getThreshold());
            Double res = Double.parseDouble(calcDetail.getRes());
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
        return 0D;
    }

    private Double processFinalResult(String method, Double baseScore, List<Double> resList) {
        switch (method) {
            case "sum":
                return baseScore + resList.stream().mapToDouble(Double::doubleValue).sum();
            case "avg":
                return baseScore + resList.stream().mapToDouble(Double::doubleValue).average().orElse(0D);
            default:
                break;
        }
        return baseScore;
    }

    private void insertDataCache(GlobalData globalData, DataCategoryStruct struct, DataCacheEntity checkEntity, Map res, Long start) {
        String sourceFrom = struct.getSourceFrom();
        String sourceType = struct.getSourceType();
        try {
            String resStr = gson.toJson(res);
            Date now = new Date();
            checkEntity.setLineNo(globalData.getLineNo());
            checkEntity.setScene(globalData.getField());
            checkEntity.setResult(resStr);
            checkEntity.setCost((int) (System.currentTimeMillis() - start));
            checkEntity.setCreateAt(now);
            checkEntity.setUpdateAt(now);
            dataCacheService.insertDataCacheEntity(checkEntity, globalData.getRunMode());
        } catch (Exception e) {
            logger.error(String.format("reqId:%s, 三方数据缓存失败:%s-%s", globalData.getReqId(), sourceFrom, sourceType));
        }
    }

}
