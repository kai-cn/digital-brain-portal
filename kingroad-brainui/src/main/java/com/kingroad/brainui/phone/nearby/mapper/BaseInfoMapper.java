package com.kingroad.brainui.phone.nearby.mapper;

import com.kingroad.brainui.phone.nearby.dto.BaseDataDto;
import com.kingroad.brainui.phone.nearby.dto.BasePointDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper
@Component
public interface BaseInfoMapper{

    @Select({"<script>"+
                "SELECT id_card,code,name,longitude,latitude,type,ROUND(6378.138*2*ASIN(SQRT(POW(SIN((#{lat}*PI()/180-latitude*PI()/180)/2),2)+COS(#{lat}*PI()/180)*COS(latitude*PI()/180)*POW(SIN((#{lon}*PI()/180-longitude*PI()/180)/2),2)))) AS distance\n" +
                "FROM base_lonlat_point\n" +
                "<if test='type!= null and type !=\"\" '>WHERE type = #{type} </if>" +
                "<if test='distance!= null and distance !=\"\" '>HAVING distance <![CDATA[ <= ]]> #{distance} </if>" +
                "ORDER BY distance\n" +
                "ASC"+
            "</script>"})
    List<BasePointDto> selectByLonLatAndDistance(@Param("lon") String lon, @Param("lat") String lat, @Param("distance") String distance, @Param("type") String type);

    @Select({"<script>"+
            "SELECT id, code, name, longitude, latitude, type " +
//            ", ROUND(6378.138*2*ASIN(SQRT(POW(SIN((#{lat}*PI()/180-latitude*PI()/180)/2),2)+COS(#{lat}*PI()/180)*COS(latitude*PI()/180)*POW(SIN((#{lon}*PI()/180-longitude*PI()/180)/2),2)))) AS distance\n" +
            "FROM lwxxh.v_basic_data\n where name like concat('%', #{name}, '%') " +
            "<if test='type!= null and type !=\"\" '>WHERE type = #{type} </if> " +
//            "<if test='distance!= null and distance !=\"\" '>HAVING distance <![CDATA[ <= ]]> #{distance} </if>" +
            "ORDER BY type ASC " +
            "</script>"})
    List<BaseDataDto> selectDataByName(@Param("name") String name, @Param("type") String type);

    @Select({"<script>"+
            "SELECT distinct id, code, name, longitude, latitude, type " +
            ", ROUND(6378.138*2*ASIN(SQRT(POW(SIN((#{lat}*PI()/180-latitude*PI()/180)/2),2)+COS(#{lat}*PI()/180)*COS(latitude*PI()/180)*POW(SIN((#{lon}*PI()/180-longitude*PI()/180)/2),2))), 3) AS distance\n" +
            "FROM lwxxh.v_basic_data\n WHERE (type != 'vt10' and type != 'vt20') " +
            "<if test='type!= null and type !=\"\" '> and type = #{type} </if>" +
            "<if test='distance!= null and distance !=\"\" '>HAVING distance <![CDATA[ <= ]]> #{distance} </if>" +
            "ORDER BY distance\n" +
            "ASC"+
            "</script>"})
    List<BaseDataDto> selectDataByLonLatAndDistance(@Param("lon") String lon, @Param("lat") String lat, @Param("distance") String distance, @Param("type") String type);
}