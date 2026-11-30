package com.vgbhfive.v_rule.core.controller;

import com.vgbhfive.v_rule.core.common.aop.Log;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import com.vgbhfive.v_rule.core.service.SceneService;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/11/30 0:33
 */
@RestController
@RequestMapping("/scene")
public class SceneController {

    @Resource
    private SceneService sceneService;

    @PostMapping("/line/{lineNo}/field/{field}")
    @Log
    public ResponseContent scene(@PathVariable String lineNo, @PathVariable String field, @RequestBody SceneRequest request) {
        return sceneService.scene(lineNo, field, request, RunModeEnum.NORMAL);
    }

}
