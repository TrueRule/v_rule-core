package com.vgbhfive.v_rule.core.service.builder;

import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.dto.scene.Scene;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:31
 */
public interface BuildService {

    Scene buildScene(String lineNo, String field) throws CoreException;

    void destroy(String lineNo, String scene);

}
