package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.MainStatisticsDto;
import com.kingroad.brainui.pc.maintain.dto.MaintainRepairDetailDto;
import com.kingroad.brainui.pc.maintain.dto.PatrolCarDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author yangfu
 * @date 2022/4/12 14:13
 **/
@Data
@ApiModel("养护信息")
public class MaintainInfoDto {

    @ApiModelProperty("车牌号")
    private String patrolCar;

    @ApiModelProperty("维修点id")
    private String maintainId;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;

    @ApiModelProperty("角度")
    private String angle;

    @ApiModelProperty("状态(0:未工作,1:工作中)")
    private String status;

    @ApiModelProperty("状态  0: 进行中 1:待验收")
    private String maintainStatus;

    @ApiModelProperty("类型 1:维修点 2:救援车")
    private String type;
}
