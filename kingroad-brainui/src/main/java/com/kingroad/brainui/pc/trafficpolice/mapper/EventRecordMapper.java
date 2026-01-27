package com.kingroad.brainui.pc.trafficpolice.mapper;

import com.kingroad.brainui.pc.trafficpolice.domain.EventRecord;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

/**
 * EventRecordMapper Description
 *
 * @author Alec
 * @date 2026-01-26 14:56
 */

@Mapper
public interface EventRecordMapper extends BaseMapper<EventRecord> {

    String tableName = EventRecord.Fields.tableName;
//    String PkName = EventRecord.Fields.PkName;
//    String PkColName = EventRecord.Fields.PkColName;

    String innerTableNames = " select  a.*  from " + tableName + "  a ";
    String allColumnName = " id, event_id, user_name, is_play, is_sign, ip, create_by, create_time, update_by, update_time";
    String allFieldsNameWithEntity = "#{e.id}, #{e.eventId}, #{e.userName}, #{e.isPlay}, #{e.isSign}, #{e.ip}, " +
            "#{e.createBy}, #{e.createTime}, #{e.updateBy}, #{e.updateTime}";
    String setColumnFeildsPair = "id = #{id}, event_id = #{eventId}, user_name = #{userName}, is_play = #{isPlay}, " +
            "is_sign = #{isSign}, ip = #{ip}, create_by = #{createBy}, create_time = #{createTime}, " +
            "update_by = #{updateBy}, update_time = #{updateTime}";
//    String pageStr = " <if test='page.orderStr !=null'> order by #{page.orderStr} </if>"
//            + " <if test='page.needPage ==true '>  limit #{page.startRow}, #{page.pageSize}  </if> ";
//    String whereStr = "<where> 1= 1 "
//            + " <if test='page.meta.id != null and page.meta.id != \"\"'>and  a.id = #{page.meta.id}      </if>"
//            + " <if test='page.meta.boardName != null and page.meta.boardName != \"\"'>and    a.board_name like concat('%',#{page.meta.boardName},'%')    </if>"
//            + " <if test='page.meta.boardParentId != null and page.meta.boardParentId != \"\"'>and    a.board_parent_id like concat('%',#{page.meta.boardParentId},'%')    </if>"
//            + " <if test='page.meta.boardLevel != null and page.meta.boardLevel != \"\"'>and  a.board_level = #{page.meta.boardLevel}      </if>"
//            + " <if test='page.meta.boardType != null and page.meta.boardType != \"\"'>and  a.board_type = #{page.meta.boardType}      </if>"
//            + " <if test='page.meta.boardAction != null and page.meta.boardAction != \"\"'>and  a.board_action = #{page.meta.boardAction}      </if>"
//            + " <if test='page.meta.boardIndex != null and page.meta.boardIndex != \"\"'>and  a.board_index = #{page.meta.boardIndex}      </if>"
//            + " <if test='page.meta.boardStatus != null and page.meta.boardStatus != \"\"'>and  a.board_status = #{page.meta.boardStatus}      </if>"
//            + " <if test='page.meta.boardDesc != null and page.meta.boardDesc != \"\"'>and    a.board_desc like concat('%',#{page.meta.boardDesc},'%')    </if>"
//            + " <if test='page.meta.boardDefaultPageId != null and page.meta.boardDefaultPageId != \"\"'>and    a.board_default_page_id like concat('%',#{page.meta.boardDefaultPageId},'%')    </if>"
//            + " <if test='page.meta.boardScript != null and page.meta.boardScript != \"\"'>and    a.board_script like concat('%',#{page.meta.boardScript},'%')    </if>"
//            + " <if test='page.meta.createUser != null and page.meta.createUser != \"\"'>and    a.create_user like concat('%',#{page.meta.createUser},'%')    </if>"
//            + " <if test='page.meta.createTime != null and page.meta.createTime != \"\"'>and     a.create_time between #{page.meta.createTime} and DATE_ADD(#{page.meta.createTime},INTERVAL 1 DAY)   </if>"
//            + " </where> ";

    /**
     * 获取属性列名与字段名映射关系
     *
     * @return map
     */
    @Override
    default Map<String, String> getPropColsMap() {
        return EventRecord.Fields.propColsMap;
    }

    /**
     * 批量插入
     * @param eList list
     * @return 插入数量
     */
    @Override
    @Insert({"<script>",
            "insert into ", tableName, " (" + allColumnName + " ) values ",
            "<foreach collection='eList' item='e' index='index' open='(' separator = '),(' close=')' > ", allFieldsNameWithEntity, "</foreach>",
            "</script>"})
    int insertDataList(@Param("eList") List<EventRecord> eList);

    @Update({"update ", tableName, "set " + setColumnFeildsPair, " where id = #{id}"
    })
    int update(EventRecord e);

    /**
     * 事件查询
     * @param userName 用户
     * @param eventIds 事件id
     * @return list
     */
    @Select({"<script>", innerTableNames, "where a.user_name = #{userName}", "and a.event_id in ",
            "<foreach item='item' index='index' collection='eventIds' open='(' separator=',' close=')'>",
            " #{item} ",
            "</foreach>",
            "</script>"})
    List<EventRecord> findEvents(@Param("userName") String userName, @Param("eventIds") List<String> eventIds);
}