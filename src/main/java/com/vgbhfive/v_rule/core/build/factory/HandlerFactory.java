package com.vgbhfive.v_rule.core.build.factory;

import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import com.vgbhfive.v_rule.core.build.handler.Handler;
import com.vgbhfive.v_rule.core.build.handler.node.Node;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 11:02
 */
public class HandlerFactory {

    private static Map<String, Handler> handlerMap = new HashMap<>();

    public static Handler getHandler(DataTypeEnum dataTypeEnum, ServiceTypeEnum serviceTypeEnum) {
        return handlerMap.get(getKey(dataTypeEnum, serviceTypeEnum));
    }

    public static <T> T getExactHandler(DataTypeEnum dataTypeEnum, ServiceTypeEnum serviceTypeEnum, Class<T> cls) {
        return (T) handlerMap.get(getKey(dataTypeEnum, serviceTypeEnum));
    }

    public static Node getNode(BaseNodeData baseNodeData) {
        return getExactHandler(baseNodeData.getDataType(), baseNodeData.getServiceType(), Node.class);
    }

    public static void register(CoreService coreService, Handler handler) {
        handlerMap.put(getKey(coreService.dataType(), coreService.serviceType()), handler);
    }

    public static Map<String, Handler> getHandlerMap() {
        return HandlerFactory.handlerMap;
    }

    private static String getKey(DataTypeEnum dataTypeEnum, ServiceTypeEnum serviceTypeEnum) {
        return dataTypeEnum.getDesc() + "_" + serviceTypeEnum.getDesc();
    }

}
