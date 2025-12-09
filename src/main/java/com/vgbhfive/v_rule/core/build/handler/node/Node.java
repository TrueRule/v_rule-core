package com.vgbhfive.v_rule.core.build.handler.node;

import com.vgbhfive.v_rule.core.build.handler.DiversionItem;
import com.vgbhfive.v_rule.core.build.handler.Handler;
import com.vgbhfive.v_rule.core.build.value.Value;

/**
 * 图节点接口
 * @Author vgbhfive
 * @Date 2025/12/8 11:37
 */
public interface Node<T> extends Handler<T> {

    /**
     * 节点ID
     * @param id
     * @param data
     * @return
     */
    Node setKey(String id, T data);

    /**
     * 增加分流项
     * @param item
     * @param data
     * @return
     */
    Node addDiversionItem(DiversionItem item, T data);

    /**
     * 获取分流项
     * @param v
     * @param data
     * @return
     */
    DiversionItem getDiversionItemByValue(Value v, T data);

}
