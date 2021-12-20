package com.kingroad.brainui.pc.electromechanical.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.EleTroublePointDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "故障点详情实体类")
public class ElectromechanicalDetailDto {

    @ApiModelProperty("故障点")
    private List<EleTroublePointDto> pointDtoList;


}
