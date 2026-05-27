package com.vgbhfive.v_rule.core.mapper;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.vgbhfive.v_rule.core.entity.LocalTableSchemaEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Author vgbhfive
 * @Date 2026/5/7 11:39
 */
@Mapper
public interface LocalTableMapper {

    @DS("localTable")
    List<LocalTableSchemaEntity> listTable();

    @DS("localTable")
    List<LocalTableSchemaEntity> listTableColumn(@Param("tableName") String tableName);

    @DS("localTable")
    List<Map<String, Object>> generalQueryList(@Param("") List<String> fields, @Param("table") String table,
                                               @Param("whereField") String whereField, @Param("fieldValue") Object fieldValue);

}
