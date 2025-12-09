package com.vgbhfive.v_rule.core.build.handler;

import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 流程图上的连接线
 * @author: vgbhfive
 * @date: 2025/12/8 23:54
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public final class DiversionItem {

    private String name;

    private BaseNodeData nextNodeData;

    public String toString(){
        return this.name;
    }

}
