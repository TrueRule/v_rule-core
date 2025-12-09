package com.vgbhfive.v_rule.core.build.exception;

import com.vgbhfive.v_rule.core.build.Record;
import lombok.Getter;
import lombok.Setter;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:52
 */
@Getter
@Setter
public class CoreException extends Exception {

    private Record record;

    private Integer exceptionType; // TODO

    private Object target;

    private String message;

    public CoreException(Object target, Integer exceptionType, String message) {
        this.exceptionType = exceptionType;
        this.target = target;
        this.message = message;
    }

}
