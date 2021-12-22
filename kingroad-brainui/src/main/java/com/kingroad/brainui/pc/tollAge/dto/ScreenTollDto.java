package com.kingroad.brainui.pc.tollAge.dto;



import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(description = "屏幕收费站实体类")
public class ScreenTollDto {

    @ApiModelProperty("收费站编码")
    private String tollCode;

    @ApiModelProperty("收费站名称")
    private String tollName;

    @ApiModelProperty("经度")
    private String longitude;

    @ApiModelProperty("纬度")
    private String latitude;
}
