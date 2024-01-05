package com.kingroad.brainui.pc.bigscreen.dto;

import com.kingroad.brainui.pc.cacheentity.basics.SectionCongestionCache;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author: jiaokunpeng
 * @Date: 2021/12/18 14:43
 * @Description: com.kingroad.brainui.pc.bigScreen.dto
 * @version: 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "百度拥堵路段排名")
public class SectionYdDto {
    @ApiModelProperty("列表")
//    private List<SectionYdTimeRank> ydList;
    private List<SectionCongestionCache> ydList;

    @ApiModelProperty("累计拥堵/个")
    private String ydTotalNum;

    @ApiModelProperty("总时长/小时")
    private String ydTotalTime;

}
