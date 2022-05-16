package com.kingroad.brainui.utils;

/**
 * 计算两个经纬度之间的距离
 * @author yf
 * @date 2022/3/29
 **/
public class CalculateTwoLanLonUtil {

    /**
     * 地球半径,单位千米
     */
    private static final double EARTH_RADIUS = 6371.393;
    private static double rad(double d) {
        return d * Math.PI / 180.0;
    }

    /**
     * 基于googleMap中的算法得到两经纬度之间的距离, 计算精度与谷歌地图的距离精度差不多
     * @param lat1 第一个纬度
     * @param lng1 第一个经度
     * @param lat2 第二个纬度
     * @param lng2 第二个经度
     * @return 两个经纬度的距离
     */
    public static double getDistance(String lat1,String lng1,String lat2,String lng2) {
        double radLat1 = rad(Double.parseDouble(lat1));
        double radLat2 = rad(Double.parseDouble(lat2));
        double a = radLat1 - radLat2;
        double b = rad(Double.parseDouble(lng1)) - rad(Double.parseDouble(lng2));

        double s = 2 * Math.asin(Math.sqrt(Math.pow(Math.sin(a/2),2) +
                Math.cos(radLat1)*Math.cos(radLat2)*Math.pow(Math.sin(b/2),2)));
        s = s * EARTH_RADIUS;
        s = Math.round(s * 10000) / 10000;
        return s;

    }

    /**
     * 高德经纬度计算巨鹿
     * @param latitude1 第一个纬度
     * @param longitude1 第一个经度
     * @param latitude2 第二个纬度
     * @param longitude2 第二个经度
     * @return  米
     */
    public static double calculateLineDistance(String latitude1, String longitude1, String latitude2, String longitude2) {
        try {
            double var2 = Double.parseDouble(longitude1);
            double var4 = Double.parseDouble(latitude1);
            double var6 = Double.parseDouble(longitude2);
            double var8 = Double.parseDouble(latitude2);

            var2 *= 0.01745329251994329D;
            var4 *= 0.01745329251994329D;
            var6 *= 0.01745329251994329D;
            var8 *= 0.01745329251994329D;
            double var10 = Math.sin(var2);
            double var12 = Math.sin(var4);
            double var14 = Math.cos(var2);
            double var16 = Math.cos(var4);
            double var18 = Math.sin(var6);
            double var20 = Math.sin(var8);
            double var22 = Math.cos(var6);
            double var24 = Math.cos(var8);
            double[] var28 = new double[3];
            double[] var29 = new double[3];
            var28[0] = var16 * var14;
            var28[1] = var16 * var10;
            var28[2] = var12;
            var29[0] = var24 * var22;
            var29[1] = var24 * var18;
            var29[2] = var20;
            return (Math.asin(Math.sqrt((var28[0] - var29[0]) * (var28[0] - var29[0]) + (var28[1] - var29[1]) * (var28[1] - var29[1]) + (var28[2] - var29[2]) * (var28[2] - var29[2])) / 2.0D) * 1.27420015798544E7D);
        } catch (Throwable var26) {
            var26.printStackTrace();
            return 0.0;
        }

    }
}
