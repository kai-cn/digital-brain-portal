package com.kingroad.brainui.pc.cacheEntity.basics;

import com.kingroad.brainui.pc.cacheEntity.basics.inside.HousrSpeedDto;
import com.kingroad.brainui.pc.cacheEntity.basics.inside.PathCoordinateDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class GantryRangeSpeedDto {

    @ApiModelProperty("起始门架编码")
    private String startGantryCode;

    @ApiModelProperty("起始门架名称")
    private String startGantryName;

    @ApiModelProperty("终点门架编码")
    private String endGantryCode;

    @ApiModelProperty("终点门架名称")
    private String endGantryName;

    @ApiModelProperty("近两小时车速")
    private List<PathCoordinateDto> points;

    @ApiModelProperty("平均速度")
    private String avgSpeed;

    @ApiModelProperty("拥堵级别 [1:严重拥堵0<avgSpeed<15，2:拥堵15<avgSpeed<30，3:缓行30<avgSpeed<50，4:畅通avgSpeed>50]")
    private String blockState;

    @ApiModelProperty("里程")
    private String mileage;

    @ApiModelProperty("区间流量")
    private Integer flow;

    @ApiModelProperty("方向")
    private String direction;

    @ApiModelProperty("所属路段")
    private String sectionName;

    @ApiModelProperty("近两小时车速")
    private List<HousrSpeedDto> nearTowHousrSpeed;

}
