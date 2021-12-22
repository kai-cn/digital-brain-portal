package com.fxkj.entity;

import lombok.Data;

import java.util.Map;

/**
 * redis建管工程项目缓存值
 * @author yashon
 * @description TODO
 * @date 2021-12-16 16:31
 */
@Data
public class RedisNewProjectVo {
    /**
     * 总里程数
     */
    private Double totalMileage;
    /**
     * 拟建对象
     */
    private Map<String,Object> proposeConstruct;
    /**
     * 在建项目对象
     */
    private Map<String,Object> underConstruct;
}
