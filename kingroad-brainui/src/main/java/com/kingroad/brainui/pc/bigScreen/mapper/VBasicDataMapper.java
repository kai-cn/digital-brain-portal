package com.kingroad.brainui.pc.bigScreen.mapper;

import com.kingroad.brainui.pc.bigScreen.domain.VBasicData;
import com.kingroad.brainui.pc.bigScreen.dto.CountDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * VBasicDataMapper Description
 *
 * @author Alec
 * @date 2023-09-18 15:47
 */
@Mapper
public interface VBasicDataMapper {

    /**
     * 查询附件应急资源
     * @return list
     */
    @Select({"<script>","select id, code, name, longitude, latitude, type, online_status, ",
            "ROUND(6378.138 * 2 * ASIN(SQRT(POW(SIN((#{lat} * PI() / 180 - latitude * PI() / 180) / 2), 2) + ",
            "COS(#{lat} * PI() / 180) * COS(latitude * PI() / 180) * ",
            "POW(SIN((#{lon} * PI() / 180 - longitude * PI() / 180) / 2), 2))), 3) AS distance ",
            "from emergency.v_basic_data having longitude is not null ", "<if test='type != null and type !=\"\" '>",
            "and type = #{type} </if>", "<if test='distance != null and distance !=\"\" '>",
            "and distance <![CDATA[ <= ]]> #{distance} </if> ", "order by distance asc", "</script>"})
    List<VBasicData> getNearByLocation(@Param("lon") Double longitude, @Param("lat") Double latitude,
                                       @Param("distance") Double distance, @Param("type") String type);

    /**
     * 统计应急资源数量
     * @return dto
     */
    @Select({"<script>", "select count(t.id) nums, t.TYPE from emergency.v_basic_data t GROUP BY t.type", "</script>"})
    List<CountDto> getCountNums();
}
