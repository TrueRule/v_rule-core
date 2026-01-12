package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.node.ProductNodeData;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import org.springframework.stereotype.Service;

/**
 * 产品节点
 * @Author vgbhfive
 * @Date 2025/12/8 11:47
 */
@Service
@CoreService(dataType = DataTypeEnum.NODE, serviceType = ServiceTypeEnum.PRODUCT)
public class ProductNode extends BaseNode<ProductNodeData> {

    /**
     * TODO
     * @param globalData
     * @param record
     * @param data
     * @return
     */
    @Override
    protected Value doRun(GlobalData globalData, Record record, ProductNodeData data) {
        // 利率 interest
        for (BaseCalculatorData interest : data.getInterestCalculatorData()) {
            
        }

        // 账期 period
        for (BaseCalculatorData period : data.getPeriodCalculatorData()) {

        }

        // 额度 limit
        for (BaseCalculatorData limit : data.getLimitCalculatorData()) {

        }

        // 自定义 custom
        for (BaseCalculatorData custom : data.getCustomCalculatorData()) {

        }

        return Decision.REJECT.getV();
    }

}
