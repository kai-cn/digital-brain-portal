package com.kingroad.brainui.utils;

import java.util.HashMap;
import java.util.Stack;

/**
 * 字符串工具
 * 
 * @author Qiuchen
 * 2021年5月28日
 */
public class StringUtil {
	
	private static final HashMap<Character, Integer> numMap = new HashMap<>();
	
	static {
        numMap.put('零', 0);
        numMap.put('一', 1);
        numMap.put('二', 2);
        numMap.put('三', 3);
        numMap.put('四', 4);
        numMap.put('五', 5);
        numMap.put('六', 6);
        numMap.put('七', 7);
        numMap.put('八', 8);
        numMap.put('九', 9);
        numMap.put('十', 10);
        numMap.put('廿', 20);
        numMap.put('卅', 30);
        numMap.put('百', 100);
        numMap.put('千', 1000);
        numMap.put('万', 10000);
        numMap.put('亿', 100000000);
    }
	
	public static int transChineseNum(String str) {
		return transChineseNum(str, 0);
	}

	public static int transChineseNum(String str, int strStartIndex) {
		if(str == null || str.trim().length() == 0 || strStartIndex < 0) return 0;
		
		char[] charArray = str.toCharArray();
		int length = charArray.length;
		if(strStartIndex >= length) return 0;
		
		StringBuilder sb = new StringBuilder();
		for(; strStartIndex < length ; strStartIndex++) {
			boolean flag = true;
			char c = charArray[strStartIndex];
			if(numMap.get(c) != null || isNum(c, 0)) {
				sb.append(c);
				flag = false;
			}
			if(flag) {
				break;
			}
		}
		return chineseNumber2Int(sb.toString());
	}
	

	private static int chineseNumber2Int(String chineseNumber){
		if(isNum(chineseNumber, 0)) return Integer.valueOf(chineseNumber);
		if(chineseNumber == null || chineseNumber.trim().length() == 0) return 0;
		int result = 0;
        if ((result = transChineseNumYears(chineseNumber)) != -1) {
            return result;
        }
        result = 0;
 
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < chineseNumber.length(); i++) {
            int curNum = numMap.get(chineseNumber.charAt(i));
            if (s.isEmpty() || curNum < s.peek()) {
                s.push(curNum);
            } else {
                int temp = 0;
                while (!s.isEmpty() && s.peek() < curNum) {
                    temp += s.pop();
                }
                temp = (temp == 0 ? 1 : temp);
                s.push(temp * curNum);
            }
        }
        while (!s.isEmpty()) {
            result += s.pop();
        }
        return result;
		
	}
	
	private static int transChineseNumYears(String num) {
        for (char c : num.toCharArray()) {
            if (numMap.get(c) >= 10L) {
                return -1;
            }
        }
        int result = 0;
        long unit = 1;
        for (int i = num.length() - 1; i >= 0; i--) {
            result += numMap.get(num.charAt(i)) * unit;
            unit *= 10;
        }
 
        return result;
	}
	
	private static boolean isNum(char c, int min) {
		try {
			return Integer.valueOf(c) >= min;
		}catch(Exception e) {
			return false;
		}
	}
	
	private static boolean isNum(String str, int min) {
		try {
			return Integer.valueOf(str) >= min;
		}catch(Exception e) {
			return false;
		}
	}
}
