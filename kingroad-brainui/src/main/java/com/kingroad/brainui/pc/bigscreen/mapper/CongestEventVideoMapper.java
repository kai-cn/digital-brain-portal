package com.kingroad.brainui.pc.bigscreen.mapper;

import com.kingroad.brainui.pc.bigscreen.dto.CongestEventVideoDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * CongestEventVideoMapper Description
 *
 * @author Alec
 * @date 2025-04-24 15:56
 */
@Mapper
@Component(value = "congestEventVideoMapper")
public interface CongestEventVideoMapper {

    @Select({"<script>", "select DISTINCT t.event_id, t.camera_index_code from fxframe.t_congestion_send t ",
            "where t.event_id in <foreach collection=\"eList\" item=\"id\" open=\"(\" separator=\",\" close=\")\"> ",
            "#{id} </foreach> order by t.event_id, t.camera_index_code ",
            "</script>"})
    List<CongestEventVideoDto> selectEventWithVideo(@Param("eList") List<String> list);
}
