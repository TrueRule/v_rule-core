package com.vgbhfive.v_rule.core.build.caller.localTable;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.DataCategoryStructDetail;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.caller.scoreCard.ScoreCardCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import com.vgbhfive.v_rule.core.entity.DataCacheEntity;
import com.vgbhfive.v_rule.core.mapper.LocalTableMapper;
import com.vgbhfive.v_rule.core.service.DataCacheService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/5/7 16:10
 */
@Service
@CallerService(sourceFrom = "localTable", sourceType = "default")
public class LocalTableCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(LocalTableCaller.class);

    @Autowired
    private LocalTableMapper localTableMapper;
    @Autowired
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

        List<String> selectFields = new ArrayList<>();
        String tableName = "";
        String whereField = "";
        String whereFieldValue = "";
        Map<String, DataCategoryStructDetail> detailMap = dataCategoryStruct.getDetailMap();
        Long start = System.currentTimeMillis();
        for (String key : detailMap.keySet()) {
            DataCategoryStructDetail value = dataCategoryStruct.getDetailMap().get(key);
            if ("tableName".equals(key)) {
                tableName = value.getValue();
            } else if ("index".equals(key)) {
                whereField = value.getValue();
            } else if ("indexDataSource".equals(key)) {
                whereFieldValue = super.getDetailValue(globalData, detailMap, key).doGetStringValue();
            } else {
                selectFields.add(value.getValue());
            }
        }
        List<Map<String, Object>> maps = localTableMapper.generalQueryList(selectFields, tableName, whereField, whereFieldValue);
        Map<String, Object> res = maps.get(0);

        // add cache
        insertDataCache(globalData, dataCategoryStruct, checkEntity, res, start);
        return res;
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
