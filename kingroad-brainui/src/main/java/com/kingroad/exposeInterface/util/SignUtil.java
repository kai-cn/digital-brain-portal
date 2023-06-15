package com.kingroad.exposeInterface.util;

import com.kuiren.exception.CustomFailureException;
import org.springframework.data.redis.core.script.DigestUtils;

import java.util.Objects;

/**
 * 签名工具类
 */
public class SignUtil {

    private static final String SALT = "brain";
    private static final String NONCESTR = "d7c2d2743f4547518a02e296a65f2007";

    public static String createSign(){
        return DigestUtils.sha1DigestAsHex(SALT + NONCESTR);
    }

    /**
     * 验签
     * @param sign     签名
     * @param nonceStr 随机字符
     * @param sha1Str  签名字符
     */
    public static void aiotValidSign(String sign, String nonceStr, String sha1Str) {
        if(!sha1Str.equals(SALT+NONCESTR)){
            throw new CustomFailureException("参数错误");
        }
        AssertUtil.isFalse(sign == null, "签名不能位空");
        AssertUtil.isFalse(nonceStr == null || nonceStr.trim().length() != 32, "随机字符串必须为32位非空字符");
        AssertUtil.isTrue(Objects.equals(sign, DigestUtils.sha1DigestAsHex(sha1Str)), "签名错误");
    }

}
