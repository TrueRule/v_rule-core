package com.vgbhfive.v_rule.core.service;

import com.vgbhfive.v_rule.core.dto.ResponseContent;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2026/1/13 22:22
 */
public interface DataCacheService {

    ResponseContent cache(String reqId);

}
