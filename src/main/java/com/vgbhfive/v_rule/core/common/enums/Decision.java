package com.vgbhfive.v_rule.core.common.enums;

import com.vgbhfive.v_rule.core.build.value.StringValue;
import com.vgbhfive.v_rule.core.build.value.Value;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 11:18
 */
@Getter
@AllArgsConstructor
public enum Decision {

    ACCEPT("accept", "通过"),
    REVIEW("review", "人审"),
    REJECT("reject", "拒绝");

    private String name;

    private String desc;

    private Value v;

    Decision(String name, String desc) {
        this.name = name;
        this.desc = desc;
        this.v = new StringValue(name);
    }

    public static Decision valueOf(Value value){
        if (value == null) {
            return null;
        }
        String v = value.doGetStringValue();
        for (Decision d:Decision.values()) {
            if (d.name.equals(v)) {
                return d;
            }
        }
        return null;
    }

    public static Decision getByName(String name){
        for (Decision d:Decision.values()) {
            if (d.getName().equals(name.toLowerCase())) {
                return d;
            }
        }
        return null;
    }

}
