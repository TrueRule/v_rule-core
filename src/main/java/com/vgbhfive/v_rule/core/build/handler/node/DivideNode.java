package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.node.DivideNodeData;
import com.vgbhfive.v_rule.core.build.value.Value;
import org.springframework.stereotype.Service;

/**
 * 分流节点
 * @Author vgbhfive
 * @Date 2025/12/9 11:07
 */
@Service
public class DivideNode extends BaseNode<DivideNodeData> {

    @Override
    protected Value doRun(GlobalData globalData, Record record, DivideNodeData data) {
        return null;
    }

}
