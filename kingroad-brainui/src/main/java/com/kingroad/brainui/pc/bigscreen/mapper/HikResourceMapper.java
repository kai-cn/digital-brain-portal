package com.kingroad.brainui.pc.bigscreen.mapper;

import com.kingroad.brainui.pc.bigscreen.domain.HikResource;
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
public interface HikResourceMapper {

    @Select({"<script>", "select t.id, t.CAMERA_INDEX_CODE,  t.CAMERA_TYPE, t.`NAME`, a.index_code, '1' type ",
            "from lwxxh.t_hikvision_monitor_resource t inner join lwxxh.t_hikvision_monitor_area a on t.UNIT_INDEX_CODE = a.index_code ",
            "order by a.id ",
            "</script>"})
    List<HikResource> getAllHikResources();

}
