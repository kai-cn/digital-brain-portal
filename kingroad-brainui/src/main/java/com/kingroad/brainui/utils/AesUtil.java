package com.kingroad.brainui.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.Security;

/**
 * AesUtil AES CBC PKCS7Padding 加解密工具类
 *
 * @author alec
 * @date 2022-08-10 12:00
 */
@Component
public class AesUtil {

    /**
     * 加解密key值
     */
    private String key = "fce4a0a0-ed4b-11ed-aa0b-0242ac130002";

    /**
     * 加解密偏移量
     */
    private String iv = "072b3873-0242ac130002";

    /**
     * 使用三方的加密工具bouncycastle
     */
    @PostConstruct
    public void init()
    {
        Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
    }

    /**
     * 加密方法
     * 把加密的btye[]转成Hex String
     * @param text 待加密字段
     * @return 加密后字段
     * @throws Exception
     */
    public String encrypt(String text) throws Exception
    {
        byte[] keyBytes = this.creatArray(key.getBytes(StandardCharsets.UTF_8));
        byte[] ivBytes = this.creatArray(iv.getBytes(StandardCharsets.UTF_8));
        SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec iv = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key, iv);

        byte[] textBytes = text.getBytes(StandardCharsets.UTF_8);

        byte[] rtnBytes = cipher.doFinal(textBytes);

        return this.byteArr2HexStr(rtnBytes);
    }

    /**
     * 解密方法
     *
     * @param encryptedText 加密后字段
     * @return 解密后字段
     * @throws Exception
     */
    public String decrypt(String encryptedText) throws Exception
    {
        byte[] keyBytes = this.creatArray(key.getBytes(StandardCharsets.UTF_8));
        byte[] ivBytes = this.creatArray(iv.getBytes(StandardCharsets.UTF_8));
        SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec iv = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(Cipher.DECRYPT_MODE, key, iv);

        byte[] textBytes = this.hexStr2ByteArr(encryptedText);
        byte[] rtnBytes = cipher.doFinal(textBytes);

        return new String(rtnBytes, StandardCharsets.UTF_8);
    }

    /**
     * 数组长度转换
     * 未满16位前补0
     * 超过则截取前16位
     * @param oldArray
     * @return
     */
    public byte[] creatArray(byte[] oldArray)
    {
        byte[] newArray = new byte[16];
        int oldArrayLength=oldArray.length;
        byte b = 0;
        if(oldArrayLength < 16)
        {
            int i = 16 - oldArrayLength;
            int k = 0;
            for(int j = 0; j < 16; j++)
            {
                if(i > 0)
                {
                    newArray[j] = b;
                }else
                {
                    newArray[j] = oldArray[k];
                    k++;
                }
                i--;
            }
        }else
        {
            for(int k = 0; k < 16; k++)
            {
                newArray[k] = oldArray[k];
            }
        }
        return newArray;
    }

    /**
     * byte[]转换Hex String
     * @param arrB
     * @return
     */
    public String byteArr2HexStr(byte[] arrB) {
        int iLen = arrB.length;
        // 每个byte用两个字符才能表示，所以字符串的长度是数组长度的两倍
        StringBuffer sb = new StringBuffer(iLen * 2);
        for (int i = 0; i < iLen; i++) {
            int intTmp = arrB[i];
            // 把负数转换为正数
            while (intTmp < 0) {
                intTmp = intTmp + 256;
            }
            // 小于0F的数需要在前面补0
            if (intTmp < 16) {
                sb.append("0");
            }
            sb.append(Integer.toString(intTmp, 16));
        }
        return sb.toString();
    }

    /**
     * Hex String 转换byte[]
     * @param strIn
     * @return
     */
    public byte[] hexStr2ByteArr(String strIn) {
        byte[] arrB = strIn.getBytes();
        int iLen = arrB.length;

        // 两个字符表示一个字节，所以字节数组长度是字符串长度除以2
        byte[] arrOut = new byte[iLen / 2];
        for (int i = 0; i < iLen; i = i + 2) {
            String strTmp = new String(arrB, i, 2);
            arrOut[i / 2] = (byte) Integer.parseInt(strTmp, 16);
        }
        return arrOut;
    }
}
