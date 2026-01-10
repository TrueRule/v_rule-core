package com.vgbhfive.v_rule.core.common.aop;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * @Author vgbhfive
 * @Date 2026/1/7 10:52
 */
@Documented
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@Inherited
public @interface CallerService {

    String sourceFrom();

    String sourceType();

}
