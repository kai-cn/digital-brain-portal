package com.kingroad.brainui.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * GisUtil Description
 *
 * @author Alec
 * @date 2024-09-26 13:41
 */
public class GisUtil {

    /**
     * 地球半径，单位为公里
     */
    private static final double EARTH_RADIUS = 6371.393;

    public static BigDecimal getDistance(BigDecimal lat1, BigDecimal lon1, BigDecimal lat2, BigDecimal lon2) {
        /*
         * 转化为弧度
         */
        BigDecimal radiansAx = BigDecimal.valueOf(Math.toRadians(lon1.doubleValue()));
        BigDecimal radiansAy = BigDecimal.valueOf(Math.toRadians(lat1.doubleValue()));
        BigDecimal radiansBx = BigDecimal.valueOf(Math.toRadians(lon2.doubleValue()));
        BigDecimal radiansBy= BigDecimal.valueOf(Math.toRadians(lat2.doubleValue()));

        //公式中“cosβ1cosβ2cos（α1-α2）+sinβ1sinβ2”的部分，得到∠AOB的cos值
        BigDecimal cos = BigDecimal.valueOf(
                (Math.cos(radiansAy.doubleValue()) * Math.cos(radiansBy.doubleValue()) *
                        Math.cos(radiansAx.doubleValue() - radiansBx.doubleValue()) +
                        Math.sin(radiansAy.doubleValue()) * Math.sin(radiansBy.doubleValue())));

        BigDecimal acos = BigDecimal.valueOf(Math.acos(cos.doubleValue()));


        BigDecimal rtn = BigDecimal.valueOf(EARTH_RADIUS).multiply(acos).setScale(3, RoundingMode.HALF_UP);
        return rtn;
    }

    public static void main(String[] args) {
        BigDecimal distance = GisUtil.getDistance(BigDecimal.valueOf(28.565395996343597), BigDecimal.valueOf(115.75883283165541), BigDecimal.valueOf(28.576095666666667), BigDecimal.valueOf(115.738830166666660));
        System.out.println(distance.doubleValue());
    }

}
