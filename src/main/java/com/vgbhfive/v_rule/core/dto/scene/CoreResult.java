package com.vgbhfive.v_rule.core.dto.scene;

import com.vgbhfive.v_rule.core.build.Record;
import com.vgbhfive.v_rule.core.build.value.Value;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 16:15
 */
@Getter
@Setter
public class CoreResult implements Serializable {

    private Integer code;

    private String message;

    private Value value;

    private Record record;

}
