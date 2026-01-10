package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.node.DiversionNodeData;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * 分流节点
 * @Author vgbhfive
 * @Date 2025/12/9 11:07
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.DIVERSION)
public class DiversionNode extends BaseNode<DiversionNodeData> {

    @Override
    protected Value doRun(GlobalData globalData, Record record, DiversionNodeData data) {
        return null;
    }

}
