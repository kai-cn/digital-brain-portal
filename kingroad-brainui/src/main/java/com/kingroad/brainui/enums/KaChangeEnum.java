package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum KaChangeEnum {

    /**
     * originalUrl ori
     * changeUrl change
     */
    ONE("http://36.200.20.11:38080/", "https://36.200.20.19/kak0/"),
    TOW("http://36.200.20.11:38081/", "https://36.200.20.19/kak1/"),
    THREE("http://36.200.20.11:38082/", "https://36.200.20.19/kak2/"),
    FOUR("http://36.200.20.11:38083/", "https://36.200.20.19/kak3/"),
    FIVE("http://36.200.20.11:38084/", "https://36.200.20.19/kak4/"),
    SIX("http://36.200.20.11:38085/", "https://36.200.20.19/kak5/"),
    SEVEN("http://36.200.20.11:38086/", "https://36.200.20.19/kak6/"),
    EIGHT("http://36.200.20.11:38087/", "https://36.200.20.19/kak7/"),
    NINE("http://36.200.20.11:38088/", "https://36.200.20.19/kak8/")
    ;

    private String originalUrl;

    private String changeUrl;

    KaChangeEnum(String originalUrl, String changeUrl)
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

    public static KaChangeEnum getEnumByOriginal(String oriUrl)
    {
        for(KaChangeEnum e: KaChangeEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}