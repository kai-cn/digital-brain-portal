package com.kingroad.brainui.pc.tunnel.dto;

import com.kingroad.brainui.pc.tunnel.dto.inside.OptionDto;
import com.kingroad.brainui.web.video.dto.TunnelDetailDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("动环隧道信息")
public class DynamicLoopTunnelInfoDto {

    @ApiModelProperty("隧道名称")
    private String tunnelName;

    @ApiModelProperty("所属管理中心")
    private String orgName;

    @ApiModelProperty("隧道详情信息")
    private TunnelDetailDto tunnelDetailDto;

    @ApiModelProperty("左上报警角标")
    private List<OptionDto> optionDto;
}
