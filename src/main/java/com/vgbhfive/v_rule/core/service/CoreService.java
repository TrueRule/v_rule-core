package com.vgbhfive.v_rule.core.service;

import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import com.vgbhfive.v_rule.core.dto.scene.Scene;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:09
 */
public interface CoreService {

    Scene getScene();

    CoreResult runScene();

}
