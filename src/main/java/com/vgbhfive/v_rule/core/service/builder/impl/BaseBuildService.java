package com.vgbhfive.v_rule.core.service.builder.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.build.builder.GraphBuilder;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.service.builder.BuildService;
import com.vgbhfive.v_rule.core.service.manager.Manager;

import javax.annotation.Resource;
import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:32
 */
public abstract class BaseBuildService implements BuildService {

    @Resource
    private Gson gson;

    @Override
    public Scene buildScene(String lineNo, String field) throws CoreException {
        // 1. 加载场景级的配置信息
        Manager manager = getManager();
        Map<String, Map<String, Object>> cacheMap = getNodeCacheMap();

        String sceneJson = manager.getJsonStr("scene", field, lineNo, field);
        SceneStruct.Scene redisScene = gson.fromJson(sceneJson, SceneStruct.Scene.class);
        List<SceneStruct.Divide> divideList = new ArrayList<>();
        List<String> typeNoList = new ArrayList<>();
        List<String> strategyNoList = new ArrayList<>();
        List<String> interestNoList = new ArrayList<>();
        List<String> periodNoList = new ArrayList<>();
        List<String> limitNoList = new ArrayList<>();
        List<String> customNoList = new ArrayList<>();
        for (String no : redisScene.getDivideNoList()) {
            SceneStruct.Divide redisDivide = gson.fromJson(manager.getJsonStr("divide", no, lineNo, field), SceneStruct.Divide.class);
            divideList.add(redisDivide);
            typeNoList.add(String.format("%s_%s", "strategy", redisDivide.getAccessStrategyNo()));
            typeNoList.add(String.format("%s_%s", "strategy", redisDivide.getRiskStrategyNo()));
            strategyNoList.add(redisDivide.getAccessStrategyNo());
            strategyNoList.add(redisDivide.getRiskStrategyNo());
            for (String interestNo : redisDivide.getProductInterestNoList()) {
                typeNoList.add(String.format("%s_%s", "interest", interestNo));
                interestNoList.add(interestNo);
            }
            for (String periodNo : redisDivide.getProductPeriodNoList()) {
                typeNoList.add(String.format("%s_%s", "period", periodNo));
                periodNoList.add(periodNo);
            }
            for (String limitNo : redisDivide.getProductLimitNoList()) {
                typeNoList.add(String.format("%s_%s", "limit", limitNo));
                limitNoList.add(limitNo);
            }
            for (String customNo : redisDivide.getProductCustomNoList()) {
                typeNoList.add(String.format("%s_%s", "custom", customNo));
                customNoList.add(customNo);
            }
        }
        manager.loadJsonStr(typeNoList, lineNo, field);

        List<String> ruleNoList = new ArrayList<>();
        List<String> ruleSetNoList = new ArrayList<>();
        for (String strategyNo : strategyNoList) {
            SceneStruct.Strategy redisStrategy = gson.fromJson(manager.getJsonStr("strategy", strategyNo, lineNo, field), SceneStruct.Strategy.class);
            ruleNoList.addAll(redisStrategy.getRuleNoList());
            ruleSetNoList.addAll(redisStrategy.getRuleSetNoList());
        }
        // 递归处理ruleSet 获取所有的rule
        getRuleSetList(manager, lineNo, field, ruleSetNoList, ruleNoList, ruleSetNoList);
        List<String> dataSourceNoList = new ArrayList<>();
        for (String interestNo : interestNoList) {
            SceneStruct.ProductInterest productInterest = gson.fromJson(manager.getJsonStr("interest", interestNo, lineNo, field), SceneStruct.ProductInterest.class);
            if (productInterest.getValueType().equals("dataSource")) {
                dataSourceNoList.add(productInterest.getValue());
            }
        }
        for (String periodNo : periodNoList) {
            SceneStruct.ProductPeriod productPeriod = gson.fromJson(manager.getJsonStr("period", periodNo, lineNo, field), SceneStruct.ProductPeriod.class);
            if (productPeriod.getValueType().equals("dataSource")) {
                dataSourceNoList.add(productPeriod.getValue());
            }
        }
        for (String limitNo : limitNoList) {
            SceneStruct.ProductLimit productLimit = gson.fromJson(manager.getJsonStr("limit", limitNo, lineNo, field), SceneStruct.ProductLimit.class);
            if (productLimit.getValueType().equals("dataSource")) {
                dataSourceNoList.add(productLimit.getValue());
            }
        }
        for (String customNo : customNoList) {
            SceneStruct.ProductCustom productCustom = gson.fromJson(manager.getJsonStr("custom", customNo, lineNo, field), SceneStruct.ProductCustom.class);
            for (SceneStruct.ProductCustomDetail productCustomDetail : productCustom.getProductCustomDetailList()) {
                if (productCustomDetail.getValueType().equals("dataSource")) {
                    dataSourceNoList.add(productCustomDetail.getValue());
                }
            }
        }
        for (String ruleNo : ruleNoList) {
            SceneStruct.Rule rule = gson.fromJson(manager.getJsonStr("rule", ruleNo, lineNo, field), SceneStruct.Rule.class);
            dataSourceNoList.add(rule.getDataSourceNo());
            if (rule.getThresholdType().equals("dataSource")) {
                dataSourceNoList.add(rule.getThreshold());
            }
        }

        // 2. 加载场景级下的所有数据 -> buildGraph[GraphBuilder]
        Scene scene = new Scene(field);
        BaseNodeData entry = GraphBuilder.buildGraph(divideList, lineNo, field, manager, cacheMap);
        scene.setEntry(entry);

        // 3. 加载数据源分类、数据源
        List<String> dataCategoryNoList = new ArrayList<>();
        for (String dataSourceNo : dataSourceNoList) {
            SceneStruct.DataSource dataSource = gson.fromJson(manager.getJsonStr("dataSource", dataSourceNo, lineNo, field), SceneStruct.DataSource.class);
            dataCategoryNoList.add(dataSource.getDataCategoryNo());
        }
        System.out.println(dataSourceNoList);
        System.out.println(dataCategoryNoList);
        scene.setDataCategoryStructList(null);
        return scene;
    }

    private void getRuleSetList(Manager manager, String lineNo, String field, List<String> nextRuleSetNoList, List<String> ruleNoList, List<String> ruleSetNoList) throws CoreException {
        List<String> tmpRuleSetNoList = new ArrayList<>();
        for (String ruleSetNo : nextRuleSetNoList) {
            SceneStruct.RuleSet ruleSet = gson.fromJson(manager.getJsonStr("ruleSet", ruleSetNo, lineNo, field), SceneStruct.RuleSet.class);
            String no1 = ruleSet.getFirstNo();
            String type1 = ruleSet.getFirstType();
            if (type1.equals("rule")) {
                ruleNoList.add(no1);
            }
            if (type1.equals("ruleSet") && !ruleSetNoList.contains(no1)) {
                ruleSetNoList.add(no1);
                tmpRuleSetNoList.add(no1);
            }
            String no2 = ruleSet.getSecondNo();
            String type2 = ruleSet.getSecondType();
            if (type2.equals("rule")) {
                ruleNoList.add(no2);
            }
            if (type2.equals("ruleSet") && !ruleSetNoList.contains(no1)) {
                ruleSetNoList.add(no2);
                tmpRuleSetNoList.add(no2);
            }
        }
        if (!tmpRuleSetNoList.isEmpty()) {
            getRuleSetList(manager, lineNo, field, tmpRuleSetNoList, ruleNoList, ruleSetNoList);
        }
    }

    protected abstract Map<String, Map<String, Object>> getNodeCacheMap();

    protected abstract Manager getManager();

}
