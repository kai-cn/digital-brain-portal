package com.kingroad.util;

import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.IdUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * @description: 雪花算法
 * TODO
 */
@Component
public class SnowFlakeConfig {

    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private long workerId;
    private long datacenterId=1;
    private  final Snowflake snowflake= IdUtil.getSnowflake(workerId,datacenterId);

    @PostConstruct
    public void init(){
        workerId = NetUtil.ipv4ToLong(NetUtil.getLocalhostStr());
    }

    public synchronized  String snowFlakeId(){
        return String.valueOf(snowflake.nextId());
    }

    public synchronized  String snowFlakeId(long workerId,long datacenterId){
        return String.valueOf(IdUtil.getSnowflake(workerId, datacenterId).nextId());
    }
}
