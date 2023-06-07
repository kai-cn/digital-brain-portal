package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.pc.cacheEntity.toll.CacheManageYesterdayObtainFee;
import com.kingroad.brainui.pc.cacheEntity.toll.CacheSectionYesterdayObtainFee;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel("收费排名")
public class ChargeRankingDto {

    @ApiModelProperty("路段排名")
    List<CacheSectionYesterdayObtainFee> sectionFeeList;

    @ApiModelProperty("管理中心排名")
    List<CacheManageYesterdayObtainFee> orgFeeList;
}
