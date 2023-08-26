package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum VideoChangeEnum {

    ONE("http://36.200.10.185:83/", "https://36.200.20.19/videoOne/"),
    TOW("http://36.200.10.183:83/", "https://36.200.20.19/videoTwo/"),
    THREE("http://36.200.10.184:83/", "https://36.200.20.19/videoThree/"),
    FOUR("http://36.200.10.186:83/", "https://36.200.20.19/videoFour/"),
    FIVE("http://36.200.10.187:83/", "https://36.200.20.19/videoFive/"),
    SIX("http://36.200.10.3:83/", "https://36.200.20.19/videoSix/"),
    SEVEN("http://36.200.10.11:6120/", "https://36.200.20.19/videoSeven/")
    ;

    private String originalUrl;

    private String changeUrl;

    VideoChangeEnum(String originalUrl, String changeUrl)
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

    public static VideoChangeEnum getEnumByOriginal(String oriUrl)
    {
        for(VideoChangeEnum e: VideoChangeEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}