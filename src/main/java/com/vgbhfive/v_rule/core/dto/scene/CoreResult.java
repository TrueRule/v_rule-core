package com.vgbhfive.v_rule.core.dto.scene;

import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.dto.product.Custom;
import com.vgbhfive.v_rule.core.dto.product.Interest;
import com.vgbhfive.v_rule.core.dto.product.Limit;
import com.vgbhfive.v_rule.core.dto.product.Period;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:15
 */
@Getter
@Setter
public class CoreResult implements Serializable {

    private Integer code = 200;

    private String message = "";

    private String finalDecision;

    private Record record;

    private Map<String, String> dataUsedMap;

    private Map<String, Object> interest;

    private Map<String, Object> period;

    private Map<String, Object> limit;

    private Map<String, Object> custom;

    private List<String> hitRuleList;

    private List<String> hitStrategyList;

    public void setDataUsedMap(Map<String, GlobalData.UsedData> usedDataMap) {
        this.dataUsedMap = new HashMap<>();
        for (String key : usedDataMap.keySet()) {
            this.dataUsedMap.put(key, usedDataMap.get(key).getValue().doGetStringValue());
        }
    }

    public void setInterest(List<Interest> interestList) {
        this.interest = new HashMap<>();
        for (Interest obj : interestList) {
            this.interest.put("interest", obj.getInterest());
            this.interest.put("unit", obj.getUnit());
            this.interest.put("remark", obj.getRemark());
        }
    }

    public void setPeriod(List<Period> periodList) {
        this.period = new HashMap<>();
        for (Period obj : periodList) {
            this.period.put("period", obj.getPeriod());
            this.period.put("unit", obj.getUnit());
            this.period.put("remark", obj.getRemark());
        }
    }

    public void setLimit(List<Limit> limitList) {
        this.limit = new HashMap<>();
        for (Limit obj : limitList) {
            this.limit.put("limit", obj.getLimit());
            this.limit.put("remark", obj.getRemark());
        }
    }

    public void setCustom(List<Custom> customList) {
        this.custom = new HashMap<>();
        for (Custom obj : customList) {
            this.custom.putAll(obj.getKeys());
        }
    }

}
