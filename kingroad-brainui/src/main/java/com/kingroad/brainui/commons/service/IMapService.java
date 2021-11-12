package com.kingroad.brainui.commons.service;

import com.alibaba.fastjson.JSONObject;

public interface IMapService {

	JSONObject getLines(String from, String fromTrack, String to);
	
	JSONObject getLines(String from, String to);
}
