package com.vgbhfive.v_rule.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.vgbhfive.v_rule.core.entity.DataCache;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author: vgbhfive
 * @date: 2026/1/12 23:49
 */
@Mapper
public interface DataCacheMapper extends BaseMapper<DataCache> {

    List<DataCache> cacheListByReqId(@Param("reqId") String reqId);

}
