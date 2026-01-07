package com.vgbhfive.v_rule.core.build.caller.local;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 10:43
 */
@Service
@CallerService(sourceFrom = "local", sourceType = "basicInfo")
public class LocalBasicInfoCaller extends BaseLocalCaller {

    @Override
    public Object doGetData(GlobalData globalData) {
        return globalData.getRequest().getBasic_info();
    }

}
