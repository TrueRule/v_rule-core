package com.vgbhfive.v_rule.core.controller;

import com.vgbhfive.v_rule.core.common.aop.Log;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.service.DataCacheService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;

/**
 * @author: vgbhfive
 * @date: 2026/1/13 22:20
 */
@RestController
@RequestMapping("/data")
public class DataCacheController {

    @Resource
    private DataCacheService dataCacheService;

    @PostMapping("/cache/{reqId}")
    @Log
    public ResponseContent cache(@PathVariable String reqId) {
        return dataCacheService.cache(reqId);
    }

}
