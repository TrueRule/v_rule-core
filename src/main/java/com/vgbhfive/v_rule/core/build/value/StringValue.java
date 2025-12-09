package com.vgbhfive.v_rule.core.build.value;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 11:20
 */
@Getter
@Setter
@AllArgsConstructor
public class StringValue extends Value {

    private String value;

    @Override
    public String doGetStringValue() {
        return this.value;
    }

}
