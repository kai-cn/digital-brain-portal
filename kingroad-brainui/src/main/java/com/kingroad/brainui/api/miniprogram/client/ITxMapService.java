package com.kingroad.brainui.api.miniprogram.client;

import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.Get;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.Query;

public interface ITxMapService {

	@Get("${txmapUrl}")
	@Headers({ "Connection:close"})
	public JSONObject getLngLat(@Query("from") String from, @Query("to") String to, @Query("key") String key, @Query("sig") String sig);
	@Headers({ "Connection:close"})
	@Get("${txmapUrl}")
	public JSONObject getLngLat(@Query("from") String from, @Query("from_track") String fromTrack, @Query("to") String to, @Query("key") String key, @Query("sig") String sig);
	
}
