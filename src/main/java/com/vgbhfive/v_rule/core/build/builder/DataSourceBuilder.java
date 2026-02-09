package com.vgbhfive.v_rule.core.build.builder;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.data.collector.KeyValueCollectorData;
import com.vgbhfive.v_rule.core.build.data.collector.ProxyCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 15:09
 */
public class DataSourceBuilder {

    private static Gson gson = new Gson();

    /**
     * @param no
     * @param lineNo
     * @param field
     * @param manager
     * @param cacheMap
     * @return
     */
    public static BaseCollectorData buildDataCollector(String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        BaseCollectorData cache = BuilderCache.checkCache(BaseCollectorData.class, lineNo, field, cacheMap, no);
        if (Objects.nonNull(cache)) {
            return cache;
        }

        String dataSourceJsonStr = manager.getJsonStr("dataSource", no, lineNo, field);
        SceneStruct.DataSource dataSource = gson.fromJson(dataSourceJsonStr, SceneStruct.DataSource.class);
        String dataCategoryNo = dataSource.getDataCategoryNo();
        String dataSourceField = dataSource.getField();

        String jsonStr = manager.getJsonStr("dataCategory", dataCategoryNo, lineNo, field);
        SceneStruct.DataCategory dataCategory = gson.fromJson(jsonStr, SceneStruct.DataCategory.class);
        String name = dataCategory.getName();
        String sourceFrom = dataCategory.getSourceFrom();
        String sourceType = dataCategory.getSourceType();
        Integer priority = dataCategory.getPriority();

        DataCategoryStruct struct = new DataCategoryStruct(name, sourceFrom, sourceType, priority);
        KeyValueCollectorData keyValueCollectorData = new KeyValueCollectorData(sourceFrom, sourceType, dataSourceField);
        keyValueCollectorData.setDataCategoryStruct(struct);
        keyValueCollectorData.setValueType(dataSource.getType());
        keyValueCollectorData.setFormat(dataSource.getFormat());
        keyValueCollectorData.setKey(no);
        keyValueCollectorData.setDesc(dataCategory.getName());

        ProxyCollectorData proxyCollectorData = new ProxyCollectorData(keyValueCollectorData);
        BuilderCache.addCache(proxyCollectorData, ProxyCollectorData.class, lineNo, field, cacheMap, no);
        return proxyCollectorData;
    }

}
