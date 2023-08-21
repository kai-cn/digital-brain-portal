package com.kingroad.brainui.pc.cacheEntity.basics.inside;

import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * @author zzj
 * @ClassName GroupDto
 * @Description
 * @Date 2023/8/15 16:04
 * @Version 1.0.0
 **/
@ApiModel("维护组信息缓存实体")
@Getter
@Setter
public class GroupDto {

    @ApiModelProperty("id")
    @RedisCacheField("id")
    private String id;

    @ApiModelProperty("维护组名称")
    @RedisCacheField("groupName")
    private String groupName;

    @ApiModelProperty("维护组类型")
    @RedisCacheField("groupType")
    private String groupType;

    @ApiModelProperty("运维组人员")
    @RedisCacheField("numbers")
    private Integer numbers;

    @ApiModelProperty("经度")
    @RedisCacheField("longitude")
    private BigDecimal longitude;

    @ApiModelProperty("纬度")
    @RedisCacheField("latitude")
    private BigDecimal latitude;

}
