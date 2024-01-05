package com.kingroad.brainui.pc.bigscreen.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.dtflys.forest.annotation.BindingVar;
import com.kingroad.brainui.pc.bigscreen.client.PositionLocationDeviceClient;
import com.kingroad.brainui.pc.bigscreen.dto.PositionLocationDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.script.DigestUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @author zzj
 * @ClassName PositionLocationDeviceService
 * @Description
 * @Date 2023/8/24 10:48
 * @Version 1.0.0
 **/
@Slf4j
@Service
public class PositionLocationDeviceService {

    @Value("${sign.salt}")
    private String salt;

    @Value("${sign.nonceStr}")
    private String nonceStr;

    @Resource
    private PositionLocationDeviceClient positionLocationDeviceClient;

    /**
     * 签名
     *
     * @return
     */
    @BindingVar("sign")
    public String getSign() {
        System.out.println("sign:" + DigestUtils.sha1DigestAsHex(salt + nonceStr));
        return DigestUtils.sha1DigestAsHex(salt + nonceStr);
    }

    /**
     * 获取位置场景的设备数量统计数据
     */
    public JSONObject getPositionLocationDeviceNum(String tollCode) {
       JSONObject detail = positionLocationDeviceClient.getPositionLocationDeviceNum(tollCode);

       JSONObject json = new JSONObject();
       JSONArray array;
       JSONArray in = new JSONArray();
       JSONArray out = new JSONArray();
       if ("200".equals(detail.getString("status"))) {
           array = detail.getJSONArray("data");

           JSONObject position;
           String positionId;
           String positionLocationName;
           int etc = 0;
           for (int i = 0; i < array.size(); i++) {
               position = array.getJSONObject(i);
               positionId = position.getString("positionId");
               positionLocationName = position.getString("positionLocationName");
               if ("01".equals(positionId)) {
                   etc = Integer.parseInt(positionLocationName.substring(positionLocationName.length() - 3));
                   if (etc < 100) {
                       in.add(position);
                   } else if (etc > 100) {
                       out.add(position);
                   }
               } else {
                   json.put(positionLocationName, position);
               }
           }
           json.put("in", in);
           json.put("out", out);
       }
        return json;
    }

    /**
     * 分页获取所有设备详情数据
     */
    public JSONObject getDeviceDetail(int pageSize, int pageNum, PositionLocationDto positionLocation) {
        JSONObject json = JSONObject.parseObject(JSONObject.toJSONString(positionLocation));
        JSONObject detail = positionLocationDeviceClient.getDeviceDetail(pageSize, pageNum, json);
        JSONObject data = new JSONObject();
        if ("200".equals(detail.getString("status"))) {
            data = detail.getJSONObject("data");
        }
        return data;
    }

    public JSONArray getPieDiagramData(PositionLocationDto positionLocation) {
        JSONObject json = JSONObject.parseObject(JSONObject.toJSONString(positionLocation));
        JSONObject detail = positionLocationDeviceClient.getPieDiagramData(json);
        JSONArray data = new JSONArray();
        if ("200".equals(detail.getString("status"))) {
            data = detail.getJSONArray("data");
        }
        return data;
    }

}
