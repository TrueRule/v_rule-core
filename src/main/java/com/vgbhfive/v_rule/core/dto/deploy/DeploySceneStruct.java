package com.vgbhfive.v_rule.core.dto.deploy;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/12/6 21:31
 */
@Data
@AllArgsConstructor
public class DeploySceneStruct {

    private String coreVersion;

    private String lineNo;

    private String sceneNo;

    private Map<String, String> kv;

}
