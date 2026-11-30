package com.vgbhfive.v_rule.core.service.manager.impl;

import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.utils.RedisUtil;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.util.Strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:30
 */
@Component
public abstract class RedisBaseManager implements Manager {

    private static final Logger logger = LoggerFactory.getLogger(RedisBaseManager.class);

    private static final String cacheKey = "%s_%s";

    @Resource
    public RedisUtil redisUtil;

    @Override
    public void loadJsonStr(List<String> typeNoList, String lineNo, String field) throws CoreException {
        List<String> loadTypeNoList = new ArrayList<>();
        typeNoList.forEach(no -> {
            if (Objects.isNull(this.getCacheMap().get(no))) {
                loadTypeNoList.add(no);
            }
        });

        if (!loadTypeNoList.isEmpty()) {
            if (loadTypeNoList.size() == 1) {
                // 单独加载
                String typeNo = loadTypeNoList.get(0);
                String json = redisUtil.get(String.format(getCorePrefix(), lineNo, field, typeNo));
                if (Objects.nonNull(json) && !json.isEmpty()) {
                    setJsonStr(typeNo, json, lineNo, field);
                } else {
                    logger.info("only missing no: {}", typeNo);
                    throw new CoreException(401, "构建场景配置信息未找到");
                }
            } else {
                // 批量加载
                List<String> redisKey = new ArrayList<>();
                loadTypeNoList.forEach(no -> {
                    redisKey.add(String.format(getCorePrefix(), lineNo, field, no));
                });
                List<String> resultList = redisUtil.multiGet(redisKey);
                int idx = 0;
                for (String typeNo : loadTypeNoList) {
                    String json = resultList.get(idx);
                    if (Objects.nonNull(json) && !json.isEmpty()) {
                        setJsonStr(typeNo, json, lineNo, field);
                    } else {
                        logger.info("batch missing no: {}", typeNo);
                        throw new CoreException(401, "构建场景配置信息未找到");
                    }
                    idx++;
                }
            }
        }
    }

    @Override
    public void loadJsonStr(String type, String no, String lineNo, String field) throws CoreException {
        List<String> idList = new LinkedList<>();
        idList.add(String.format("%s_%s", type, no));
        this.loadJsonStr(idList, lineNo, field);
    }

    @Override
    public void loadJsonStr(String typeNo, String lineNo, String field) throws CoreException {
        List<String> idList = new LinkedList<>();
        idList.add(typeNo);
        this.loadJsonStr(idList, lineNo, field);
    }

    @Override
    public String getJsonStr(String type, String no, String lineNo, String field) throws CoreException {
        String typeNo = String.format("%s_%s", type, no);
        return getJsonStr(typeNo, lineNo, field);
    }

    @Override
    public String getJsonStr(String typeNo, String lineNo, String field) throws CoreException {
        String cacheKey = cacheKey(lineNo, field);
        String json = null;
        if (this.getCacheMap().containsKey(cacheKey)) {
            json = this.getCacheMap().get(cacheKey).get(typeNo);
        }
        if (Objects.isNull(json)) {
            this.loadJsonStr(typeNo, lineNo, field);
        }
        return this.getCacheMap().get(cacheKey).get(typeNo);
    }

    @Override
    public void setJsonStr(String typeNo, String json, String lineNo, String field) {
        String cacheKey = cacheKey(lineNo, field);
        if (!this.getCacheMap().containsKey(cacheKey)) {
            this.getCacheMap().put(cacheKey, new HashMap<>(64));
        }
        this.getCacheMap().get(cacheKey).put(typeNo, json);
    }

    @Override
    public boolean checkoutVersion(String lineNo, String scene) throws CoreException {
        if (Strings.isBlank(lineNo)) {
            throw new CoreException(199, "未配置业务线标识");
        }
        String version = redisUtil.get(versionKey(lineNo, scene));

        String cacheKey = cacheKey(lineNo, scene);
        if (Objects.isNull(version)) {
            return true;
        } else if (version.equals(getVersionMap().containsKey(cacheKey))) {
            return false;
        }
        this.getVersionMap().put(cacheKey, version);
        this.getCacheMap().put(cacheKey, new HashMap<>(64));
        return true;
    }

    private String versionKey(String lineNo, String scene) {
        return String.format(getVersionPrefix(), lineNo, scene);
    }

    private String cacheKey(String lineNo, String scene) {
        return String.format(cacheKey, lineNo, scene);
    }

    @Override
    public void destroy(String lineNo, String scene) {
        String cacheKey = this.cacheKey(lineNo, scene);
        if (this.getCacheMap().containsKey(cacheKey)) {
            this.getCacheMap().get(cacheKey).clear();
        }
    }

    protected abstract Map<String, String> getVersionMap();

    protected abstract Map<String, Map<String, String>> getCacheMap();

    protected abstract String getCorePrefix();

    protected abstract String getVersionPrefix();

}
