package com.kingroad.brainui.pc.electromechanical.dto;

import com.kingroad.brainui.web.crosscache.dto.PointDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "故障点详情实体类")
public class ElectromechanicalDetailDto {

    @ApiModelProperty("轻微故障点")
    private List<com.kingroad.brainui.web.crosscache.dto.PointDto> slightPoint;

    @ApiModelProperty("一般故障点")
    private List<com.kingroad.brainui.web.crosscache.dto.PointDto> generalPoint;

    @ApiModelProperty("严重故障点")
    private List<PointDto> seriousPoint;

}
