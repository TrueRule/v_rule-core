package com.vgbhfive.v_rule.core.build;

import com.vgbhfive.v_rule.core.build.value.Value;
import com.vgbhfive.v_rule.core.common.enums.Decision;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedList;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:34
 */
@Getter
@Setter
public class Record {

    private String id;

    // 记录拒绝的规则ID
    private String hitRule;

    private String nodeName;

    // 当前节点的执行结果
    private String result;

    private String desc;

    private List<Record> subNodes;

    public Record(String id, String nodeName){
        this.id = id;
        this.nodeName = nodeName;
        this.hitRule = id;
    }

    public Record setResult(Value v){
        return this.setResult(v.doGetStringValue());
    }

    public Record setResult(Decision d){
        return this.setResult(d.getName());
    }
    public Record setResult(String result){
        this.result = result;
        return this;
    }

    public Record setDesc(String desc){
        this.desc = desc;
        return this;
    }

    public Record setHitRule(String hitRule) {
        this.hitRule = hitRule;
        return this;
    }

    public Record addSubNodeResult(Record subNodeResult){
        if(subNodeResult == null)return this;
        if(this.subNodes == null){
            this.subNodes = new LinkedList<>();
        }
        this.subNodes.add(subNodeResult);
        return this;
    }

}
