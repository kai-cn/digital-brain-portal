package com.kingroad.brainui.phone.nearby.dto;

import com.kingroad.brainui.pc.cacheentity.basics.BridgeInfoDto;
import com.kingroad.brainui.pc.servicearea.dto.ServiceAreaMainBoardDto;
import com.kingroad.brainui.pc.tollAge.dto.TollScreenInfoDto;
import com.kingroad.brainui.phone.gantry.dto.GantryDto;
import com.kingroad.brainui.web.video.dto.VideoCloudInfoDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class BasePointSummaryDto {

    @ApiModelProperty("收费站")
    private List<TollScreenInfoDto> tollDtos;

    @ApiModelProperty("服务区")
    private List<ServiceAreaMainBoardDto> serviceAreaDtos;

    @ApiModelProperty("隧道")
    private List<VideoCloudInfoDto> tunnelDtos;

    @ApiModelProperty("桥梁")
    private List<BridgeInfoDto> bridgeInfoDtos;

    @ApiModelProperty("门架")
    private List<GantryDto> gantryDtos;
}
