package com.vgbhfive.v_rule.core.service.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import com.vgbhfive.v_rule.core.entity.DataCacheEntity;
import com.vgbhfive.v_rule.core.entity.RequestEntity;
import com.vgbhfive.v_rule.core.mapper.DataCacheMapper;
import com.vgbhfive.v_rule.core.mapper.RequestMapper;
import com.vgbhfive.v_rule.core.service.DataCacheService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: vgbhfive
 * @date: 2026/1/13 22:22
 */
@Service
public class DataCacheServiceImpl implements DataCacheService {

    private static final Logger logger = LoggerFactory.getLogger(DataCacheServiceImpl.class);

    @Autowired
    private DataCacheMapper dataCacheMapper;
    @Autowired
    private RequestMapper requestMapper;
    @Resource
    private Gson gson;

    @Override
    public ResponseContent cache(String reqId) {
        Map<String, Map<String, Object>> result = new HashMap<>();

        // data cache
        List<DataCacheEntity> dataCacheList = dataCacheMapper.cacheListByReqId(reqId);
        dataCacheList.forEach(dataCache -> {
            Map<String, Object> tmp = result.getOrDefault(dataCache.getSourceFrom(), new HashMap<>());
            tmp.put(dataCache.getSourceType(), gson.fromJson(dataCache.getResult(), Map.class));
            result.put(dataCache.getSourceFrom(), tmp);
        });
        // request
        RequestEntity request = requestMapper.selectByReqId(reqId);
        SceneRequest sceneRequest = gson.fromJson(request.getInputParams(), SceneRequest.class);
        Map<String, Object> localMap = new HashMap<>();
        localMap.put("basicInfo", sceneRequest.getBasic_info());
        localMap.put("deviceInfo", sceneRequest.getDevice_info());
        localMap.put("userInfo", sceneRequest.getUser_info());
        localMap.put("orderInfo", sceneRequest.getOrder_info());
        localMap.put("extractInfo", sceneRequest.getExtract_info());
        result.put("local", localMap);
        return ResponseContent.success(result);
    }

    @Override
    public DataCacheEntity queryDataCache(DataCacheEntity checkEntity) {
        return dataCacheMapper.queryDataCache(checkEntity);
    }

    @Override
    public void insertDataCacheEntity(DataCacheEntity checkEntity, RunModeEnum runMode) {
        switch (runMode) {
            case NORMAL:
                dataCacheMapper.insert(checkEntity);
                break;
            default:
                logger.error("reqId:{}, 三方数据缓存失败:{}-{}", checkEntity.getReqId(), checkEntity.getSourceFrom(), checkEntity.getSourceType());
                break;
        }
    }

}
