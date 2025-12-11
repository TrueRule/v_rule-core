package com.vgbhfive.v_rule.core.service.manager;

import com.vgbhfive.v_rule.core.build.exception.CoreException;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 11:29
 */
public interface Manager {

    void loadJsonStr(List<String> typeNoList, String lineNo, String field) throws CoreException;

    void loadJsonStr(String type, String no, String lineNo, String field) throws CoreException;

    void loadJsonStr(String typeNo, String lineNo, String field) throws CoreException;

    String getJsonStr(String typeNo, String lineNo, String field) throws CoreException;

    String getJsonStr(String type, String no, String lineNo, String field) throws CoreException;

    void setJsonStr(String typeNo, String json, String lineNo, String field);

    boolean checkoutVersion(String lineNo, String scene) throws CoreException;

    void destroy(String lineNo, String scene);

}
