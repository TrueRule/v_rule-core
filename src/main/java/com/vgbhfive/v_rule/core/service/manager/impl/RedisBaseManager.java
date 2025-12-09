package com.vgbhfive.v_rule.core.service.manager.impl;

import com.vgbhfive.v_rule.core.common.utils.RedisUtil;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:30
 */
@Component
public abstract class RedisBaseManager implements Manager {

    @Resource
    public RedisUtil redisUtil;

}
