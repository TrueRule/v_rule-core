package com.vgbhfive.v_rule.core.build.factory;

import com.vgbhfive.v_rule.core.build.handler.Handler;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 11:02
 */
@Getter
public class HandlerFactory {

    private static Map<String, Handler> handlerMap = new HashMap<>();

}
