package com.kingroad.brainui.utils;


import cn.hutool.core.util.StrUtil;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LineString;
import org.locationtech.jts.operation.buffer.BufferOp;
import org.locationtech.jts.operation.buffer.BufferParameters;

import java.awt.geom.Point2D;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author Alec
 */
public class GeoBufferChecker {

    /**
     * 地球在赤道的平均半径，单位：米
     */
    private static final double EARTH_RADIUS = 6371000;

    /**
     * 线缓冲区生成
     * @param distance 距离(米)
     * @param lineStr 线列表 116.403322,39.920255;116.392651,39.914283;116.405433,39.910075
     * @return 缓冲区坐标
     */
    public static String getGeometry(double distance,String lineStr) {
        GeometryFactory geometryFactory = new GeometryFactory();
        //没有线坐标或者没有距离时直接返回
        if(StrUtil.isBlank(lineStr) || distance<1){
            return lineStr;
        }
        String[] lines = lineStr.split(";");
        Coordinate[] coordinates = new Coordinate[lines.length];
        for (int i = 0; i < lines.length; i++) {
            String[] lngLat = lines[i].split(",");
            Coordinate coordinate = new Coordinate(Double.parseDouble(lngLat[0]),Double.parseDouble(lngLat[1]));
            coordinates[i] = coordinate;
        }
        // 创建一条线
        LineString line = geometryFactory.createLineString(coordinates);

        // 缓冲区半径
        double bufferDistance = metersToDegrees(distance);
//        System.out.println(bufferDistance);
        //米 = 缓冲区距离（度） * 111,000 * cos(纬度 * π / 180)
//        System.out.println(bufferDistance);

        // 缓冲区参数
        BufferParameters bufferParameters = new BufferParameters();
        bufferParameters.setEndCapStyle(BufferParameters.CAP_SQUARE);
        bufferParameters.setJoinStyle(BufferParameters.JOIN_ROUND);
        // 设置四分之一段数，控制圆角的平滑程度
        bufferParameters.setQuadrantSegments(8);

        // 缓冲区操作
        BufferOp bufferOp = new BufferOp(line, bufferParameters);

        // 计算缓冲区
        Geometry bufferGeometry = bufferOp.getResultGeometry(bufferDistance);
        // 输出缓冲区的WKT表示
//        System.out.println(bufferGeometry.toText());
        return Arrays.stream(bufferGeometry.getCoordinates()).map(point->point.x+","+ point.y).collect(Collectors.joining(";"));
    }

    /**
     * 将米转换为经纬度上的角度变化（以度为单位）。
     * 这是一个简化的计算，没有考虑地球的椭球形状和具体的地理位置。
     *
     * @param meters 距离，单位：米
     * @return 角度变化，单位：度
     */
    public static double metersToDegrees(double meters) {
        // 将米转换为弧度
        double radians = meters / EARTH_RADIUS;
        // 将弧度转换为度
        return Math.toDegrees(radians);
    }

    /**
     * 判断是否在多边形区域内
     *
     * @param pointStr  要判断的点坐标
     * @param pointsStr 边界点列表，多个坐标分号分隔，经纬度逗号分隔
     * @return boolean
     */
    public static boolean isInPolygon(String pointsStr, String pointStr) {
        if (StrUtil.isBlank(pointStr) || StrUtil.isBlank(pointsStr) || !pointsStr.contains(",") || pointStr.contains("null") || pointsStr.contains("null")) {
            return false;
        }
        String[] p = pointStr.split(",");
        // 将要判断的横纵坐标组成一个点
        Point2D.Double point = new Point2D.Double(Double.parseDouble(p[0]), Double.parseDouble(p[1]));
        // 将区域各顶点的横纵坐标放到一个点集合里面
        List<Point2D.Double> polygon = Arrays.stream(pointsStr.split(";")).map(e -> {
            String[] poPoint = e.split(",");
            return new Point2D.Double(Double.parseDouble(poPoint[0]), Double.parseDouble(poPoint[1]));
        }).collect(Collectors.toList());
        return check(point, polygon);
    }

    public static java.awt.geom.GeneralPath getPolygon(String pointsStr) {
        List<Point2D.Double> polygon = Arrays.stream(pointsStr.split(";")).map(e -> {
            String[] poPoint = e.split(",");
            return new Point2D.Double(Double.parseDouble(poPoint[0]), Double.parseDouble(poPoint[1]));
        }).collect(Collectors.toList());
        return getPolygon(polygon);
    }

    public static java.awt.geom.GeneralPath getPolygon(List<Point2D.Double> polygon) {
        java.awt.geom.GeneralPath peneralPath = new java.awt.geom.GeneralPath();

        Point2D.Double first = polygon.get(0);
        // 通过移动到指定坐标（以双精度指定），将一个点添加到路径中
        peneralPath.moveTo(first.x, first.y);
        polygon.remove(0);
        for (Point2D.Double d : polygon) {
            // 通过绘制一条从当前坐标到新指定坐标（以双精度指定）的直线，将一个点添加到路径中。
            peneralPath.lineTo(d.x, d.y);
        }
        // 将几何多边形封闭
        peneralPath.lineTo(first.x, first.y);
        peneralPath.closePath();

        return peneralPath;
    }

    public static boolean check(String pointStr, java.awt.geom.GeneralPath peneralPath)
    {
        String[] p = pointStr.split(",");
        // 将要判断的横纵坐标组成一个点
        Point2D.Double point = new Point2D.Double(Double.parseDouble(p[0]), Double.parseDouble(p[1]));
        return peneralPath.contains(point);
    }

    /**
     * 一个点是否在多边形内
     *
     * @param point   要判断的点的横纵坐标
     * @param polygon 组成的顶点坐标集合
     * @return boolean
     */
    private static boolean check(Point2D.Double point, List<Point2D.Double> polygon) {
        java.awt.geom.GeneralPath peneralPath = new java.awt.geom.GeneralPath();

        Point2D.Double first = polygon.get(0);
        // 通过移动到指定坐标（以双精度指定），将一个点添加到路径中
        peneralPath.moveTo(first.x, first.y);
        polygon.remove(0);
        for (Point2D.Double d : polygon) {
            // 通过绘制一条从当前坐标到新指定坐标（以双精度指定）的直线，将一个点添加到路径中。
            peneralPath.lineTo(d.x, d.y);
        }
        // 将几何多边形封闭
        peneralPath.lineTo(first.x, first.y);
        peneralPath.closePath();
        // 测试指定的 Point2D 是否在 Shape 的边界内。
        return peneralPath.contains(point);
    }



    public static void main(String[] args) {
        String geometry = getGeometry(50,"117.984924376125,28.8307731718462;117.98492251,28.83072065;117.98489262,28.83042096;117.98480291,28.82994158;117.98460355,28.82914275;117.98437427,28.82830405;117.98411509,28.82735551;117.98394562,28.82675645;117.98387584,28.82651683;117.983826,28.82627715;117.98370641,28.8254681;117.98365659,28.82496861;117.98364667,28.82438907;117.98366668,28.82360958;117.98374652,28.82275997;117.98377647,28.82239015;117.98378645,28.82228021;117.98379644,28.82202037;117.98379645,28.82183051;117.98380645,28.82158066;117.98378653,28.82129093;117.98374667,28.82100126;117.9837068,28.8206916;117.98366693,28.82051185;117.98357721,28.82019235;117.98346755,28.8198729;117.9832881,28.81943375;117.98303884,28.81896482;117.98263006,28.81830649;117.98230103,28.81779782;117.98217141,28.81758835;117.98203183,28.81734893;117.98194209,28.81718931;117.98184239,28.81699973;117.98166293,28.81661054;117.9815732,28.81638097;117.98151338,28.81619128;117.98141369,28.81585181;117.98134391,28.81554224;117.9812841,28.81526262;117.98124424,28.81501292;117.98121435,28.81463328;117.98120442,28.81415366;117.98123437,28.81371389;117.98127429,28.81338401;117.98136407,28.81292409;117.98145385,28.81259407;117.98159349,28.81219396;117.98171317,28.8119338;117.98182288,28.81168366;117.98203232,28.81129334;117.98225174,28.81093296;117.98251103,28.81056248;117.98282019,28.81019185;117.98327893,28.80972085;117.98380746,28.80922966;117.98426619,28.80884859;117.98446563,28.80867813;117.98457533,28.80858787;117.98482463,28.8083673;117.98492876,28.80827735;117.98553265,28.80775566;117.98576201,28.80756512;117.98639024,28.80704364;117.9870085,28.80652218;117.98756693,28.80604087;117.98763382,28.8059796;117.98801566,28.80562984;117.98819516,28.80545942;117.98839459,28.80526897;117.98856411,28.80509859;117.98874361,28.80490819;117.98901285,28.80461759;117.98911257,28.80449738;117.98925217,28.80434707;117.98929821,28.80428927;117.98957128,28.80394641;117.98966103,28.80381623;117.98991033,28.80346574;117.99012971,28.8031653;117.99024938,28.80299506;117.9903491,28.80284487;117.99055852,28.8024845;117.99075796,28.80213416;117.99092749,28.80183386;117.99120671,28.80133338;117.99139618,28.80101304;117.99154577,28.8007328;117.99158566,28.80066273;117.9917851,28.80032237;117.99182499,28.8002523;117.9918948,28.80011219;117.99204439,28.799752;117.9923284,28.79894331;117.99235355,28.7988717;117.99251313,28.79830163;117.99269266,28.79762157;117.99271261,28.79754157;117.99285226,28.7967617;117.99292317,28.79621264;117.99296201,28.79591198;117.99298197,28.79568208;117.99300193,28.79542221;117.99302477,28.79452455;117.99303194,28.79424296;117.99303194,28.79420298;117.99303701,28.79325364;117.99304207,28.7923043;117.9930421,28.79191458;117.99305219,28.79045558;117.9930622,28.78998589;117.993066010005,28.7895473005135");
        System.out.println("缓冲区："+geometry);
        System.out.println("是否在缓冲区内："+isInPolygon(geometry,"118.046541,36.869478"));
    }

}
