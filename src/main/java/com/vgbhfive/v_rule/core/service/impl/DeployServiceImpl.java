package com.vgbhfive.v_rule.core.service.impl;

import com.google.gson.Gson;
import com.vgbhfive.v_rule.core.common.utils.RedisUtil;
import com.vgbhfive.v_rule.core.dto.ResponseContent;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryLocalTable;
import com.vgbhfive.v_rule.core.dto.deploy.DeploySceneStruct;
import com.vgbhfive.v_rule.core.dto.scene.SceneStruct;
import com.vgbhfive.v_rule.core.mapper.LocalTableMapper;
import com.vgbhfive.v_rule.core.service.DeployService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author: vgbhfive
 * @date: 2025/12/6 21:32
 */
@Service
public class DeployServiceImpl implements DeployService {

    @Resource
    private RedisUtil redisUtil;
    @Resource
    private Gson gson;
    @Autowired
    private LocalTableMapper localTableMapper;

    @Override
    public ResponseContent deploy(DeploySceneStruct deploySceneStruct) {
        // 场景数据保存在redis
        redisUtil.multiSet(deploySceneStruct.getKv());
        List<SceneStruct.Divide> divideList = new ArrayList<>();
        deploySceneStruct.getKv().keySet().forEach(key -> {
            if (key.contains("divide")) {
                String value = deploySceneStruct.getKv().get(key);
                SceneStruct.Divide divide = gson.fromJson(value, SceneStruct.Divide.class);
                divide.setKey(key);
                divideList.add(divide);
            }
        });
        divideList.sort((d1, d2) -> Integer.compare(d1.getPriority(), d2.getPriority()));
        buildDivide(divideList);
        Map<String, String> divideKv = new HashMap<>();
        divideList.forEach(divide -> {
            divideKv.put(divide.getKey(), gson.toJson(divide));
        });
        redisUtil.multiSet(divideKv);

        // 更新最新场景版本号
        String key = String.format(deploySceneStruct.getCoreVersion(), deploySceneStruct.getLineNo(), deploySceneStruct.getSceneNo());
        String version = version();
        redisUtil.set(key, version);
        return ResponseContent.success(version);
    }

    private void buildDivide(List<SceneStruct.Divide> divideList) {
        SceneStruct.Divide prevDivide = null;
        List<SceneStruct.DivideDiversion> prevDiversionList = new ArrayList<>();
        List<SceneStruct.DivideNode> preNodeList = new ArrayList<>();
        // node
        for (SceneStruct.Divide divide : divideList) {
            // diversionItem
            if (Objects.nonNull(prevDivide)) {
                prevDiversionList.add(new SceneStruct.DivideDiversion(String.format("divide[%s]->accessStrategyNo[%s]", prevDivide.getNo(), prevDivide.getAccessStrategyNo()),
                        "reject", String.format("divide[%s]->accessStrategyNo[%s]", divide.getNo(), divide.getAccessStrategyNo())));
                prevDiversionList.add(new SceneStruct.DivideDiversion(String.format("divide[%s]->accessStrategyNo[%s]", prevDivide.getNo(), prevDivide.getAccessStrategyNo()),
                        "review", String.format("divide[%s]->accessStrategyNo[%s]", divide.getNo(), divide.getAccessStrategyNo())));
                prevDivide.setDiversionItem(prevDiversionList);
                SceneStruct.DivideNode nextNode = new SceneStruct.DivideNode();
                nextNode.setNo(divide.getNo());
                nextNode.setName(String.format("divide[%s]->accessStrategyNo[%s]", divide.getNo(), divide.getAccessStrategyNo()));
                nextNode.setType("diversion");

                preNodeList.add(nextNode);
                prevDivide.setNodeList(preNodeList);
                prevDiversionList = new ArrayList<>();
                preNodeList = new ArrayList<>();
            }

            // accessStrategyNo
            SceneStruct.DivideNode accessNode = new SceneStruct.DivideNode();
            String accessName = String.format("divide[%s]->accessStrategyNo[%s]", divide.getNo(), divide.getAccessStrategyNo());
            accessNode.setNo(divide.getAccessStrategyNo());
            accessNode.setName(accessName);
            accessNode.setType("diversion");
            accessNode.setCalcType("1");

            // riskStrategyNo
            SceneStruct.DivideNode riskNode = new SceneStruct.DivideNode();
            String riskName = String.format("divide[%s]->riskStrategyNo[%s]", divide.getNo(), divide.getRiskStrategyNo());
            riskNode.setNo(divide.getRiskStrategyNo());
            riskNode.setName(riskName);
            riskNode.setType("diversion");

            preNodeList.add(accessNode);
            preNodeList.add(riskNode);
            prevDiversionList.add(new SceneStruct.DivideDiversion(accessName, "accept", riskName));

            // value
            SceneStruct.DivideNode finalDecisionAcceptNode = new SceneStruct.DivideNode();
            String finalDecisionAcceptName = String.format("divide[%s]->ACCEPT", divide.getNo());
            finalDecisionAcceptNode.setNo("accept");
            finalDecisionAcceptNode.setName(finalDecisionAcceptName);
            finalDecisionAcceptNode.setType("value");
            SceneStruct.DivideNode finalDecisionReviewNode = new SceneStruct.DivideNode();
            String finalDecisionReviewName = String.format("divide[%s]->REVIEW", divide.getNo());
            finalDecisionReviewNode.setNo("review");
            finalDecisionReviewNode.setName(finalDecisionReviewName);
            finalDecisionReviewNode.setType("value");

            preNodeList.add(finalDecisionReviewNode);
            preNodeList.add(finalDecisionAcceptNode);

            // product
            SceneStruct.DivideNode productAcceptNode = new SceneStruct.DivideNode();
            String productAcceptName = String.format("divide[%s]->product[ACCEPT]", divide.getNo());
            productAcceptNode.setNo(String.join(",", divide.getProductNoList()));
            productAcceptNode.setName(productAcceptName);
            productAcceptNode.setType("product");
            SceneStruct.DivideNode productReviewNode = new SceneStruct.DivideNode();
            String productReviewName = String.format("divide[%s]->product[REVIEW]", divide.getNo());
            productReviewNode.setNo(String.join(",", divide.getProductNoList()));
            productReviewNode.setName(productReviewName);
            productReviewNode.setType("product");

            preNodeList.add(productAcceptNode);
            preNodeList.add(productReviewNode);
            prevDiversionList.add(new SceneStruct.DivideDiversion(riskName, "accept", productAcceptName));
            prevDiversionList.add(new SceneStruct.DivideDiversion(riskName, "review", productReviewName));
            prevDiversionList.add(new SceneStruct.DivideDiversion(productAcceptName, "accept", finalDecisionAcceptName));
            prevDiversionList.add(new SceneStruct.DivideDiversion(productReviewName, "review", finalDecisionReviewName));

            // all diversionItem
            prevDivide = divide;
            divide.setNodeList(preNodeList);
            divide.setDiversionItem(prevDiversionList);
        }
    }

    /**
     * 策略版本号
     * @return
     */
    private String version() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String date = sdf.format(System.currentTimeMillis());
        return String.format("%s_%s", UUID.randomUUID().toString().replace("-", ""), date);
    }

    @Override
    public ResponseContent tableList() {
        return ResponseContent.success(localTableMapper.listTable());
    }

    @Override
    public ResponseContent tableColumns(DataCategoryLocalTable localTable) {
        return ResponseContent.success(localTableMapper.listTableColumn(localTable.getTableName()));
    }

}
