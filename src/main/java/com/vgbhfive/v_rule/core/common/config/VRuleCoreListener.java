package com.vgbhfive.v_rule.core.common.config;

import com.vgbhfive.v_rule.core.build.caller.DataCaller;
import com.vgbhfive.v_rule.core.build.factory.CallerFactory;
import com.vgbhfive.v_rule.core.build.factory.HandlerFactory;
import com.vgbhfive.v_rule.core.build.handler.Handler;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import com.vgbhfive.v_rule.core.common.aop.CoreService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

/**
 * @author: vgbhfive
 * @date: 2026/1/10 16:15
 */
@Component
public class VRuleCoreListener implements ApplicationListener<ContextRefreshedEvent> {

    private static final Logger logger = LoggerFactory.getLogger(VRuleCoreListener.class);

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        System.out.println("环境初始化...");

        Map<String, Object> eventHandlerBeans = event.getApplicationContext().getBeansWithAnnotation(CoreService.class);
        for (Object bean : eventHandlerBeans.values()) {
            CoreService coreService = bean.getClass().getAnnotation(CoreService.class);
            if (Objects.nonNull(coreService)) {
                HandlerFactory.register(coreService, (Handler) bean);
            }
        }
        logger.info("HandlerFactory 初始化，HandlerFactoryList: {}", HandlerFactory.getHandlerMap());
        Map<String, Object> eventCallerBeans = event.getApplicationContext().getBeansWithAnnotation(CallerService.class);
        for (Object bean : eventCallerBeans.values()) {
            CallerService callerService = bean.getClass().getAnnotation(CallerService.class);
            if (Objects.nonNull(callerService)) {
                CallerFactory.register(callerService, (DataCaller) bean);
            }
        }
        logger.info("CallerFactory 初始化，CallerFactoryList: {}", CallerFactory.getCallerMap());

        System.out.println("环境初始化完成！");
    }

}
