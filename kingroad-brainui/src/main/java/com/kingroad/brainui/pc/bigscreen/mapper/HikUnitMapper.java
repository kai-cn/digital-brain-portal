package com.kingroad.brainui.pc.bigscreen.mapper;

import com.kingroad.brainui.pc.bigscreen.domain.HikUnit;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * HikUnitMapper Description
 *
 * @author Alec
 * @date 2023-09-19 11:15
 */
@Mapper
public interface HikUnitMapper {

    @Select({"<script>", "select id, index_code, name, parent_Index_Code, '0' type ",
            "from lwxxh.t_hikvision_monitor_area where tree_Code = '0' ",
            "order by parent_Index_Code ",
            "</script>"})
    List<HikUnit> getAllHikUnit();

}
