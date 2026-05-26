package com.vgbhfive.v_rule.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.util.Date;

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

    private String reqId;

    private String lineNo;

    private String scene;

    private String mobile;

    private String idNumber;

    private String userName;

    private Integer status;

    private String message;

    private String finalDecision;

    private String inputParams;

    private String dataUsed;

    private String record;

    private String hitRule;

    private String hitStrategy;

    private String interestDetail;

    private String periodDetail;

    private String dynamicPeriodDetail;

    private String limitDetail;

    private String dynamicLimitDetail;

    private String customDetail;

    private String graphEndId;

    private String valueEndId;

    private Long cost;

    private Date createAt;

    private Date updateAt;

}
