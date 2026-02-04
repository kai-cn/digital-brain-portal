package com.kingroad.brainui.pc.road.mapper;

import com.kingroad.brainui.pc.road.domain.RoadBroadcastCopy;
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
public interface RoadBroadcastCopyMapper extends BaseMapper<RoadBroadcastCopy> {

    /**
     * 获取属性列映射
     * @return map
     */
    @Override
    default Map<String, String> getPropColsMap() {
        return RoadBroadcastCopy.Fields.propColsMap;
    }

}