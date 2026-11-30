package com.vgbhfive.v_rule.core.controller;

import com.vgbhfive.v_rule.core.build.factory.CallerFactory;
import com.vgbhfive.v_rule.core.common.aop.Log;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryLocalTable;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryTrial;
import com.vgbhfive.v_rule.core.dto.deploy.DeploySceneStruct;
import com.vgbhfive.v_rule.core.service.DeployService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2025/11/30 0:34
 */
@RestController
@RequestMapping("/deploy")
public class DeployController {

    @Resource
    private DeployService deployService;

    /**
     * 场景上线
     * @param deploySceneStruct
     * @return
     */
    @PostMapping("/scene")
    @Log
    public ResponseContent scene(@RequestBody DeploySceneStruct deploySceneStruct) {
        return deployService.deploy(deploySceneStruct);
    }

    @PostMapping("/trial")
    @Log
    public ResponseContent trial(@RequestBody DataCategoryTrial trial) {
        Object obj = CallerFactory.getCaller(trial.getSourceFrom(), trial.getSourceType()).trial(trial.getDetailList(), trial.getDetailCalcList());
        return ResponseContent.success(obj);
    }

    @PostMapping("/tables")
    @Log
    public ResponseContent tables() {
        return deployService.tableList();
    }

    @PostMapping("/columns")
    @Log
    public ResponseContent columns(@RequestBody DataCategoryLocalTable localTable) {
        return deployService.tableColumns(localTable);
    }

}
