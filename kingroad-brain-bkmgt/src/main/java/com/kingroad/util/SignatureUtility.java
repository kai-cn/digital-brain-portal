package com.kingroad.util;

import org.springframework.util.DigestUtils;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class SignatureUtility {

    //签名秘钥生成代码
    public static String createSignature(Map headerMap, String secretKey, String jsonStr) {
        // （1）将clientId、timeStamp、nonce、secretKey按字典排序后并用&拼接，得到字符串publicStr；
        // （2）去除json字符串进行压缩（即去掉换行，空格信息）得到字符串jsonStr；
        // （3）将第一步得到的字符串和第二步得到的字符串用&拼接；
        // （4）对最终的字符串使用md5加密算法。

        // clientId String 是 应用对应唯一编码
        // signature String 是 签名，生成方式见附录二
        // nonce String 是 签名唯一随机串。用于防止网络重放攻击，建议每一次请求都使用不同的随机字符串（生成方式见附录二）
        // timestamp String 是
        // 请求的时间戳。按照ISO8601标准表示，并需要使用UTC时间，格式为yyyyMMddHHmmss。示例：20180101200000 表示北京时间
        List<String> list = Arrays.asList(headerMap.get("clientId").toString().replace("[", "").replace("]", ""), headerMap.get("timestamp").toString().replace("[", "").replace("]", ""), headerMap.get("nonce").toString().replace("[", "").replace("]", ""), secretKey);
        Collections.sort(list);
        String publicStr = "";
        for (String str : list) {
            if ("".equals(publicStr)) {
                publicStr = str;
            } else {
                publicStr = publicStr + "&" + str;
            }
        }

        // 删除String中的换行和空格
        jsonStr = jsonStr.replace("\n", "");
        jsonStr = jsonStr.replace(" ", "");
        String strAdd = publicStr + "&" + jsonStr;
        String signature = "";
        try {
            signature = DigestUtils.md5DigestAsHex(strAdd.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            System.err.println("加密出错...");
        }
        return signature;
    }
}
