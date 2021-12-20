package com.kingroad.brainui.pc.maintain.dto;

import com.kingroad.brainui.pc.cacheEntity.business.inside.MaintenanceOperationDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "养护详细信息实体类")
public class MaintainDetailDto {

    @ApiModelProperty("维修作业点")
    private List<MaintenanceOperationDto> maintenanceOperation;


}
