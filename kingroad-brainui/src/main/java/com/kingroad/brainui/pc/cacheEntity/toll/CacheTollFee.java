package com.kingroad.brainui.pc.cacheEntity.toll;

import com.kingroad.brainui.pc.tollAge.dto.TollFeeDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "收费站收费业务")
@RedisCacheData("CACHE_TOLL_FEE")
public class CacheTollFee {

    @ApiModelProperty("昨日收费")
    @RedisCacheField(value = "yesterdayFee",type = RedisCacheFieldTypeEnum.FIELD)
    private String yesterdayFee;

    @ApiModelProperty("收费站收费第一")
    @RedisCacheField(value = "tollTop1",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollTop1;

    @ApiModelProperty("收费站收费第一金额")
    @RedisCacheField(value = "tollTop1Fee",type = RedisCacheFieldTypeEnum.FIELD)
    private String tollTop1Fee;

    @ApiModelProperty("路段收费第一")
    @RedisCacheField(value = "sectionTop1",type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionTop1;

    @ApiModelProperty("路段收费第一金额")
    @RedisCacheField(value = "sectionTop1Fee",type = RedisCacheFieldTypeEnum.FIELD)
    private String sectionTop1Fee;

    @ApiModelProperty("ETC收费")
    @RedisCacheField(value = "ETCFee",type = RedisCacheFieldTypeEnum.FIELD)
    private String ETCFee;

    @ApiModelProperty("其他收费")
    @RedisCacheField(value = "otherFee",type = RedisCacheFieldTypeEnum.FIELD)
    private String otherFee;

    @ApiModelProperty("涨跌")
    @RedisCacheField(value = "upOrDown",type = RedisCacheFieldTypeEnum.FIELD)
    private String upOrDown;
}
