package com.vgbhfive.v_rule.core.build.handler.node;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.RunResult;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.node.ProductNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.product.Custom;
import com.vgbhfive.v_rule.core.dto.product.Interest;
import com.vgbhfive.v_rule.core.dto.product.Limit;
import com.vgbhfive.v_rule.core.dto.product.Period;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * 产品节点
 * @Author vgbhfive
 * @Date 2025/12/8 11:47
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.PRODUCT)
public class ProductNode extends BaseNode<ProductNodeData> {

    @Autowired
    private Gson gson;

    @Override
    protected Value doRun(GlobalData globalData, Record record, ProductNodeData data) throws CoreException {
        // 利率 interest
        for (BaseCalculatorData interest : data.getInterestCalculatorData()) {
            List<Interest> interestList = globalData.createOrGetInterestList();
            RunResult runResult = HandlerFactory.getHandler(interest.getDataType(), interest.getServiceType()).
                    getValue(globalData, interest);
            record.setHitRule(Objects.isNull(runResult.getRecord()) ? interest.getKey() : runResult.getRecord().getHitRule());
            record.addSubNodeResult(runResult.getRecord());
            interestList.add(gson.fromJson(runResult.getRecord().getDesc(), Interest.class));
        }

        // 账期 period
        for (BaseCalculatorData period : data.getPeriodCalculatorData()) {
            List<Period> periodList = globalData.createOrGetPeriodList();
            RunResult runResult = HandlerFactory.getHandler(period.getDataType(), period.getServiceType()).
                    getValue(globalData, period);
            record.setHitRule(Objects.isNull(runResult.getRecord()) ? period.getKey() : runResult.getRecord().getHitRule());
            record.addSubNodeResult(runResult.getRecord());
            periodList.add(gson.fromJson(runResult.getRecord().getDesc(), Period.class));
        }

        // 额度 limit
        for (BaseCalculatorData limit : data.getLimitCalculatorData()) {
            List<Limit> limitList = globalData.createOrGetLimitList();
            RunResult runResult = HandlerFactory.getHandler(limit.getDataType(), limit.getServiceType()).
                    getValue(globalData, limit);
            record.setHitRule(Objects.isNull(runResult.getRecord()) ? limit.getKey() : runResult.getRecord().getHitRule());
            record.addSubNodeResult(runResult.getRecord());
            limitList.add(gson.fromJson(runResult.getRecord().getDesc(), Limit.class));
        }

        // 自定义 custom
        for (BaseCalculatorData custom : data.getCustomCalculatorData()) {
            List<Custom> customList = globalData.createOrGetCustomList();
            RunResult runResult = HandlerFactory.getHandler(custom.getDataType(), custom.getServiceType()).
                    getValue(globalData, custom);
            record.setHitRule(Objects.isNull(runResult.getRecord()) ? custom.getKey() : runResult.getRecord().getHitRule());
            record.addSubNodeResult(runResult.getRecord());
            customList.add(gson.fromJson(runResult.getRecord().getDesc(), Custom.class));
        }

        return Decision.REJECT.getV();
    }

}
