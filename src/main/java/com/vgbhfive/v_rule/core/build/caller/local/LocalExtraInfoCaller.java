package com.vgbhfive.v_rule.core.build.caller.local;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 10:45
 */
@Service
@CallerService(sourceFrom = "local", sourceType = "extraInfo")
public class LocalExtraInfoCaller extends BaseLocalCaller {

    @Override
    public Object doGetData(GlobalData globalData) {
        return globalData.getRequest().extra_info;
    }

}
