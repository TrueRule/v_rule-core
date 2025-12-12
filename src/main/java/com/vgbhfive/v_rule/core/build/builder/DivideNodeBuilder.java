package com.vgbhfive.v_rule.core.build.builder;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.enums.NodeType;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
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
    public NodeType type() {
        return NodeType.DIVIDE;
    }

    /**
     * 分流器节点
     */
    @Override
    protected BaseNodeData doBuildNode(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        // Divide
        SceneStruct.Divide divide = gson.fromJson(jsonStr, SceneStruct.Divide.class);

        // accessStrategy -> calculatorBuilder
        // riskStrategy -> calculatorBuilder

        // interest、period、limit、custom -> ProductNodeBuilder

        return null;
    }
}
