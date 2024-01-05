package com.kingroad.brainui.pc.bigscreen.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("天气实体")
public class WeatherInfoDto {

    @ApiModelProperty("市县区")
    private String city;

    @ApiModelProperty("行政编码")
    private String adcode;

    @ApiModelProperty("风力级别，单位：级")
    private String windpower;

    @ApiModelProperty("天气现象（汉字描述）")
    private String weather;

    @ApiModelProperty("实时气温，单位：摄氏度")
    private String temperature;

    @ApiModelProperty("空气湿度")
    private String humidity;

    @ApiModelProperty("风向描述")
    private String winddirection;

    @ApiModelProperty("数据发布的时间")
    private String reporttime;

    @ApiModelProperty("中心点")
    private LongLatiDto center;
}
