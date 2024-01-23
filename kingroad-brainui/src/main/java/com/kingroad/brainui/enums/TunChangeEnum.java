package com.kingroad.brainui.enums;

import lombok.Getter;

/**
 * VideoChangeEnum Description
 *
 * @author Alec
 * @date 2023-08-02 10:05
 */
@Getter
public enum TunChangeEnum {

    /**
     * originalUrl ori
     * changeUrl change
     */
    ONE("http://36.101.150.200:8080/", "https://36.200.20.19/tun0/"),
    TOW("http://36.106.101.56:8080/", "https://36.200.20.19/tun1/"),
    THREE("http://36.103.7.245:8080/", "https://36.200.20.19/tun2/"),
    FOUR("http://36.103.168.70:8080/", "https://36.200.20.19/tun3/"),
    FIVE("http://36.103.144.2:8080/", "https://36.200.20.19/tun4/"),
    SIX("http://36.103.155.26:8080/", "https://36.200.20.19/tun5/"),
    SEVEN("http://36.103.3.240:8080/", "https://36.200.20.19/tun6/"),
    EIGHT("http://36.103.66.221:8080/", "https://36.200.20.19/tun7/"),
    NINE("http://36.103.66.230:8080/", "https://36.200.20.19/tun8/"),
    TEN("http://36.104.100.22:8080/", "https://36.200.20.19/tun9/"),
    ELE("http://36.120.1.180:8080/", "https://36.200.20.19/tun10/"),
    TWV("http://36.101.6.222:18080/", "https://36.200.20.19/tun11/"),
    THI("http://36.101.50.244:18080/", "https://36.200.20.19/tun12/")
    ;

    private String originalUrl;

    private String changeUrl;

    TunChangeEnum(String originalUrl, String changeUrl)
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

    public static TunChangeEnum getEnumByOriginal(String oriUrl)
    {
        for(TunChangeEnum e: TunChangeEnum.values())
        {
            if(e.getOriginalUrl().contains(oriUrl))
            {
                return e;
            }
        }
        return null;
    }
}