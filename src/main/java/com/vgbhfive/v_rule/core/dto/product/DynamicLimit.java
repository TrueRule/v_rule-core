package com.vgbhfive.v_rule.core.dto.product;

import lombok.Data;

/**
 * @Author vgbhfive
 * @Date 2026/5/25 12:46
 */
@Data
public class DynamicLimit {

    private String remark;

    private String startLimit;

    private String endLimit;

    private String limitStep;

}
