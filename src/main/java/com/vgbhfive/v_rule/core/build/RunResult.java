package com.vgbhfive.v_rule.core.build;

import com.vgbhfive.v_rule.core.build.value.Value;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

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

    public RunResult(Value value) {
        this.value = value;
        this.record = null;
    }

    public RunResult addSub(RunResult subRunResult){
        if (Objects.isNull(this.record)) {
            return this;
        }
        if (Objects.isNull(subRunResult)) {
            return this;
        }
        this.record.addSubNodeResult(subRunResult.getRecord());
        return this;
    }

    @Override
    public String toString() {
        return "RunResult{value=" + value + ", record=" + record + '}';
    }

}
