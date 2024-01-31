package com.kingroad.brainui.pc.bigscreen.mapper;

import com.kingroad.brainui.pc.bigscreen.domain.DailyInfo;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * DailyInfoMapper Description
 *
 * @author Alec
 * @date 2024-01-24 11:17
 */
@Mapper
@Component(value = "dailyInfoMapper")
public interface DailyInfoMapper {
    String tableName = "fxframe.t_daily_info";
    String allColumnName = "id,date_str,toll_congestions,toll_congestion_desc,toll_congestion_json,toll_events,"+
            "toll_desc,toll_json,road_congestions,road_congestion_desc,road_congestion_json,traffic_events,traffic_desc,"+
            "traffic_json,create_time,update_time, car_flow, car_flow_in, car_flow_out, car_flow_rate ";
    String allFieldsNameWithEntity = "#{e.id}, #{e.dateStr}, #{e.tollCongestions}, #{e.tollCongestionDesc}, #{e.tollCongestionJson}, "+
            "#{e.tollEvents}, #{e.tollDesc}, #{e.tollJson}, #{e.roadCongestions}, #{e.roadCongestionDesc}, #{e.roadCongestionJson}, #{e.trafficEvents}, "+
            "#{e.trafficDesc}, #{e.trafficJson}, #{e.createTime}, #{e.updateTime}, #{e.carFlow}, #{e.carFlowIn}, #{e.carFlowOut}, #{e.carFlowRate} ";

    String setColumnFeildsPair = "date_str=#{dateStr}, toll_congestions=#{tollCongestions}, toll_congestion_desc=#{tollCongestionDesc}, "+
            "toll_congestion_json=#{tollCongestionJson}, toll_events=#{tollEvents}, toll_desc=#{tollDesc}, toll_json=#{tollJson}, "+
            "road_congestions=#{roadCongestions}, road_congestion_desc=#{roadCongestionDesc}, road_congestion_json=#{roadCongestionJson}, "+
            "traffic_events=#{trafficEvents}, traffic_desc=#{trafficDesc}, traffic_json=#{trafficJson}, update_time=#{updateTime}, " +
            "car_flow=#{carFlow}, car_flow_in=#{carFlowIn}, car_flow_out=#{carFlowOut}, car_flow_rate=#{carFlowRate}";

    /**
     * 批量插入
     * @param eList list
     * @return int
     */
    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<DailyInfo> eList);

    /**
     * 单个更新
     * @param e domain
     * @return int
     */
    @Update({"update ", tableName, " set " + setColumnFeildsPair, " where id = #{id} "})
    int update(DailyInfo e);

    /**
     * 按日期查询
     * @param dateStr 日期字段
     * @return list
     */
    @Select({"<script>","select * from ", tableName, " where date_str = #{dateStr}","</script>"})
    List<DailyInfo> queryByDate(@Param("dateStr")String dateStr);

}
