package com.vgbhfive.v_rule.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 12:01
 */
@Getter
@Setter
@NoArgsConstructor
@ToString
@TableName("request")
public class RequestEntity {

    @TableId(type = IdType.AUTO)
    private Integer id;

}
