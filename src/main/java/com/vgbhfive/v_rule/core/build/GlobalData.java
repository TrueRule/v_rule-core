package com.vgbhfive.v_rule.core.build;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Map;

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

    private RunModeEnum mode;

    private String reqId;

    private SceneRequest request;

    private Scene scene;

    private Map<String, UsedData> usedDataMap;

    public void setUsedData(String id, String name, Value value){
        UsedData usedData = new UsedData(name, value);
        this.usedDataMap.put(id, usedData);
    }

    private static class UsedData {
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

}
