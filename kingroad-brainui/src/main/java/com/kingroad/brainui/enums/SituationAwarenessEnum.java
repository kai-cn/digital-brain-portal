package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum SituationAwarenessEnum {

    /**
     * originalUrl ori
     * changeUrl change
     */
    ORIGINAL("http://36.200.40.74:8888/", "https://36.200.20.19/situ/"),
    ONE("http://36.107.100.189:8787/", "https://36.200.20.19/situ0/"),
    TOW("http://36.107.114.105:8787/", "https://36.200.20.19/situ1/"),
    THREE("http://36.107.115.90:8787/", "https://36.200.20.19/situ2/"),
    FOUR("http://36.107.117.100:8787/", "https://36.200.20.19/situ3/"),
    FIVE("http://36.107.119.117:8787/", "https://36.200.20.19/situ4/"),
    SIX("http://36.107.120.128:8787/", "https://36.200.20.19/situ5/"),
    SEVEN("http://36.107.108.99:8787/", "https://36.200.20.19/situ6/"),
    EIGHT("http://36.107.109.99:8787/", "https://36.200.20.19/situ7/"),
    NINE("http://36.107.110.99:8787/", "https://36.200.20.19/situ8/"),
    TEN("http://36.100.112.130:8787/", "https://36.200.20.19/situ9/"),
    ELE("http://36.100.113.130:8787/", "https://36.200.20.19/situ10/"),
    TWV("http://36.100.115.130:8787/", "https://36.200.20.19/situ11/"),
    THI("http://36.100.117.130:8787/", "https://36.200.20.19/situ12/"),
    FOT("http://36.100.118.130:8787/", "https://36.200.20.19/situ13/"),
    FIT("http://36.100.130.130:8787/", "https://36.200.20.19/situ14/"),
    SIT("http://36.100.131.131:8787/", "https://36.200.20.19/situ15/"),
    SET("http://36.100.132.132:8787/", "https://36.200.20.19/situ16/"),
    EIT("http://36.100.133.135:8787/", "https://36.200.20.19/situ17/"),
    NIT("http://36.100.135.135:8787/", "https://36.200.20.19/situ18/"),
    TWT("http://36.103.107.100:8787/", "https://36.200.20.19/situ19/"),
    TWTO("http://36.103.108.100:8787/", "https://36.200.20.19/situ20/"),
    TWTT("http://36.103.110.100:8787/", "https://36.200.20.19/situ21/"),
    TWTH("http://36.104.106.88:8787/", "https://36.200.20.19/situ22/"),
    TWTF("http://36.107.135.51:8787/", "https://36.200.20.19/situ23/"),
    TWTI("http://36.104.103.86:8787/", "https://36.200.20.19/situ24/"),
    TWTS("http://36.104.110.86:8787/", "https://36.200.20.19/situ25/")
    ;

    private String originalUrl;

    private String changeUrl;

    SituationAwarenessEnum(String originalUrl, String changeUrl)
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

    public static SituationAwarenessEnum getEnumByOriginal(String oriUrl)
    {
        for(SituationAwarenessEnum e: SituationAwarenessEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}