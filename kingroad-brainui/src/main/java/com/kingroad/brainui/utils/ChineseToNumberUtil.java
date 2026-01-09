package com.kingroad.brainui.utils;

import cn.hutool.core.lang.Dict;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * ChineseToNumberUtil Description
 * 中文数字转阿拉伯数字
 * @author Alec
 * @date 2026-01-05 16:58
 */
public class ChineseToNumberUtil {

    /**
     * 中文数字转阿拉伯数字
     * @param numStr 中文数字
     * @return 阿拉伯数字
     */
    public static BigDecimal chinese2Number(String numStr){
        if(StrUtil.isEmpty(numStr)){
            return new BigDecimal(0);
        }
        /*
         * 剔除非中文数字，只适合数字存在一部分，例：第十一大队（替换后“十一”），
         */
        List<String> baseUnits = Arrays.asList("负", "零", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十", "百", "千", "万", "亿", "兆", "点");
        StringBuilder newNumStr = new StringBuilder();
        for (int i = 0; i < numStr.length(); i++) {
            String c = String.valueOf(numStr.charAt(i));
            if(baseUnits.contains(c))
            {
                newNumStr.append(c);
            }
        }
        numStr = newNumStr.toString();
        if(StrUtil.isEmpty(numStr)){
            return new BigDecimal(0);
        }
        Dict baseUnitDict = Dict.create().set("零", 0L).set("〇", 0L).set("一", 1L).set("壹", 1L).set("二", 2L).set("贰", 2L)
                .set("三", 3L).set("叁", 3L).set("四", 4L).set("肆", 4L).set("五", 5L).set("伍", 5L).set("六", 6L)
                .set("陆", 6L).set("七", 7L).set("柒", 7L).set("八", 8L).set("捌", 8L).set("九", 9L).set("玖", 9L)
                .set("十", 10L).set("拾", 10L).set("百", 100L).set("佰", 100L).set("千", 1000L).set("仟", 1000L)
                .set("万", 10000L).set("萬", 10000L).set("亿", 100000000L).set("億", 100000000L).set("兆", 1000000000000L);
        /* 如果出现意料之外的字符,直接返回0 */
        if(!ReUtil.findAll(StrUtil.format("[^{}负点]", String.join("", baseUnitDict.keySet())), numStr, 0).isEmpty()){
            return new BigDecimal(0);
        }
        boolean minusFlag = false;
        if(numStr.startsWith("负")){
            minusFlag = true;
            numStr = numStr.substring(1);
        }
        //整数部分
        String integerStr = null;
        //小数部分
        String decimalStr = null;
        if (numStr.indexOf('点') == -1) {
            integerStr = numStr;
            decimalStr = "";
        } else {
            String[] parts = numStr.split("点");
            integerStr = parts[0];
            decimalStr = parts[1];
        }
        String[] integerCharArr = integerStr.split("");
        /* 整数总计 */
        BigDecimal integerNum = new BigDecimal(0);
        /* 整数总计级别记录 */
        Long sumLevel = 0L;
        /* 分阶段合计 */
        BigDecimal subNum = new BigDecimal(0);
        /* 分阶段级别记录 */
        Long subLevel = 0L;
        /* 当前计算值 */
        BigDecimal calcNum = new BigDecimal(0);
        for(int x = 0; x < integerCharArr.length; x++){
            String charStr = integerCharArr[x];
            Long curVal = baseUnitDict.getLong(charStr);
            switch (charStr){
                case "十":
                case "拾":
                case "百":
                case "佰":
                case "千":
                case "仟":
                case "万":
                case "萬":
                case "亿":
                case "億":
                case "兆":
                    /* 处理计数单位前没有量词的特例,例如十一[十 拾前面没有具体的量词],按照语法特性,前面应为一 */
                    if(("十".equals(charStr) || "拾".equals(charStr)) && NumberUtil.equals(NumberUtil.toBigDecimal(0), calcNum)){
                        calcNum = NumberUtil.toBigDecimal(1);
                    }
                    if(curVal >= sumLevel){
                        /* 如果当前的计数单位级别 大于等于 总计计数单位级别, 则将总计与所有下阶计数相加,再与当前计数单位级别数值相乘,除总计外其他计数归零 */
                        subLevel = 0L;
                        sumLevel = curVal;
                        subNum = subNum.add(calcNum);
                        integerNum = integerNum.add(subNum).multiply(NumberUtil.toBigDecimal(curVal));
                        subNum = subNum.multiply(NumberUtil.toBigDecimal(0));
                    } else{
                        if(curVal >= subLevel){
                            subLevel = curVal;
                            subNum = subNum.add(calcNum).multiply(NumberUtil.toBigDecimal(curVal));
                        } else{
                            subNum = subNum.add(calcNum.multiply(NumberUtil.toBigDecimal(curVal)));
                        }
                    }
                    calcNum = calcNum.multiply(NumberUtil.toBigDecimal(0));
                    break;
                default:
                    calcNum = calcNum.add(NumberUtil.toBigDecimal(curVal));
                    break;
            }
            /* 处理完最后一个字符, 将剩余的计数相加 */
            if(x < (integerCharArr.length - 1)){
                continue;
            }
            integerNum = integerNum.add(subNum.add(calcNum));
        }
        /* 小数总计 */
        BigDecimal decimalNum = new BigDecimal(0);
        String[] decimalCharArr = decimalStr.split("");
        for(int x = 0; x < decimalCharArr.length; x++){
            String charStr = decimalCharArr[x];
            Long curVal = baseUnitDict.getLong(charStr);
            decimalNum = decimalNum.add(NumberUtil.toBigDecimal(curVal).divide(NumberUtil.toBigDecimal(10).pow(x+1)));
        }
        return new BigDecimal(0).add(integerNum).add(decimalNum).multiply(NumberUtil.toBigDecimal(minusFlag?-1:1));
    }
}
