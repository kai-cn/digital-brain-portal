package com.kingroad.brainui.pc.tollage.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "车道状态")
@RedisCacheData("CACHE_TOLL_LANE_STATUS")
public class TollLaneDto {

    @ApiModelProperty("车道状态 (0:正常 1:封闭)")
    @RedisCacheField(value = "LANE_STATUS",type = RedisCacheFieldTypeEnum.FIELD)
    private String laneStatus = "0";

    @ApiModelProperty("车道显示编码")
    @RedisCacheField(value = "SHOW_LANE_CODE",type = RedisCacheFieldTypeEnum.FIELD)
    private String showLaneCode;

    @ApiModelProperty("车道类型（中文）")
    @RedisCacheField(value = "LANE_TYPE",type = RedisCacheFieldTypeEnum.FIELD)
    private String laneType;

    @ApiModelProperty("车道类型（数字）：1：ETC车道；2：混合车道；3：MTC车道")
    private String type;

    @ApiModelProperty("车道车流量")
    private String laneFlow;
}
