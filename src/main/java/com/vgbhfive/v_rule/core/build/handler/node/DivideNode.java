package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.DiversionItem;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.data.node.DivideNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 流程图
 * @Author vgbhfive
 * @Date 2025/12/8 11:46
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.DIVIDE)
public class DivideNode extends BaseNode<DivideNodeData> {

    private static final Logger logger = LoggerFactory.getLogger(DivideNode.class);

    /**
     * @param globalData
     * @param record
     * @param data
     * @return
     */
    @Override
    protected Value doRun(GlobalData globalData, Record record, DivideNodeData data) throws CoreException {
        Value v = null;
        // 入口节点
        BaseNodeData currNodeData = data.getEntryNodeData();
        while (true) {
            logger.info("DivideNode - dataType: " + currNodeData.getDataType() + ", serviceType: " +  currNodeData.getServiceType());
            globalData.setLastRunDivideNo(currNodeData.getKey());
            RunResult runResult = HandlerFactory.getHandler(currNodeData.getDataType(), currNodeData.getServiceType()).
                    getValue(globalData, currNodeData);
            record.addSubNodeResult(runResult.getRecord());
            Value result = runResult.getValue();
            if (Objects.isNull(result)) {
                v = Decision.REJECT.getV();
                record.setDesc("node run result is null");
                record.setHitRule(Objects.isNull(runResult.getRecord()) ? currNodeData.getKey() : runResult.getRecord().getHitRule());
                break;
            }

            v = result;
            if (currNodeData.getNodeType().isValue()) {
                globalData.setLastRunValue(result);
            }

            // 分流
            DiversionItem diversionItem = HandlerFactory.getNode(currNodeData).getDiversionItemByValue(result, currNodeData);
            if (Objects.isNull(diversionItem)) {
                // 没有分流节点，则根据结果返回
                Decision d = Decision.valueOf(result);
                if (Objects.nonNull(d)) {
                    v = d.getV();
                } else {
                    v = Decision.REJECT.getV();
                }
                record.setDesc(Objects.isNull(runResult.getRecord()) ? currNodeData.getDesc() : runResult.getRecord().getDesc());
                record.setHitRule(runResult.getRecord().getHitRule());
                break;
            }

            // 下一个节点
            BaseNodeData nextNodeData = diversionItem.getNextNodeData();
            if (Objects.isNull(nextNodeData)) {
                String message = String.format("分流未设置下一个节点，currNode: %s, nextNode: %s", currNodeData, nextNodeData);
                record.setDesc(message);
                throw new CoreException(199, message);
            }
            currNodeData = nextNodeData;
        }

        // 分流器只有 accept reject review 结果
        if (data.getEntryNodeData().getNodeType().equals(NodeTypeEnum.DIVIDE)) {
            Decision d = Decision.valueOf(v);
            if (Objects.isNull(d)) {
                v = Decision.REJECT.getV();
            } else {
                v = d.getV();
            }
        }
        record.setResult(v);
        return v;
    }

}
