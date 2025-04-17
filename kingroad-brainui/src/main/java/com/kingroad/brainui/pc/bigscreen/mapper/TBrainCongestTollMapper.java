package com.kingroad.brainui.pc.bigscreen.mapper;

import com.kingroad.brainui.pc.bigscreen.domain.TBrainCongestRoad;
import com.kingroad.brainui.pc.bigscreen.domain.TBrainCongestToll;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Component;

/**
  * TBrainCongestTollMapper Description
  * 
  * @author Alec
  * @date 2025-04-15 15:24  
  */
    
@Mapper
@Component(value = "tollMapper")
public interface TBrainCongestTollMapper {
    String TABLE_NAME = "lwxxh.t_brain_congest_toll";

    String UPDATE_STR = "update_time = #{updateTime,jdbcType=TIMESTAMP}, " +
            "is_accurate = #{isAccurate,jdbcType=CHAR}, " +
            "reason_type = #{reasonType,jdbcType=VARCHAR}, " +
            "reason = #{reason,jdbcType=LONGVARCHAR}, " +
            "fill_time = #{fillTime,jdbcType=TIMESTAMP}, " +
            "fill_org = #{fillOrg,jdbcType=VARCHAR}, " +
            "fill_status = #{fillStatus,jdbcType=CHAR}, " +
            "remark = #{remark,jdbcType=LONGVARCHAR} ";

    /**
     * 查询
     * @param eventId id
     * @return 实体
     */
    @Select({"<script>","select * from ", TABLE_NAME, " where event_id = #{eventId}","</script>"})
    TBrainCongestToll selectByEventId(@Param("eventId")String eventId);

    /**
     * 更新表
     * @param record 实体
     * @return 结果
     */
    @Update({"<script>", "update ", TABLE_NAME, " set ", UPDATE_STR, " where event_id = #{eventId}", "</script>"})
    int updateByEventId(TBrainCongestToll record);
}