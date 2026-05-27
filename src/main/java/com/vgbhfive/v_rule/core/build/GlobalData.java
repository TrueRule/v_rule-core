package com.vgbhfive.v_rule.core.build;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.build.value.ValueBuilder;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.product.*;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.cache.support.NullValue;

import java.util.*;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:40
 */
@Getter
@Setter
@ToString
public class GlobalData {

    private Value lastRunValue;

    private String lastRunDivideNo;

    private String lineNo;

    private String field;

    private RunModeEnum runMode;

    private String reqId;

    private SceneRequest request;

    private Scene scene;

    // 利率
    private List<Interest> interestList;

    // 账期
    private List<Period> periodList;

    // 动态账期
    private List<DynamicPeriod> dynamicPeriodList;

    // 额度
    private List<Limit> limitList;

    // 动态额度
    private List<DynamicLimit> dynamicLimitList;

    // 自定义
    private List<Custom> customList;

    private Map<String, UsedData> usedDataMap;

    private List<String> hitRuleList;

    private List<String> hitStrategyList;

    public GlobalData() {
        this.lastRunValue = ValueBuilder.buildValue("");
        this.usedDataMap = new HashMap<>();
        this.interestList = new ArrayList<>();
        this.periodList = new ArrayList<>();
        this.dynamicPeriodList = new ArrayList<>();
        this.limitList = new ArrayList<>();
        this.dynamicLimitList = new ArrayList<>();
        this.customList = new ArrayList<>();
    }

    public void setRuleList(String id) {
        if (Objects.isNull(this.hitRuleList)) {
            this.hitRuleList = new ArrayList<>();
        }
        if (!this.hitRuleList.contains(id)) {
            this.hitRuleList.add(id);
        }
    }

    public void setStrategyList(String id) {
        if (Objects.isNull(this.hitStrategyList)) {
            this.hitStrategyList = new ArrayList<>();
        }
        if (!this.hitStrategyList.contains(id)) {
            this.hitStrategyList.add(id);
        }
    }

    public void setUsedData(String id, String name, Value value){
        UsedData usedData = new UsedData(name, value);
        this.usedDataMap.put(id, usedData);
    }

    public static class UsedData {
        private String name;
        private Value value;

        public UsedData(String name, Value value) {
            this.name = name;
            this.value = value;
        }

        @JsonProperty("name")
        public String getName() {
            return name;
        }

        @JsonProperty("value")
        public Object jsonValue() {
            return this.value.doGetObjectValue();
        }

        public Value getValue() {
            return value;
        }

    }

    public List<Interest> createOrGetInterestList() {
        if (Objects.isNull(interestList)) {
            interestList = new ArrayList<>();
        }
        return interestList;
    }

    public List<Period> createOrGetPeriodList() {
        if (Objects.isNull(periodList)) {
            periodList = new ArrayList<>();
        }
        return periodList;
    }

    public List<DynamicPeriod> createOrGetDynamicPeriodList() {
        if (Objects.isNull(dynamicPeriodList)) {
            dynamicPeriodList = new ArrayList<>();
        }
        return dynamicPeriodList;
    }

    public List<Limit> createOrGetLimitList() {
        if (Objects.isNull(limitList)) {
            limitList = new ArrayList<>();
        }
        return limitList;
    }

    public List<DynamicLimit> createOrGetDynamicLimitList() {
        if (Objects.isNull(dynamicLimitList)) {
            dynamicLimitList = new ArrayList<>();
        }
        return dynamicLimitList;
    }

    public List<Custom> createOrGetCustomList() {
        if (Objects.isNull(customList)) {
            customList = new ArrayList<>();
        }
        return customList;
    }

}
