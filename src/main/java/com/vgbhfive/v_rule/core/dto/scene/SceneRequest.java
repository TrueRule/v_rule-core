package com.vgbhfive.v_rule.core.dto.scene;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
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

        @JsonProperty("randomRealKey")
        public int getRandomRealKey() {
            String str = null;
            if (StringUtils.isNotBlank(this.idNumber)) {
                str = this.idNumber;
            } else if (StringUtils.isNotBlank(this.mobile)) {
                str = this.mobile;
            } else if (StringUtils.isNotBlank(this.username)) {
                str = this.username;
            }
            if (str != null) {
                return Math.abs(str.hashCode() % 1000) + 1;
            }
            return (int) (Math.random() * 1000) + 1;
        }

        @JsonProperty("randomKey")
        public int getRandomKey() {
            return (int) (Math.random() * 1000) + 1;
        }

        @JsonProperty("sysTime")
        @JsonIgnore
        public String getSysTime() {
            Date now = new Date();
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(now);
        }
    }

    @JsonProperty("basic_info")
    private BasicInfo basic_info;

    @JsonProperty("order_info")
    public Map<String, Object> order_info = new HashMap<>();

    @JsonProperty("user_info")
    public Map<String, Object> user_info = new HashMap<>();

    @JsonProperty("device_info")
    public Map<String, Object> device_info = new HashMap<>();

    @JsonProperty("extract_info")
    public Map<String, Object> extract_info = new HashMap<>();

}
