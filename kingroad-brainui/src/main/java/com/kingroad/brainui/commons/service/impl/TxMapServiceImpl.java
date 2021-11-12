package com.kingroad.brainui.commons.service.impl;

import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alibaba.fastjson.JSONObject;

import com.kingroad.brainui.api.miniprogram.client.ITxMapService;
import com.kingroad.brainui.commons.service.IMapService;
import com.kingroad.brainui.utils.TxMapUtil;

@Service
public class TxMapServiceImpl implements IMapService {

	@Autowired
	private ITxMapService mapService;
	
	@Override
	public JSONObject getLines(String from, String fromTrack, String to) {
		TreeMap<String, String> param = new TreeMap<>();
		param.put("from", from);
		param.put("from_track", fromTrack);
		param.put("to", to);
		try {
			return mapService.getLngLat(from, fromTrack, to, TxMapUtil.getKey(), TxMapUtil.sig(param));
		} catch (Exception e) {
			return null;
		}
	}

	@Override
	public JSONObject getLines(String from, String to) {
		// TODO Auto-generated method stub
		return null;
	}

	
	
}
