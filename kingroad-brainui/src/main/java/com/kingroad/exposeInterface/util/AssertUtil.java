package com.kingroad.exposeInterface.util;

import com.kuiren.exception.CustomFailureException;

import java.util.Arrays;
import java.util.Objects;

public class AssertUtil {

	/**
	 * 非空断言
	 * 
	 * @param obj
	 * @param errorMsg 空对象抛出的错误信息
	 */
	public static void notNull(Object obj, String errorMsg) {
		if (Objects.isNull(obj)) {
			throw new CustomFailureException(errorMsg);
		}
	}

	/**
	 * 空断言
	 * 
	 * @param obj
	 * @param errorMsg
	 */
	public static void isNull(Object obj, String errorMsg) {
		if (!Objects.isNull(obj)) {
			throw new CustomFailureException(errorMsg);
		}
	}

	/**
	 * 断言两个参数相等，否则抛出异常
	 * 
	 * @param obj
	 * @param errorMsg
	 */
	public static void isEquals(Object a, Object b, String errorMsg) {
		if (!Objects.equals(a, b)) {
			throw new CustomFailureException(errorMsg);
		}
	}

	/**
	 * 断言两个参数不相等，否则抛出异常
	 * 
	 * @param obj
	 * @param errorMsg
	 */
	public static void notEquals(Object a, Object b, String errorMsg) {
		if (Objects.equals(a, b)) {
			throw new CustomFailureException(errorMsg);
		}
	}

	/**
	 * 断言条件为true，如果条件为false抛出异常
	 * 
	 * @param obj
	 * @param errorMsg
	 */
	public static void isTrue(boolean condition, String errorMsg) {
		if (!condition) {
			throw new CustomFailureException(errorMsg);
		}
	}

	/**
	 * 断言条件为false，如果条件为true抛出异常
	 * 
	 * @param obj
	 * @param errorMsg
	 */
	public static void isFalse(boolean condition, String errorMsg) {
		if (condition) {
			throw new CustomFailureException(errorMsg);
		}
	}
	
	/**
	 * 断言arr中包含value，如果不包含则抛出异常
	 * @param value
	 * @param errorMsg
	 * @param arr
	 */
	public static void contains(String value, String errorMsg, String... arr) {
		if(arr == null || arr.length == 0 || !Arrays.asList(arr).contains(value)) {
			throw new CustomFailureException(errorMsg);
		}
	}

}
