package com.kingroad.brainui.pc.tollAge.dto;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheTollInfo;
import com.kingroad.brainui.pc.cacheEntity.toll.TollCache;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "收费站关闭情况")
public class TollClosedInfoDto {

    @ApiModelProperty("正常")
    private List<TollCache> normal;

    @ApiModelProperty("入口封闭")
    private List<TollCache> inClose;

    @ApiModelProperty("出口封闭")
    private List<TollCache> outClose;

    @ApiModelProperty("出入口封闭")
    private List<TollCache> inAndOutClose;
}
