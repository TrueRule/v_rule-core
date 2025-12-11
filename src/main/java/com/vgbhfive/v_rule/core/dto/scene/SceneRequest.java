package com.vgbhfive.v_rule.core.dto.scene;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 10:37
 */
@Data
public class SceneRequest {

    @Data
    public static class BasicInfo {
        private String reqId;

        private String channelFrom;

        private String mobile;

        private String idNumber;

        private String username;

        // TODO 随机数、伪随机数、系统时间
    }

    @JsonProperty("basic_info")
    private BasicInfo basic_info;

    @JsonProperty("order_info")
    public Map<String, Object> order_info = new HashMap<>();

    @JsonProperty("user_info")
    public Map<String, Object> user_info = new HashMap<>();

    @JsonProperty("device_info")
    public Map<String, Object> device_info = new HashMap<>();

    @JsonProperty("extra_info")
    public Map<String, Object> extra_info = new HashMap<>();

}
