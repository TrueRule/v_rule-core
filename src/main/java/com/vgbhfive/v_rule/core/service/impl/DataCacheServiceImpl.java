package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.entity.DataCache;
import com.vgbhfive.v_rule.core.mapper.DataCacheMapper;
import com.vgbhfive.v_rule.core.service.DataCacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author: vgbhfive
 * @date: 2026/1/13 22:22
 */
@Service
public class DataCacheServiceImpl implements DataCacheService {

    @Autowired
    private DataCacheMapper dataCacheMapper;

    @Override
    public ResponseContent cache(String reqId) {
        Map<String, Map<String, Object>> result = new HashMap<>();

        List<DataCache> dataCacheList = dataCacheMapper.cacheListByReqId(reqId);
        dataCacheList.forEach(dataCache -> {
            Map<String, Object> tmp = result.getOrDefault(dataCache.getSourceFrom(), new HashMap<>());
            tmp.put(dataCache.getSourceType(), dataCache.getResult());
            result.put(dataCache.getSourceFrom(), tmp);
        });
        return ResponseContent.success(result);
    }
}
