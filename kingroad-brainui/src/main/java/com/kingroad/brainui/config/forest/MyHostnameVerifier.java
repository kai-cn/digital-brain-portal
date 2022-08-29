package com.kingroad.brainui.config.forest;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/**
 * MyHostnameVerifier Description
 *
 * @author 59986
 * @date 2022-08-09 17:57
 */
public class MyHostnameVerifier implements HostnameVerifier {
    @Override
    public boolean verify(String s, SSLSession sslSession) {
        System.out.println("do MyHostnameVerifier");
        if ("yhxt.jxgsgl.com".equals(s)) {
            return false;
        }
        return true;
    }
}
