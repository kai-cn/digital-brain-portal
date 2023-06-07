package com.kingroad.exposeInterface.util;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.util.StringUtils;

import java.util.Arrays;

/**
 * 签名工具类
 */
public class SignUtil {

    //要加入签名的字段
    private static final String[] strArr = new String[]{"timestamp", "appId", "key"};

    /**
     * 生成签名
     *
     * @param appId
     * @param key
     * @return
     * @throws Exception
     */
    public static String createSign(String appId, String key) {
        if (StringUtils.isEmpty(appId) || StringUtils.isEmpty(key)) {
            return null;
        }

        Long time = System.currentTimeMillis();//当前时间戳
        //毫秒数除以10000得到加密的需要参数，精确到10秒内
        String timestamp = String.valueOf(time / 10000);

        StringBuffer sb = new StringBuffer();
        Arrays.sort(strArr);//把需要加密的字符串按照字母排序
        for (String str : strArr) {
            if ("appId".equals(str)) {
                sb.append(str).append("=").append(appId).append("&");
            }

            if ("key".equals(str)) {
                sb.append(str).append("=").append(key).append("&");
            }

            if ("timestamp".equals(str)) {
                sb.append(str).append("=").append(timestamp).append("&");
            }
        }
        //去掉最后一个 & 符号
        String data = sb.toString().substring(0, sb.length() - 1);
        //使用 MD5 加密，并全部转成大写，得到签名
        String sign = DigestUtils.md5Hex(data).toUpperCase();
        return sign;
    }

    /**
     * 校验签名是否正确
     * @param appId
     * @param key
     * @param sign
     * @return
     */
    public static Boolean checkSign(String appId, String key, String sign) {
        if (StringUtils.isEmpty(appId) || StringUtils.isEmpty(key) || StringUtils.isEmpty(sign)) {
            return false;
        }

        Long time = System.currentTimeMillis();//当前时间戳
        //避免临界值的出现：比如发送方生成签名的时候是10秒，通过网络传输后11秒到达，因此允许误差10-11秒内都有效
        Long timestamp = time / 10000;
        Long timestamp_sub = timestamp - 1;

        String timestamp_1 = String.valueOf(timestamp);
        String timestamp_2 = String.valueOf(timestamp_sub);

        StringBuffer sb_1 = new StringBuffer();
        StringBuffer sb_2 = new StringBuffer();
        Arrays.sort(strArr);//把需要加密的字符串按照字母排序
        for (String str : strArr) {
            if ("appId".equals(str)) {
                sb_1.append(str).append("=").append(appId).append("&");
                sb_2.append(str).append("=").append(appId).append("&");
            }

            if ("key".equals(str)) {
                sb_1.append(str).append("=").append(key).append("&");
                sb_2.append(str).append("=").append(key).append("&");
            }

            if ("timestamp".equals(str)) {
                sb_1.append(str).append("=").append(timestamp_1).append("&");
                sb_2.append(str).append("=").append(timestamp_2).append("&");
            }
        }
        //去掉最后一个 & 符号
        String data_1 = sb_1.toString().substring(0, sb_1.length() - 1);
        String data_2 = sb_2.toString().substring(0, sb_2.length() - 1);
        //使用 MD5 加密，并全部转成大写，得到签名
        String sign_1 = DigestUtils.md5Hex(data_1).toUpperCase();
        String sign_2 = DigestUtils.md5Hex(data_2).toUpperCase();
        if(sign.equals(sign_1) || sign.equals(sign_2)){
            return true;
        }
        return false;
    }


    public static void main(String[] args) throws Exception {
        String sign = SignUtil.createSign("brain", "d7c2d2743f4547518a02e296a65f2007");
        System.out.println("生成签名：" + sign);
    }

}
