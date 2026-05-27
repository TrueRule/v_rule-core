package com.vgbhfive.v_rule.core.build.caller.http;

import cn.hutool.http.HttpUtil;
import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    /**
     * TODO
     * @param globalData
     * @param dataCategoryStruct
     * @return
     * @throws CoreException
     */
    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException {
        // check cache



        // add cache


        return new HashMap<>();
    }

    @Override
    public Object trial(List<SceneStruct.DataCategoryDetail> dataCategoryDetailList, List<SceneStruct.DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        String url = "";
        String type = "";
        String statusField = "";
        String statusCode = "";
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
                    statusCode = detail.getTrialValue();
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

        Map<String, Object> respObj = gson.fromJson(resp, Map.class);
        logger.info("url: {}, type: {}, params: {}, resp: {}", url, type, params, resp);
        if (respObj.containsKey(statusField) && respObj.get(statusField).equals(statusCode)) {
            return respObj;
        }
        return "";
    }

}
