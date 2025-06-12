package com.kingroad.brainui.pc.monitor.mapper;

import com.kingroad.brainui.pc.monitor.domain.VideoTerminalRecords;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 页面管理表
 *
 * @author xiongxinghai
 * @date 2021-11-12 17:03:56
 */

@Mapper
@Component(value = "videoTerminalRecordsMapper")
public interface VideoTerminalRecordsMapper extends BaseMapper<VideoTerminalRecords> {

    default Map<String, String> getPropColsMap() {
        return VideoTerminalRecords.Fields.propColsMap;
    }

    String tableName = VideoTerminalRecords.Fields.tableName;

    String whereStr = "<where> 1= 1 "
            + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
            + " <if test='page.meta.userId != null and page.meta.userId != \"\"'>and a.user_id like concat('%',#{page.meta.userId},'%')    </if>"
            + " <if test='page.meta.videoId != null and page.meta.videoId != \"\"'>and a.video_id = #{page.meta.videoId}      </if>"
            + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
            + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
            + " </where> ";

    /**
     * 所有的列名
     */
    String allColumnName = " id, user_id, video_id, create_user, create_time, sorted";

    /**
     * 实体关联的所有属性名
     */
    String allFieldsNameWithEntity = "#{e.id}, #{e.userId}, #{e.videoId}, #{e.createUser}, #{e.createTime}, #{e.sorted}";

    /**
     * 所有列名属性名关联对
     */
    String setColumnFeildsPair = "id = #{id}, user_id = #{userId}, video_id = #{videoId}, create_user = #{createUser}, create_time = #{createTime}";

    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<VideoTerminalRecords> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"})
    int update(VideoTerminalRecords e);

    @Delete({"delete from ", tableName, " where id = #{id}"})
    int deleteById(String id);

    @Select({"select * from ", tableName})
    List<VideoTerminalRecords> findAll();

    @Select({"select * from ", tableName, " where id=#{id}"})
    VideoTerminalRecords findById(String pageId);

    @Select({"select  *  from ", tableName, " where  ${colName} = #{val} order by ${orderName}"})
    List<VideoTerminalRecords> findListByP( @Param("colName") String colName, @Param("val") Object val, @Param("orderName") String orderName);

}

