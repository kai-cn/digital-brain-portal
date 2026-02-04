package com.kingroad.brainui.pc.road.vo;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum VendorEnum {

    /**
     * originalUrl ori
     * changeUrl change
     */
    CHANGDIAN("畅电", "CHANGDIAN"),
    HUATIANCHENG("华天成", "HUATIANCHENG"),
    JUSHENG("聚声科技", "JUSHENG")
    ;

    private String originalUrl;

    private String changeUrl;

    VendorEnum(String originalUrl, String changeUrl)
    {
        this.originalUrl = originalUrl;
        this.changeUrl = changeUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public void setChangesUrl(String changesUrl) {
        this.changeUrl = changesUrl;
    }

    public static VendorEnum getEnumByOriginal(String oriUrl)
    {
        for(VendorEnum e: VendorEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}