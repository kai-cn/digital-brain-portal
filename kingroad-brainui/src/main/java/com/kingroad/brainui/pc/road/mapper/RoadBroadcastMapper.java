package com.kingroad.brainui.pc.road.mapper;

import com.kingroad.brainui.pc.road.domain.RoadBroadcast;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

/**
  * RoadBroadcastMapper Description
  * 
  * @author Alec
  * @date 2026-01-29 14:12  
  */
    
@Mapper
public interface RoadBroadcastMapper extends BaseMapper<RoadBroadcast> {

    /**
     * 获取属性列映射
     * @return map
     */
    @Override
    default Map<String, String> getPropColsMap() {
        return RoadBroadcast.Fields.propColsMap;
    }

}