package com.vgbhfive.v_rule.core.build.builder.calculator;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.BuilderCache;
import com.vgbhfive.v_rule.core.build.data.calculator.BaseCalculatorData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategySetData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyTreeData;
import com.vgbhfive.v_rule.core.build.data.calculator.StrategyTreeDetailData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.build.expression.Expression;
import com.vgbhfive.v_rule.core.build.expression.ExpressionBuilder;
import com.vgbhfive.v_rule.core.common.enums.Mode;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.manager.Manager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2026/4/27 12:14
 */
@Service
public class RuleTreeCalculatorBuilder extends CalculatorBuilder {

    @Autowired
    private Gson gson;

    @Override
    public ServiceTypeEnum type() {
        return ServiceTypeEnum.RULE_TREE;
    }

    /**
     * @param jsonStr
     * @param lineNo
     * @param field
     * @param manager
     * @param cacheMap
     * @return
     * @throws CoreException
     */
    @Override
    public BaseCalculatorData doBuildCalculator(String jsonStr, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        SceneStruct.RuleTree ruleTree = gson.fromJson(jsonStr, SceneStruct.RuleTree.class);

        // mode
        Mode mode = Mode.AND;
        List<SceneStruct.RuleTreeDetail> detailList = ruleTree.getDetailList();
        if (detailList.isEmpty()) {
            throw new CoreException(-199, "");
        }
        for (SceneStruct.RuleTreeDetail detail : detailList) {
            if (detail.getPreIndex().equals(0)) {
                mode = Mode.getInstance(detail.getCombine());
            }
        }
        // detail
        Map<String, BaseCalculatorData> calculators = new HashMap<>();
        StrategyTreeDetailData sortDetail = buildSortDetail(detailList, calculators, lineNo, field, manager, cacheMap);

        StrategyTreeData strategyTreeData = new StrategyTreeData(mode, calculators, sortDetail);
        strategyTreeData.setKey(ruleTree.getNo());
        strategyTreeData.setDesc(ruleTree.getName());
        // 缓存
        StrategyTreeData cache = BuilderCache.checkCache(StrategyTreeData.class, lineNo, field, cacheMap, ruleTree.getNo());
        if (Objects.isNull(cache)){
            BuilderCache.addCache(strategyTreeData, StrategyTreeData.class, lineNo, field, cacheMap, ruleTree.getNo());
        }
        return strategyTreeData;
    }

    private StrategyTreeDetailData buildSortDetail(List<SceneStruct.RuleTreeDetail> detailList, Map<String, BaseCalculatorData> calculatorDataMap,
                                                         String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        if (Objects.isNull(detailList) || detailList.isEmpty()) {
            return null;
        }

        // 将原始数据转换为带子节点列表的树节点，并存入 Map 方便快速查找
        Map<Integer, StrategyTreeDetailData> nodeMap = new HashMap<>();
        for (SceneStruct.RuleTreeDetail raw : detailList) {
            StrategyTreeDetailData treeNode = new StrategyTreeDetailData();
            treeNode.setIndex(raw.getIndex());
            treeNode.setRuleNo(raw.getRuleNo());
            treeNode.setType(raw.getRuleType());
            treeNode.setCombine(raw.getCombine());
            treeNode.setSortDetails(new ArrayList<>()); // 初始化子节点列表
            nodeMap.put(raw.getIndex(), treeNode);
            if (raw.getNodeType().equals(1)) {
                BaseCalculatorData tmpData = getBuildData(raw.getRuleType(), raw.getRuleNo(), lineNo, field, manager, cacheMap);
                calculatorDataMap.put(raw.getRuleNo(), tmpData);
            }
        }

        // 再次遍历原始数据，根据 preIndex 组装父子关系
        StrategyTreeDetailData rootNode = null;
        for (SceneStruct.RuleTreeDetail detail : detailList) {
            StrategyTreeDetailData currentNode = nodeMap.get(detail.getIndex());
            Integer preIndex = detail.getPreIndex();

            if (Objects.isNull(preIndex) || !nodeMap.containsKey(preIndex)) {
                rootNode = currentNode;
            } else {
                StrategyTreeDetailData parentNode = nodeMap.get(preIndex);
                parentNode.getSortDetails().add(currentNode);
            }
        }
        return rootNode;
    }

    private BaseCalculatorData getBuildData(String type, String no, String lineNo, String field, Manager manager, Map<String, Map<String, Object>> cacheMap) throws CoreException {
        BaseCalculatorData calculatorData = null;
        switch (type) {
            case "rule":
                calculatorData = CalculatorBuilder.buildCalculator(no, type, lineNo, field, manager, cacheMap);
                break;
            case "rule_set":
                calculatorData = CalculatorBuilder.buildCalculator(no, type, lineNo, field, manager, cacheMap);
                break;
            case "rule_tree":
                calculatorData = CalculatorBuilder.buildCalculator(no, type, lineNo, field, manager, cacheMap);
                break;
            default:
                throw new CoreException(199, String.format("异常的规则类型:[%s]", type));
        }
        return calculatorData;
    }


}
