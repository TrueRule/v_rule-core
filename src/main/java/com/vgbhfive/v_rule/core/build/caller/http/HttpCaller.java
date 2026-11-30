package com.vgbhfive.v_rule.core.build.caller.http;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONObject;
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
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/3/9 17:44
 */
@Service
@CallerService(sourceFrom = "http", sourceType = "default")
public class HttpCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(HttpCaller.class);

    @Resource
    private Gson gson;
    @Resource
    private DataCacheService dataCacheService;

    /**
     * @param globalData
     * @param dataCategoryStruct
     * @return
     * @throws CoreException
     */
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

        String url = "";
        String type = "";
        String statusField = "";
        Integer statusCode = 0;
        Map<String, Object> params = new HashMap<>();
        Long start = System.currentTimeMillis();
        Map<String, DataCategoryStructDetail> detailMap = dataCategoryStruct.getDetailMap();
        for (String key : detailMap.keySet()) {
            DataCategoryStructDetail detail = detailMap.get(key);
            switch (key) {
                case "requestUrl":
                    url = detail.getValue();
                    break;
                case "requestType":
                    type = detail.getValue();
                    break;
                case "requestStatusField":
                    statusField = detail.getValue();
                    break;
                case "requestStatusCode":
                    statusCode = Integer.parseInt(detail.getValue());
                    break;
                default:
                    if ("dataSource".equals(detail.getValueType())) {
                        params.put(detail.getKey(), super.getDetailValue(globalData, detailMap, key).doGetStringValue());
                    } else {
                        params.put(detail.getKey(), detail.getValue());
                    }
                    break;
            }
        }

        String resp = "";
        if (type.equals("POST")) {
            resp = HttpUtil.post(url, params);
        } else if (type.equals("GET")) {
            resp = HttpUtil.get(url, params);
        } else {
            logger.error("error http request type: {}", type);
            return new HashMap<>();
        }
        Map<String, Object> respObj = JSONObject.parseObject(resp, Map.class);
        if (respObj.containsKey(statusField) && respObj.get(statusField).equals(statusCode)) {
            // add cache
            insertDataCache(globalData, dataCategoryStruct, checkEntity, respObj, start);
            return respObj;
        }
        return new HashMap<>();
    }

    @Override
    public Object trial(List<SceneStruct.DataCategoryDetail> dataCategoryDetailList, List<SceneStruct.DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        String url = "";
        String type = "";
        String statusField = "";
        Integer statusCode = 0;
        Map<String, Object> params = new HashMap<>();
        for (SceneStruct.DataCategoryDetail detail : dataCategoryDetailList) {
            switch (detail.getKey()) {
                case "requestUrl":
                    url = detail.getTrialValue();
                    break;
                case "requestType":
                    type = detail.getTrialValue();
                    break;
                case "requestStatusField":
                    statusField = detail.getTrialValue();
                    break;
                case "requestStatusCode":
                    statusCode = Integer.parseInt(detail.getTrialValue());
                    break;
                default:
                    params.put(detail.getKey(), detail.getTrialValue());
                    break;
            }
        }

        String resp = "";
        if (type.equals("POST")) {
            resp = HttpUtil.post(url, params);
        } else if (type.equals("GET")) {
            resp = HttpUtil.get(url, params);
        } else {
            logger.error("error http request type: {}", type);
            return "error type";
        }

        Map<String, Object> respObj = JSONObject.parseObject(resp, Map.class);
        logger.info("url: {}, type: {}, params: {}, resp: {}, status: {}", url, type, params, resp, respObj.get("status"));
        if (respObj.containsKey(statusField) && respObj.get(statusField).equals(statusCode)) {
            return respObj;
        }
        return new HashMap<>();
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
