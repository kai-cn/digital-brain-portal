package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum AiUrlChangeEnum {

    /**
     * originalUrl ori
     * changeUrl change
     */
    ONE("http://36.200.10.201:8787/", "http://36.200.20.14:8787/"),
    TOW("http://36.200.10.202:8787/", "http://36.200.20.14:8788/"),
    THREE("http://36.200.10.203:8787/", "http://36.200.20.14:8789/")
    ;

    private String originalUrl;

    private String changeUrl;

    AiUrlChangeEnum(String originalUrl, String changeUrl)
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

    public static AiUrlChangeEnum getEnumByOriginal(String oriUrl)
    {
        for(AiUrlChangeEnum e: AiUrlChangeEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}