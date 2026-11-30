package com.vgbhfive.v_rule.core.service.builder.impl;

import com.vgbhfive.v_rule.core.service.manager.Manager;
import com.vgbhfive.v_rule.core.service.manager.impl.SceneManager;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:33
 */
@Service
public class SceneBuildServiceImpl extends BaseBuildService {

    @Resource
    private SceneManager sceneManager;

    private Map<String, Map<String, Object>> nodeCacheMap = new HashMap<>();

    @Override
    protected Map<String, Map<String, Object>> getNodeCacheMap() {
        return this.nodeCacheMap;
    }

    @Override
    protected Manager getManager() {
        return this.sceneManager;
    }

    @Override
    public void destroy(String lineNo, String scene) {
        String cacheKey = String.format("%s_%s", lineNo, scene);
        if (nodeCacheMap.containsKey(cacheKey)) {
            nodeCacheMap.get(cacheKey).clear();
        }
        getManager().destroy(lineNo, scene);
    }
}
