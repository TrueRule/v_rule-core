package com.vgbhfive.v_rule.core.build.handler.collector;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.collector.KeyValueCollectorData;
import org.springframework.stereotype.Service;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:39
 */
@Service
public class KeyValueCollector extends BaseCollector<KeyValueCollectorData> {

    @Override
    public RunResult doValue(GlobalData globalData, KeyValueCollectorData data) {
        return null;
    }

}
