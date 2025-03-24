package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum AiUrlhttpsChangeEnum {

    /**
     * originalUrl ori
     * changeUrl change
     */
    ONE("http://36.200.10.201:8787/", "https://36.200.20.19/aiurl0/"),
    TOW("http://36.200.10.202:8787/", "https://36.200.20.19/aiurl1/"),
    THREE("http://36.200.10.203:8787/", "https://36.200.20.19/aiurl2/")
    ;

    private String originalUrl;

    private String changeUrl;

    AiUrlhttpsChangeEnum(String originalUrl, String changeUrl)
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

    public static AiUrlhttpsChangeEnum getEnumByOriginal(String oriUrl)
    {
        for(AiUrlhttpsChangeEnum e: AiUrlhttpsChangeEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}