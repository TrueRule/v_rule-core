package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.node.ValueNodeData;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * 值节点
 * @Author vgbhfive
 * @Date 2025/12/8 11:47
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.VALUE)
public class ValueNode extends BaseNode<ValueNodeData> {

    @Override
    protected Value doRun(GlobalData globalData, Record record, ValueNodeData data) {
        record.setResult(data.getValue()).setDesc(data.getValue().doGetStringValue());
        return data.getValue();
    }

}
