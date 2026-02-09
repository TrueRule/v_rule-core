package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.data.node.DiversionNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * 分流节点
 * @Author vgbhfive
 * @Date 2025/12/9 11:07
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.DIVERSION)
public class DiversionNode extends BaseNode<DiversionNodeData> {

    private static final Logger logger = LoggerFactory.getLogger(DiversionNode.class);

    @Override
    protected Value doRun(GlobalData globalData, Record record, DiversionNodeData data) throws CoreException {
        Data baseData = data.getBaseData();
        logger.info("diversion - dataType: " + baseData.getDataType() + ", serviceType: " +  baseData.getServiceType());
        RunResult runResult = HandlerFactory.getHandler(baseData.getDataType(), baseData.getServiceType()).
                getValue(globalData, baseData);
        Value r = runResult.getValue();
        record.addSubNodeResult(runResult.getRecord());
        record.setResult(r);
        record.setHitRule(Objects.isNull(runResult.getRecord()) ? baseData.getKey() : runResult.getRecord().getHitRule());

        if (Objects.isNull(data.getRangeList())) {
            record.setDesc(Objects.isNull(runResult.getRecord()) ? baseData.getDesc() : runResult.getRecord().getDesc());
            return r;
        }
        Value range = matchRange(r, data);
        if (Objects.isNull(range)) {
            record.setResult(Decision.REJECT).
                    setDesc(String.format("[%s]-[%s] not in range", baseData.getDesc(), r));
            return Decision.REJECT.getV();
        }
        record.setResult(range).
                setDesc(String.format("[%s]-[%s] in range", baseData.getDesc(), r));
        return range;
    }

    private Value matchRange(Value v, DiversionNodeData data) {
        for (Value range : data.getRangeList()) {
            if (range.isInRange(v)) {
                return range;
            }
        }
        return null;
    }

}
