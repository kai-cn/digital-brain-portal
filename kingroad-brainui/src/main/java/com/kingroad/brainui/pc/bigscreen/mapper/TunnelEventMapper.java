package com.kingroad.brainui.pc.bigscreen.mapper;

import com.kingroad.brainui.pc.bigscreen.domain.TunnelEvent;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.page.Page;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * HikUnitMapper Description
 *
 * @author Alec
 * @date 2023-09-19 11:15
 */
@Mapper
@Component(value = "tunnelEventMapper")
public interface TunnelEventMapper extends BaseMapper<TunnelEvent> {

    String pageStr = " order by t.change_time desc "
            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";

    String whereStr = "<where> 1 = 1 "
            + " <if test='page.meta.orgName != null and page.meta.orgName != \"\"'>and m.belong_org_name like concat('%', #{page.meta.orgName},'%') </if>"
            + " <if test='page.meta.eventType != null and page.meta.eventType != \"\"'>and t.event_type = #{page.meta.eventType} </if>"
            + " <if test='page.meta.startDate != null '>and t.change_time <![CDATA[>=]]> #{page.meta.startDate} </if>"
            + " <if test='page.meta.endDate != null '>and t.change_time <![CDATA[<=]]> #{page.meta.endDate} </if>"
            + " <if test='page.meta.idList != null'> and t.device_id in <foreach collection='page.meta.idList' item='id' open='(' close=')' separator=','>#{id}</foreach></if>"
            + " </where> ";

    @Select({"<script>", "select t.event_id as id, m.tunnel_code, m.tunnel_name, m.belong_org_name as orgName, ",
            "CONCAT(m.road_code, t.road_name) as roadName, ",
            "t.direction_name, t.location, t.event_type, t.event_type_name, t.change_time, t.sync_time, t.stream_url,  ",
            "t.event_img, t.event_video ",
            "from lwxxh.t_brain_tunnel_monitor t  ",
            "inner join lwxxh.tunnel m on t.device_id = m.tunnel_code ",
            whereStr,
            pageStr,
            "</script>"})
    List<TunnelEvent> findByPage(@Param("page") Page<TunnelEvent> page);

    @Select({"<script>",
            "select count(t.id) from lwxxh.t_brain_tunnel_monitor t inner join lwxxh.tunnel m on t.device_id = m.tunnel_code ",
            whereStr,
            "</script>"})
    int countByPage(@Param("page") Page<TunnelEvent> page);
}
