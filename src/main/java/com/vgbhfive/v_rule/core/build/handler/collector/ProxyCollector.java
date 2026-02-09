package com.vgbhfive.v_rule.core.build.handler.collector;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.collector.BaseCollectorData;
import com.vgbhfive.v_rule.core.build.data.collector.ProxyCollectorData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * @author: vgbhfive
 * @date: 2026/1/10 20:48
 */
@Service
@CoreService(dataType = DataTypeEnum.COLLECTOR, serviceType = ServiceTypeEnum.PROXY)
public class ProxyCollector implements Collector<ProxyCollectorData> {

    private static final Logger logger = LoggerFactory.getLogger(ProxyCollector.class);

    @Override
    public DataCategoryStruct getDataCategoryStruct(ProxyCollectorData data) {
        return data.getCollectorData().getDataCategoryStruct();
    }

    @Override
    public RunResult getValue(GlobalData globalData, ProxyCollectorData data) throws CoreException {
        BaseCollectorData target = data.getCollectorData();
        logger.info("proxy - dataType: " + target.getDataType() + ", serviceType: " +  target.getServiceType());
        RunResult runResult = HandlerFactory.getHandler(target.getDataType(), target.getServiceType()).getValue(globalData, target);
        globalData.setUsedData(target.getKey(), target.getDesc(), runResult.getValue());
        return runResult;
    }

    @Override
    public String getDesc(ProxyCollectorData data) {
        return data.getCollectorData().getDesc();
    }

    @Override
    public String getKey(ProxyCollectorData data) {
        return data.getCollectorData().getKey();
    }
}
