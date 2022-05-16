package com.kingroad.brainui.pc.bigScreen.dto;

import com.kingroad.brainui.tool.cache.anno.RedisCacheData;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author yangfu
 * @date 2022/4/13 13:38
 **/
@Data
@ApiModel("党建信息")
public class PartyConstructDto {

    @ApiModelProperty("党委/党总支数")
    private String partyCommittees;

    @ApiModelProperty("党支部数")
    private String partyBranchs;

    @ApiModelProperty("正式党员数")
    private String partyFormals;

    @ApiModelProperty("三会一课次数")
    private String threeAndOne;

    @ApiModelProperty("两学一做次数")
    private String twoAndOne;

}
