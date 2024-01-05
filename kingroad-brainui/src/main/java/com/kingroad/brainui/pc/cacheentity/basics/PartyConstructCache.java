package com.kingroad.brainui.pc.cacheentity.basics;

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
@RedisCacheData("PARTY_CONSTRUCT_CACHE")
public class PartyConstructCache {

    @ApiModelProperty("党委/党总支数")
    @RedisCacheField("partyCommittees")
    private String partyCommittees;

    @ApiModelProperty("党支部数")
    @RedisCacheField("partyBranchs")
    private String partyBranchs;

    @ApiModelProperty("正式党员数")
    @RedisCacheField("partyFormals")
    private String partyFormals;

    @ApiModelProperty("三会一课次数")
    @RedisCacheField("partyCommittees")
    private String threeAndOne;

    @ApiModelProperty("两学一做次数")
    @RedisCacheField("twoAndOne")
    private String twoAndOne;

}
