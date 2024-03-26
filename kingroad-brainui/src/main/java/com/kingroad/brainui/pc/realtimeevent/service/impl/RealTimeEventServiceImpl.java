package com.kingroad.brainui.pc.realtimeevent.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.brainui.constant.ElectromechanicalConstantPC;
import com.kingroad.brainui.pc.cacheentity.basics.ManageCenterOrgCache;
import com.kingroad.brainui.pc.permission.dto.PermissionDto;
import com.kingroad.brainui.pc.permission.service.PermissionService;
import com.kingroad.brainui.pc.realtimeevent.service.RealTimeEventService;
import com.kingroad.brainui.tool.cache.util.RedisCacheConvertUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author zzj
 * @className RealTimeEventServiceImpl
 * @description
 * @date 2023/9/18 15:48
 **/
@Service
public class RealTimeEventServiceImpl implements RealTimeEventService {

    @Resource
    private PermissionService permissionService;

    @Override
    public JSONObject getRealTimeEvent() {
        // db-roaddiagramdataaccess
        JSONObject json = RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT");
//        ManageCenterOrgCache
        JSONObject rtn = new JSONObject();

        PermissionDto permissionInfo = permissionService.getPermissionInfo();
        String orgLevel = permissionInfo.getOrgLevel();
        String orgCode = permissionInfo.getOrgCode();

        if(ElectromechanicalConstantPC.PERMISSION_GLZX.equals(orgLevel)) {
            Map<String, ManageCenterOrgCache> orgMap = RedisCacheConvertUtils.getCacheToMap(ManageCenterOrgCache.class);
            ManageCenterOrgCache mc = orgMap.get(orgCode);
            String orgName = mc.getOrgName();
            handlerPermission(json, rtn, "sealing", orgName);
            handlerPermission(json, rtn, "build", orgName);
            handlerPermission(json, rtn, "restriction", orgName);
            handlerPermission(json, rtn, "closeService", orgName);
            handlerPermission(json, rtn, "fault", orgName);
            handlerPermission(json, rtn, "accident", orgName);
        }
        else {
            rtn = json;
        }

        return rtn;
    }

    @Override
    public JSONObject getRealTimeEventDetail() {
        // db-roaddiagramdataaccess
        return RedisCacheConvertUtils.getCacheJsonObject("CACHE_REAL_TIME_EVENT_DETAIL");
    }

    private void handlerPermission(JSONObject json, JSONObject rtn, String name, String orgName) {
        JSONArray temp = json.getJSONArray(name);
        if(!temp.isEmpty())
        {
            List<JSONObject> list = new ArrayList<>();
            for (int i = 0; i < temp.size(); i++) {
                JSONObject js = temp.getJSONObject(i);
                String companyName = js.getString("companyName");
                if(orgName.equals(companyName))
                {
                    list.add(js);
                }
            }
            rtn.put(name,list);
            rtn.put(name + "Num", list.size());
        }
    }
}
