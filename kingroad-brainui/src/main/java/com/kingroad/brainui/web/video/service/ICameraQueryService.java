package com.kingroad.brainui.web.video.service;

import java.util.List;

import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import com.kingroad.brainui.web.video.dto.CameraResultDto;

public interface ICameraQueryService {
	
	/**
	 * 单个获取
	 * 
	 * @param longitude
	 * @param latitude
	 * @return
	 */
	public List<CameraResultDto> get(String longitude, String latitude);
	
	/**
	 * 单个获取
	 * 
	 * @param longitude
	 * @param latitude
	 * @param limit
	 * @return
	 */
	public List<CameraResultDto> get(String longitude, String latitude, String limit);

	/**
	 * 批量获取
	 * 
	 * @param lonlats
	 * @return
	 */
	public List<CameraResultDto> batch(List<LngLatDto> lonlats);

	/**
	 * 批量获取
	 * 
	 * @param lonlats
	 * @return
	 */
	public List<CameraResultDto> batch(List<LngLatDto> lonlats, String limit);

	/**
	 * 获取最近一条在线的摄像头设备
	 * @param cameraResultList
	 * @param list
	 * @return
	 */
	List<CameraResultDto> getCameraResult(List<CameraResultDto> cameraResultList, List<LngLatDto> list);

}
