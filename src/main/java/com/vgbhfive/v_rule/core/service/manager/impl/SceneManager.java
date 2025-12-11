package com.vgbhfive.v_rule.core.service.manager.impl;

import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:29
 */
@Service
@Getter
public class SceneManager extends RedisBaseManager {

    private static final String CORE_PREFIX = "v_rule:%s:%s:%s";

    private static final String VERSION_PREFIX = "v_rule:%s:%s:version";

    private Map<String, Map<String, String>> cacheMap = new HashMap<>();

    private Map<String, String> versionMap = new HashMap<>();

    @Override
    protected String getCorePrefix() {
        return CORE_PREFIX;
    }

    @Override
    protected String getVersionPrefix() {
        return VERSION_PREFIX;
    }

}
