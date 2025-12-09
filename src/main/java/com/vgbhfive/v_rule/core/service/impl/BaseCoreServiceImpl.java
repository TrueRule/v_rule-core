package com.vgbhfive.v_rule.core.service.impl;

import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.service.CoreService;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:10
 */
@Service
public abstract class BaseCoreServiceImpl implements CoreService {

    @Override
    public Scene getScene() {
        return null;
    }

    @Override
    public CoreResult runScene() {
        return null;
    }

    protected abstract Manager getManager();

    protected abstract BuildService getBuilderService();

}
