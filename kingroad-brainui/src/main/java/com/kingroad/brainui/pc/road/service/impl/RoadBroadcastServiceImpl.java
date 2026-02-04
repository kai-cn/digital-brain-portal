package com.kingroad.brainui.pc.road.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.exceptions.ForestRuntimeException;
import com.kingroad.brainui.pc.road.api.RoadBroadcastApi;
import com.kingroad.brainui.pc.road.domain.RoadBroadcast;
import com.kingroad.brainui.pc.road.domain.RoadBroadcastCopy;
import com.kingroad.brainui.pc.road.mapper.RoadBroadcastMapper;
import com.kingroad.brainui.pc.road.service.IRoadBroadcastCopyService;
import com.kingroad.brainui.pc.road.service.IRoadBroadcastService;
import com.kingroad.brainui.pc.road.vo.PlayDto;
import com.kingroad.brainui.pc.road.vo.PlayFileDto;
import com.kuiren.common.dao.JdbcTemplateDao;
import com.kuiren.common.mybatis.mapper.BaseMapper;
import com.kuiren.common.mybatis.service.MyBatisBaseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 道路广播基础表(RoadBroadcast)表服务实现类
 *
 * @author makejava
 * @since 2026-01-29 14:10:14
 */
@Slf4j
@Service
public class RoadBroadcastServiceImpl extends MyBatisBaseService<RoadBroadcast, String> implements IRoadBroadcastService {

    @Value("${forest.variables.roadBroadcastClientId}")
    String clientId;

    @Value("${forest.variables.roadBroadcastClientSecret}")
    String clientSecret;

    @Resource
    private RoadBroadcastMapper roadBroadcastMapper;

    @Resource
    private RoadBroadcastApi roadBroadcastApi;

    @Resource
    private IRoadBroadcastCopyService iRoadBroadcastCopyService;

    public RoadBroadcastServiceImpl() {
        super();
        objClz = RoadBroadcast.class;
    }

    @Autowired
    @Override
    public void setBaseMapper(@Qualifier("roadBroadcastMapper") BaseMapper<RoadBroadcast> mapper) {
        super.setBaseMapper(mapper);
        this.baseMapper = mapper;
    }

    @Autowired
    @Override
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        super.setJdbcTemplate(jdbcTemplate);
        jdbcDao = new JdbcTemplateDao<>(jdbcTemplate, RoadBroadcast.class);
    }

    @Override
    public List<RoadBroadcast> findListWithState(RoadBroadcast query) {
        List<RoadBroadcast> list = this.findList(query);


        if(!list.isEmpty())
        {
            List<RoadBroadcastCopy> all = iRoadBroadcastCopyService.findAll();
            if(!all.isEmpty())
            {
                Map<String, RoadBroadcastCopy> copyMap = all.stream().collect(Collectors.toMap(RoadBroadcastCopy::getId, i -> i));
                list.forEach(i -> {
                    RoadBroadcastCopy copy = copyMap.get(i.getId());
                    if(null != copy)
                    {
                        i.setOnlineState(copy.getOnlineState());
                        i.setPlayState(copy.getPlayState());
                        i.setLastOnlineTime(copy.getLastOnlineTime());
                    }
                });
            }
        }

        return list;
    }

    @Override
    public RoadBroadcast findByIdWithState(String id) {
        RoadBroadcast rtn = this.findById(id);
        RoadBroadcastCopy copy = iRoadBroadcastCopyService.findById(id);
        if(null != rtn && null != copy)
        {
            rtn.setOnlineState(copy.getOnlineState());
            rtn.setPlayState(copy.getPlayState());
            rtn.setLastOnlineTime(copy.getLastOnlineTime());
        }
        return rtn;
    }

    @Override
    public String sendBroadcast(MultipartFile voiceFile, String text) {
        File f = null;
        if (!voiceFile.isEmpty()) {
            String name = voiceFile.getName();
            String originalFilename = voiceFile.getOriginalFilename();
            String[] split = originalFilename.split("\\.");
            try {
                f = File.createTempFile(split[0], "." + split[1]);
                voiceFile.transferTo(f);
            } catch (Exception e) {
                log.error("创建临时文件失败", e);
            }
        }

        Map<String, Object> map = generateSignMap();
        try {
            JSONObject rtn = roadBroadcastApi.sendRoadBroadcastMap(map, f, text);
        }
        catch (ForestRuntimeException e) {
            log.error("接口发送失败", e);
        }
        finally {
            if(null != f && f.exists())
            {
                boolean delete = f.delete();
                if(!delete)
                {
                    log.error("删除临时文件失败");
                }
            }
        }


        return "";
    }

    public Map<String, Object> generateSignMap() {
        Map<String, Object> map = new HashMap<>(4);
        String timestamp = DateUtil.format(DateUtil.date(), "yyyyMMddHHmm");
        String nonce = UUID.randomUUID().toString().replaceAll("-","");

        String[] params = {clientId, timestamp, nonce, clientSecret};
        Arrays.sort(params);
        String sortedStr = String.join("", params);
        String sign = DigestUtil.md5Hex(sortedStr).toUpperCase();

        map.put("clientId", clientId);
        map.put("timestamp", timestamp);
        map.put("nonce", nonce);
        map.put("sign", sign);
        return map;
    }

    @Override
    public JSONObject stopBroadcast(String id) {
        Map<String, Object> map = generateSignMap();
        try {
            return roadBroadcastApi.stopBroadcast(map, id);
        } catch (ForestRuntimeException e) {
            log.error("接口发送失败", e);
        }
        return new JSONObject();
    }

    @Override
    public JSONObject currentState(String id) {
        Map<String, Object> map = generateSignMap();
        try {
            return roadBroadcastApi.currentState(map, id);
        } catch (ForestRuntimeException e) {
            log.error("接口发送失败", e);
        }
        return new JSONObject();
    }

    @Override
    public JSONObject currentPlayContext(String id) {
        Map<String, Object> map = generateSignMap();
        try {
            return roadBroadcastApi.currentPlayContext(map, id);
        } catch (ForestRuntimeException e) {
            log.error("接口发送失败", e);
        }
        return new JSONObject();
    }

    @Override
    public JSONObject audioList(String id) {
        Map<String, Object> map = generateSignMap();
        try {
            return roadBroadcastApi.audioList(map, id);
        } catch (ForestRuntimeException e) {
            log.error("接口发送失败", e);
        }
        return new JSONObject();
    }

    @Override
    public JSONObject playBroadcast(File file, PlayDto dto) {
        Map<String, Object> map = generateSignMap();
        try {
            String jsonString = JSONObject.toJSONString(dto);

            return roadBroadcastApi.playBroadcast(map, null , jsonString);
        } catch (ForestRuntimeException e) {
            log.error("接口发送失败", e);
        }
        return new JSONObject();
    }

    @Override
    public void copyFromCopy() {
        List<RoadBroadcast> all = this.findAll();
        List<RoadBroadcastCopy> allCopy = iRoadBroadcastCopyService.findAll();

        if(!all.isEmpty() && !allCopy.isEmpty()) {
            Map<String, RoadBroadcastCopy> allCopyMap =
                    allCopy.stream().filter(i -> StrUtil.isNotBlank(i.getDeviceIp()))
                            .collect(Collectors.toMap(RoadBroadcastCopy::getDeviceIp, i -> i, (i1, i2) -> i2));

            all.forEach(i -> {
                String key = i.getDeviceIp();
                RoadBroadcastCopy copy = allCopyMap.get(key);
                if(null != copy)
                {
                    i.setDeviceId(copy.getDeviceId());
                    i.setDevicePort(copy.getDevicePort());
                    i.setConnectConfig(copy.getConnectConfig());
                    i.setOnlineState(copy.getOnlineState());
                    i.setPlayState(copy.getPlayState());
                    i.setLastOnlineTime(copy.getLastOnlineTime());
                    if(!i.getId().equals(copy.getId())) {
                        this.deleteById(i.getId());
                        i.setId(copy.getId());
                        i.setCreateTime(new Date());
                        i.setCreateBy("kingroad");
                        this.save(i);
                    }
                    else
                    {
                        i.setUpdateTime(new Date());
                        i.setUpdateBy("kingroad");
                        this.update(i);
                    }
                    allCopyMap.remove(key);
                }
            });

            if(!allCopyMap.isEmpty())
            {
                allCopyMap.forEach((k, v) -> {
                    log.info("多余copy数据：{}-{}", v.getOrgName(), v.getDeviceIp());
                });
            }
        }


    }

    //    @Resource
//    private RoadBroadcastDao roadBroadcastDao;
//
//    /**
//     * 通过ID查询单条数据
//     *
//     * @param id 主键
//     * @return 实例对象
//     */
//    @Override
//    public RoadBroadcast queryById(String id) {
//        return this.roadBroadcastDao.queryById(id);
//    }
//
//    /**
//     * 分页查询
//     *
//     * @param roadBroadcast 筛选条件
//     * @param pageRequest   分页对象
//     * @return 查询结果
//     */
//    @Override
//    public Page<RoadBroadcast> queryByPage(RoadBroadcast roadBroadcast, PageRequest pageRequest) {
//        long total = this.roadBroadcastDao.count(roadBroadcast);
//        return new PageImpl<>(this.roadBroadcastDao.queryAllByLimit(roadBroadcast, pageRequest), pageRequest, total);
//    }
//
//    /**
//     * 新增数据
//     *
//     * @param roadBroadcast 实例对象
//     * @return 实例对象
//     */
//    @Override
//    public RoadBroadcast insert(RoadBroadcast roadBroadcast) {
//        this.roadBroadcastDao.insert(roadBroadcast);
//        return roadBroadcast;
//    }
//
//    /**
//     * 修改数据
//     *
//     * @param roadBroadcast 实例对象
//     * @return 实例对象
//     */
//    @Override
//    public RoadBroadcast update(RoadBroadcast roadBroadcast) {
//        this.roadBroadcastDao.update(roadBroadcast);
//        return this.queryById(roadBroadcast.getId());
//    }
//
//    /**
//     * 通过主键删除数据
//     *
//     * @param id 主键
//     * @return 是否成功
//     */
//    @Override
//    public boolean deleteById(String id) {
//        return this.roadBroadcastDao.deleteById(id) > 0;
//    }
}
