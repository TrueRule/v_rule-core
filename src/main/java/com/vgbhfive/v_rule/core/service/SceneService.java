package com.vgbhfive.v_rule.core.service;

import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.scene.CoreResult;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/6 21:41
 */
public interface SceneService {

    ResponseContent<CoreResult> scene(String lineNo, String field, SceneRequest request, RunModeEnum mode);

}
