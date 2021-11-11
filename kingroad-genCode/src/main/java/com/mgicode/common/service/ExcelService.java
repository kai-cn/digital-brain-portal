/**
 * 
 */
package com.mgicode.common.service;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 1992lcg@163.com
 * @Time 2017年9月6日
 * @description
 * 
 */
@Service
public interface ExcelService {



	void dealWbs(List<List<String>> list, Integer sheetNum);

	void dealList(List<List<String>> list);
}
