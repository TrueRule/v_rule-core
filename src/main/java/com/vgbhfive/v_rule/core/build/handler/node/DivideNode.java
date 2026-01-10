package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.node.DivideNodeData;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * 流程图
 * @Author vgbhfive
 * @Date 2025/12/8 11:46
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.DIVIDE)
public class DivideNode extends BaseNode<DivideNodeData> {

    /**
     * TODO
     * @param globalData
     * @param record
     * @param data
     * @return
     */
    @Override
    protected Value doRun(GlobalData globalData, Record record, DivideNodeData data) {

        while (true) {

            break;
        }

        return null;
    }

}
