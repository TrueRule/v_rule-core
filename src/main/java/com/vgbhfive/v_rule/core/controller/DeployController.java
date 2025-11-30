package com.vgbhfive.v_rule.core.controller;

import com.vgbhfive.v_rule.core.common.aop.Log;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/11/30 0:34
 */
@RestController
@RequestMapping("/deploy")
public class DeployController {

    @PostMapping("/scene/setRedis")
    @Log
    public ResponseContent scene() {
        return ResponseContent.success();
    }

}
