package com.kingroad.brainui.utils;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.alibaba.fastjson.JSONObject;

public class DateTimeUtil {

	/**
	 * 将时间字符串转换成LocalDateTime对象
	 * @param strTime 时间字符串
	 * @param format 时间字符串的格式
	 * @return
	 */
	public static LocalDateTime getLocalDateTimeByStr(String strTime, String format) {
		DateTimeFormatter df = DateTimeFormatter.ofPattern(format);
		return LocalDateTime.parse(strTime, df);
	}

	/**
	 * 将LocalDateTime对象转换成时间字符串格式
	 * @param localDateTime
	 * @param format
	 * @return
	 */
	public static String getTimeStrByLocalDateTime(LocalDateTime localDateTime, String format) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
	    return localDateTime.format(formatter);
	}

	/**
	 * 根据初始时间判断对比时间数据
	 * @param initTime 初始时间
	 * @param time 对比时间
	 * @param compareFormat 对比的格式
	 * @param format 最后转换格式
	 * @return {'format' : 'HH:mm', 'dayEnum': '1'}
	 * 	dayEnum: 1(当天) 2(次日)
	 */
	public static JSONObject getTimeJsonData(String initTime, String time, String compareFormat, String format) {
		LocalDateTime initDate = getLocalDateTimeByStr(initTime, compareFormat);
		LocalDateTime timeDate = getLocalDateTimeByStr(time, compareFormat);
		JSONObject result = new JSONObject();
		result.put("format", getTimeStrByLocalDateTime(timeDate, format));
		result.put("dayEnum", Duration.between(initDate,timeDate).toDays() == 0 ? "1" : "2") ;
		return result;
	}
}
