package com.kingroad.scheduler.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.api.IUnifiedPlatformApi;
import com.kingroad.constant.DeliveryConstants;
import com.kingroad.constant.SyncConstants;
import com.kingroad.scheduler.service.IRequestService;
import com.kingroad.scheduler.service.ISyncService;
import com.kuiren.org.domain.TExternalOrg;
import com.kuiren.org.domain.TOrg;
import com.kuiren.org.service.ExternalOrgService;
import com.kuiren.org.service.OrgService;
import com.kuiren.uums.domain.TUser;
import com.kuiren.uums.mapper.UserMapper;
import com.kuiren.uums.service.UserService;
import com.kuiren.uums.util.UserUtil;
import com.mgicode.frame.cache.redis.RedisUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class SyncServiceImpl implements ISyncService {

    @Resource
    private IRequestService requestService;

    @Resource
    private IUnifiedPlatformApi unifiedPlatformApi;

    @Autowired
    private RedisUtils redisUtils;

    @Autowired
    private OrgService orgService;

    @Autowired
    private ExternalOrgService externalOrgService;

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void innerOrgSync() {
        log.info("----------------开始全量同步内部机构数据-------------");

        Map<String, Object> map = requestService.getSyncMap(SyncConstants.INTER_ORG,"");
        Map<String,String> header = (Map) map.get("header");
        Map<String,Object> params = (Map) map.get("body");

        //发送请求
        JSONObject resJson = unifiedPlatformApi.fullBasicData(header, params);
        if(resJson!=null){
            //获取最新同步序号
            String syncNum = resJson.getString("syncNum");
            redisUtils.delete(SyncConstants.INTER_ORG);
            redisUtils.set(SyncConstants.INTER_ORG,syncNum);

            JSONArray array = resJson.getJSONArray("data");
            List<TOrg> resInnerOrgList = new ArrayList<>();
            List<String> curInnerIdList = orgService.findAll().stream().map(TOrg::getId).collect(Collectors.toList());
            if(CollectionUtil.isNotEmpty(array)){
                resInnerOrgList = array.toJavaList(TOrg.class);
            }
            for (TOrg inner : resInnerOrgList) {
                String id = inner.getId();
                if(curInnerIdList.contains(id)){
                    orgService.update(inner);
                }else{
                    orgService.save(inner);
                }
            }
        }
        log.info("----------------全量同步内部机构数据完成-------------");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void outerOrgSync() {
        log.info("----------------开始全量同步外部机构数据-------------");

        Map<String, Object> map = requestService.getSyncMap(SyncConstants.EXTER_ORG,"");
        Map<String,String> header = (Map) map.get("header");
        Map<String,Object> params = (Map) map.get("body");

        //发送请求
        JSONObject resJson = unifiedPlatformApi.fullBasicData(header, params);
        if(resJson!=null){
            //获取最新同步序号
            String syncNum = resJson.getString("syncNum");
            redisUtils.delete(SyncConstants.EXTER_ORG);
            redisUtils.set(SyncConstants.EXTER_ORG,syncNum);

            JSONArray array = resJson.getJSONArray("data");
            List<TExternalOrg> resOuterOrgList = new ArrayList<>();
            List<String> curOuterOrgIds = externalOrgService.findAll().stream().map(TExternalOrg::getId).collect(Collectors.toList());
            if(CollectionUtil.isNotEmpty(array)){
                resOuterOrgList = array.toJavaList(TExternalOrg.class);
            }
            for (TExternalOrg outer : resOuterOrgList) {
                String id = outer.getId();
                if(curOuterOrgIds.contains(id)){
                    externalOrgService.update(outer);
                }else{
                    externalOrgService.save(outer);
                }
            }
        }
        log.info("----------------全量同步外部机构数据完成-------------");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void innerUserSync() {
        log.info("----------------开始全量同步内部人员数据-------------");

        Map<String, Object> map = requestService.getSyncMap(SyncConstants.INTER_USER,"");
        Map<String,String> header = (Map) map.get("header");
        Map<String,Object> params = (Map) map.get("body");

        //发送请求
        JSONObject resJson = unifiedPlatformApi.fullBasicData(header, params);
        if(resJson != null){
            //获取最新同步序号
            String syncNum = resJson.getString("syncNum");
            redisUtils.delete(SyncConstants.INTER_USER);
            redisUtils.set(SyncConstants.INTER_USER, syncNum);

            JSONArray array = resJson.getJSONArray("data");
            List<TUser> resInnerUserList = new ArrayList<>();
            List<String> curInnerUserIds = userService.findAll().stream().filter(e -> "0".equals(e.getIsOutUser())).map(TUser::getId).collect(Collectors.toList());
            if(CollectionUtil.isNotEmpty(array)){
                resInnerUserList = array.toJavaList(TUser.class);
            }
            for (TUser user : resInnerUserList) {
                String id = user.getId();
                if(curInnerUserIds.contains(id)){
                    String sql = jointSql(user);
                    userMapper.updateBySql(sql);
                }else{
                    userService.save(user);
                }
            }
        }
        log.info("----------------全量同步内部人员数据完成-------------");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void outerUserSync() {
        log.info("----------------开始全量同步外部人员数据-------------");

        Map<String, Object> map = requestService.getSyncMap(SyncConstants.EXTER_USER,"");
        Map<String,String> header = (Map) map.get("header");
        Map<String,Object> params = (Map) map.get("body");

        //发送请求
        JSONObject resJson = unifiedPlatformApi.fullBasicData(header, params);
        if(resJson != null){
            //获取最新同步序号
            String syncNum = resJson.getString("syncNum");
            redisUtils.delete(SyncConstants.EXTER_USER);
            redisUtils.set(SyncConstants.EXTER_USER, syncNum);

            JSONArray array = resJson.getJSONArray("data");
            List<TUser> resOuterUserList = new ArrayList<>();
            List<String> curOuterUserIds = userService.findAll().stream().filter(e -> "1".equals(e.getIsOutUser())).map(TUser::getId).collect(Collectors.toList());
            if(CollectionUtil.isNotEmpty(array)){
                resOuterUserList = array.toJavaList(TUser.class);
            }
            for (TUser user : resOuterUserList) {
                String id = user.getId();
                if(curOuterUserIds.contains(id)){
                    String sql = jointSql(user);
                    userMapper.updateBySql(sql);
                }else{
                    userService.save(user);
                }
            }
        }
        log.info("----------------全量同步外部人员数据完成-------------");
    }

    @Override
    public void userDelivery(String syncType, TUser tUser, String oldPwd) {
        log.info("----------------开始下发人员数据-------------");
        boolean changePwd = DeliveryConstants.PWD_USER.equals(syncType);

        //获取token
        JSONObject tokenJson = unifiedPlatformApi.fetchToken(requestService.getTokenMap());
        String accessToken = null;
        if(tokenJson!=null){
            JSONObject data = tokenJson.getJSONObject("data");
            if(data != null){
                accessToken = data.getString("access_token");
            }
        }

        Map<String,String> header = new LinkedHashMap<>();
        header.put("access_token",accessToken);
        JSONObject params = new JSONObject();
        params.put("id",tUser.getId());
        params.put("operateId", tUser.getUpdateId());

        if(changePwd){
            //修改密码
            params.put("oldPassword",oldPwd);
            params.put("newPassword",tUser.getPassword());
        }else{
            //修改手机号
            params.put("mobileNum",tUser.getMobileNum());
        }

        JSONObject resJson = unifiedPlatformApi.deliveryUserData(header, syncType, params.toJSONString());
        if(resJson != null){
            if("200".equals(resJson.getString("code"))){
                log.info(resJson.getString("msg"));
            }else{
                log.info("人员修改失败");
            }
        }
        log.info("----------------人员数据下发完毕-------------");
    }

    /**
     * 拼接sql
     * @param user
     * @return
     */
    private String jointSql(TUser user){
        String password = StringUtils.isEmpty(user.getPassword())? "''":"'"+user.getPassword()+"'";
        String format = DateUtil.format(user.getBirthday(), "yyyy-MM-dd HH:mm:ss");
        String birthday = format==null ? null:"'"+format+"'";
        String orgId = user.getOrgId()==null? "''":"'"+user.getOrgId()+"'";
        String updateId = StringUtils.isEmpty(user.getUpdateId())? "''":"'"+user.getUpdateId()+"'";
        String cardNum = StringUtils.isEmpty(user.getCardNum())? "''":"'"+user.getCardNum()+"'";
        String userState = StringUtils.isEmpty(user.getUserState())? "''":"'"+user.getUserState()+"'";
        String loginName = StringUtils.isEmpty(user.getLoginName())? "''":"'"+user.getLoginName()+"'";
        String isOutUser = StringUtils.isEmpty(user.getIsOutUser())? "''":"'"+user.getIsOutUser()+"'";
        String email = StringUtils.isEmpty(user.getEmail())? "''":"'"+user.getEmail()+"'";
        Integer sortedNum = user.getSortedNum();
        String national = StringUtils.isEmpty(user.getNational())? "''":"'"+user.getNational()+"'";
        String qq = StringUtils.isEmpty(user.getQq())? "''":"'"+user.getQq()+"'";
        String jobNum = StringUtils.isEmpty(user.getJobNum())? "''":"'"+user.getJobNum()+"'";
        String sex = StringUtils.isEmpty(user.getSex())? "''":"'"+user.getSex()+"'";
        String locking = StringUtils.isEmpty(user.getLocking())? "''":"'"+user.getLocking()+"'";
        String updateUser = StringUtils.isEmpty(user.getUpdateUser())? "''":"'"+user.getUpdateUser()+"'";
        String format2 = DateUtil.format(user.getUpdateTime(), "yyyy-MM-dd HH:mm:ss");
        String updateTime = format2==null ? null:"'"+format2+"'";
        String isAdmin = StringUtils.isEmpty(user.getIsAdmin())? "''":"'"+user.getIsAdmin()+"'";
        String workAddress = StringUtils.isEmpty(user.getWorkAddress())? "''":"'"+user.getWorkAddress()+"'";
        String dutyId = StringUtils.isEmpty(user.getDutyId())? "''":"'"+user.getDutyId()+"'";
        String num = user.getMobileNum();
        num = num!=null && !StringUtils.isEmpty(num) ? UserUtil.encryptUser(num):null;
        String mobileNum = num==null? "''":"'"+num+"'";
        String format3 = DateUtil.format(user.getCreateTime(), "yyyy-MM-dd HH:mm:ss");
        String createTime = format3==null? null:"'"+format3+"'";
        String createId = StringUtils.isEmpty(user.getCreateId())? "''":"'"+user.getCreateId()+"'";
        String nativePlace = StringUtils.isEmpty(user.getNativePlace())? "''":"'"+user.getNativePlace()+"'";
        String createUser = StringUtils.isEmpty(user.getCreateUser())? "''":"'"+user.getCreateUser()+"'";
        String officeTelNum = StringUtils.isEmpty(user.getOfficeTelNum())? "''":"'"+user.getOfficeTelNum()+"'";

        return "update xt_user set "
                + "login_name=" + loginName + ",password=" + password
                + ",native_place=" + nativePlace + ",national=" + national + ",card_num=" + cardNum + ",mobile_num=" + mobileNum
                + ",office_tel_num=" + officeTelNum + ",email=" + email + ",qq=" + qq + ",work_address=" + workAddress
                + ",sex=" + sex + ",birthday=" + birthday
                + ",user_state=" + userState + ",create_time=" + createTime + ",create_user=" + createUser
                + ",update_time=" + updateTime + ",update_id=" + updateId + ",update_user=" + updateUser + ",create_id=" + createId
                + ",sorted_num=" + sortedNum + ",org_id=" + orgId
                + ",job_num=" + jobNum
                + ",locking=" + locking + ",is_out_user=" + isOutUser
                + ",is_admin=" + isAdmin + ",duty_id=" + dutyId
                + " where id = " + user.getId();
    }
}