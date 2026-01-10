package com.vgbhfive.v_rule.core.build.builder.node;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.DivideBuilder;
import com.vgbhfive.v_rule.core.build.builder.calculator.CalculatorBuilder;
import com.vgbhfive.v_rule.core.build.data.Data;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.data.node.DiversionNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.NodeTypeEnum;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:54
 */
@Service
public class DivideNodeBuilder extends NodeBuilder {

    @Resource
    private Gson gson;

    @Override
    public NodeTypeEnum type() {
        return NodeTypeEnum.DIVIDE;
    }

    /**
     * 分流器节点
     */
    @Override
    protected BaseNodeData doBuildNode(String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        // Divide -> CL/FLQ
        boolean isStrategy = no.startsWith("CL");
        boolean isDivide = no.startsWith("FLQ");
        Data nodeData = null;
        if (isStrategy) {
            nodeData = CalculatorBuilder.buildCalculator(no, "strategy", lineNo, field, manager, cacheMap);
        } else if (isDivide) {
            nodeData = DivideBuilder.buildDivide(no, lineNo, field, manager, cacheMap);
        } else {
            throw new CoreException(199, String.format("分流节点[%s]存在不支持的type", no));
        }
        return new DiversionNodeData(null, nodeData);
    }
}
