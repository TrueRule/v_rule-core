package com.vgbhfive.v_rule.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * @author: vgbhfive
 * @date: 2026/1/12 23:47
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("data_cache")
public class DataCacheEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

    private String reqId;

    private String lineNo;

    private String scene;

    private String sourceFrom;

    private String sourceType;

    private String result;

    private Integer cost;

    private Date createAt;

    private Date updateAt;

}
