package com.vgbhfive.v_rule.core.build.caller.python;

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
import jep.SharedInterpreter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/1/12 18:00
 */
@Service
@CallerService(sourceFrom = "python", sourceType = "default")
public class PythonCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(PythonCaller.class);

    @Resource
    private DataCacheService dataCacheService;
    @Autowired
    private Gson gson;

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

        // run
        Map<String, Object> inputParam = new HashMap<>();
        inputParam.put("status", 0);
        inputParam.put("errorMessage", "");
        Long start = System.currentTimeMillis();
        try (SharedInterpreter interpreter = new SharedInterpreter()) {
            // get dependDataSource and code
            Map<String, DataCategoryStructDetail> detailMap = dataCategoryStruct.getDetailMap();
            String code = detailMap.get("code").getValue();
            for (String key : detailMap.keySet()) {
                if (!key.equals("code")) {
                    inputParam.put(key, super.getDetailValue(globalData, detailMap, key).doGetObjectValue());
                }
            }

            // run python3
            interpreter.set("res_tmp", inputParam);
            code = "import json\n" +
                    "import traceback\n" +
                    "import datetime\n" +
                    "res = {}\n" +
                    "for key in res_tmp:\n" +
                    "    res[key] = res_tmp[key]\n" +
                    "try:\n" +
                    code +
                    "\n" +
                    "except Exception as e:\n" +
                    "    res['status'] = -1\n" +
                    "    res['errMsg'] = traceback.format_exc()";
            interpreter.exec(code);
            Map res = interpreter.getValue("res", Map.class);
            if (Objects.nonNull(res.get("status")) && (long) res.get("status") < 0) {
                throw new CoreException(199, res.get("errorMessage").toString());
            }

            // add cache
            insertDataCache(globalData, dataCategoryStruct, checkEntity, res, start);
            return res;
        } catch (Exception e) {
            throw new CoreException(199, e.getMessage());
        }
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

    @Override
    public Object trial(List<SceneStruct.DataCategoryDetail> dataCategoryDetailList, List<SceneStruct.DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        Map<String, Object> inputParam = new HashMap<>();
        inputParam.put("status", 0);
        inputParam.put("errorMessage", "");
        try (SharedInterpreter interpreter = new SharedInterpreter()) {
            // get dependDataSource and code
            String code = "";
            for (SceneStruct.DataCategoryDetail detail : dataCategoryDetailList) {
                if (detail.getKey().equals("code")) {
                    code = detail.getTrialValue();
                } else {
                    inputParam.put(detail.getKey(), detail.getTrialValue());
                }
            }

            // run python3
            interpreter.set("res_tmp", inputParam);
            code = "import json\n" +
                    "import traceback\n" +
                    "import datetime\n" +
                    "res = {}\n" +
                    "for key in res_tmp:\n" +
                    "    res[key] = res_tmp[key]\n" +
                    "try:\n" +
                    code +
                    "\n" +
                    "except Exception as e:\n" +
                    "    res['status'] = -1\n" +
                    "    res['errMsg'] = traceback.format_exc()";
            interpreter.exec(code);
            Map res = interpreter.getValue("res", Map.class);
            logger.info("python caller, res: {}", res);
            if (Objects.nonNull(res.get("status")) && (long) res.get("status") < 0) {
                throw new CoreException(199, res.get("errorMessage").toString());
            }
            return res;
        } catch (Exception e) {
            logger.error("python caller run error! error: ", e);
            return "error";
        }
    }

}
