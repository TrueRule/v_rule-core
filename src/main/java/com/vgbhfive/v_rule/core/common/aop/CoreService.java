package com.vgbhfive.v_rule.core.common.aop;

import com.vgbhfive.v_rule.core.common.enums.DataTypeEnum;
import com.vgbhfive.v_rule.core.common.enums.ServiceTypeEnum;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * @projectName: v_rule-core
 * @author: vgbhfive
 * @date: 2026/1/10 12:57
 */
@Documented
@Retention(RUNTIME)
@Target(ElementType.TYPE)
@Inherited
public @interface CoreService {

    DataTypeEnum dataType();

    ServiceTypeEnum serviceType();

}
