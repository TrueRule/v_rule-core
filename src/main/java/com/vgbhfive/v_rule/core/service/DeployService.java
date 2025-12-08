package com.vgbhfive.v_rule.core.service;

import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.deploy.DeploySceneStruct;

/**
 * @author: vgbhfive
 * @date: 2025/12/6 21:28
 */
public interface DeployService {

    ResponseContent deploy(DeploySceneStruct deploySceneStruct);

}
