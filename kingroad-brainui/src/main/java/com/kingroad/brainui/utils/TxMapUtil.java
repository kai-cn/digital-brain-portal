package com.kingroad.brainui.utils;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.TreeMap;

public class TxMapUtil {
	
	private static final String url = "/ws/direction/v1/driving/";
	
	private static final String secketKey = "M9yNPgh8FLp33A0plztTK5sehD6gMqny";
	
	private static final String key = "UVUBZ-6AY3V-FEGP2-UJSJP-SBJAJ-UTBT6";
	
	private static final String publicStr = "-1,-1,-1,-1,0";
	
	public static String sig(TreeMap<String, String> param) throws NoSuchAlgorithmException, UnsupportedEncodingException {
		param.put("key", key);
		StringBuilder sb = new StringBuilder();
		sb.append(url).append("?");
		int size = param.size();
		String[] array = param.keySet().toArray(new String[size]);
		for(int i = 0 ; i < size ; i++) {
			String str = array[i];
			if (param.get(array[i]).trim().length() > 0) {
				sb.append(str).append("=").append(param.get(str).trim());
			}
			if (i < array.length - 1) {
				sb.append("&");
			}
		}
		sb.append(secketKey);
		return MD5Util.encryptHex(sb.toString()).toLowerCase();
	}
	
	public static String getKey() {
		return key;
	}
	
	public static String getTxLngLatString(String lng, String lat) {
		double[] arr = GPSUtil.gps84_To_Gcj02(Double.valueOf(lat), Double.valueOf(lng));
		return arr[0] + "," + arr[1];
	}
	
	public static String getTxFromTrack(List<List<String>> list) {
		StringBuffer sb = new StringBuffer();
		int i = 0;
		for (List<String> entry : list) {
			sb.append(getTxLngLatString(entry.get(0), entry.get(1))).append(",").append(publicStr);
			if(i < list.size()) {
				sb.append(";");
			}
		}
		return sb.toString();
	}
	
	public static Double[] createLatLon(List<Double> list){
		Double[] arr = new Double[list.size()];
		arr[0] = list.get(0);
		arr[1] = list.get(1);
		for (int i = 2; i < arr.length; i++) {
            arr[i] = arr[i - 2] + list.get(i) / 1000000;
        }
		for(int i = 0 ; i < arr.length / 2 ; i++) {
			double lon = arr[(i * 2) + 1];
            double lat = arr[i * 2];
            double[] gps = GPSUtil.gcj02_To_Gps84(lat, lon);
            arr[(i * 2) + 1] = gps[1];
            arr[i * 2] = gps[0];
		}
		return arr;
	}
}
