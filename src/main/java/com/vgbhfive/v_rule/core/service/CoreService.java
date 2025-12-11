package com.vgbhfive.v_rule.core.service;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.entity.RequestEntity;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:09
 */
public interface CoreService {

    Scene getScene(String lineNo, String field) throws CoreException;

    CoreResult runScene(GlobalData globalData, RequestEntity requestEntity) throws CoreException;

}
