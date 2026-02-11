package com.vgbhfive.v_rule.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.core.entity.RequestEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 12:02
 */
@Mapper
public interface RequestMapper extends BaseMapper<RequestEntity> {

    RequestEntity selectByReqId(@Param("reqId") String reqId);

}
