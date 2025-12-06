package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.common.utils.RedisUtil;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.deploy.DeploySceneStruct;
import com.vgbhfive.v_rule.core.service.DeployService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.UUID;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/6 21:32
 */
@Service
public class DeployServiceImpl implements DeployService {

    @Resource
    private RedisUtil redisUtil;

    @Override
    public ResponseContent deploy(DeploySceneStruct deploySceneStruct) {
        // 场景数据保存在redis
        redisUtil.multiSet(deploySceneStruct.getKv());

        // 更新最新场景版本号
        String key = String.format(deploySceneStruct.getCoreVersion(), deploySceneStruct.getLineNo(), deploySceneStruct.getSceneNo());
        String version = version();
        redisUtil.set(key, version);
        return ResponseContent.success(version);
    }

    /**
     * 策略版本号
     * @return
     */
    private String version() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String date = sdf.format(System.currentTimeMillis());
        return String.format("%s_%s", UUID.randomUUID().toString().replace("-", ""), date);
    }

}
