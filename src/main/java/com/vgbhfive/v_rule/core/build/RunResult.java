package com.vgbhfive.v_rule.core.build;

import com.vgbhfive.v_rule.core.build.value.Value;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:38
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RunResult {

    private Value value;

    private Record record;

    public RunResult addSub(RunResult subRunResult){
        if(this.record == null)return this;
        if(subRunResult == null)return this;
        this.record.addSubNodeResult(subRunResult.getRecord());
        return this;
    }

}
