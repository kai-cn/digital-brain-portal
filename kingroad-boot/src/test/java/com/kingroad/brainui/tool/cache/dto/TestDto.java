package com.kingroad.brainui.tool.cache.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;

import lombok.Data;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/16 14:26
 * @Description: com.kingroad.brainui.web.brief.controller
 * @version: 1.0
 */
@Data
@RedisCacheData("LEATEST_WEEK_FLOW")
public class TestDto {
    @RedisCacheField(value = "day",type = RedisCacheFieldTypeEnum.OBJECT)
    private Day day;


}
