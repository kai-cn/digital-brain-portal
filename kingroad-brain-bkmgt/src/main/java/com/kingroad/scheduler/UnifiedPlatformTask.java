package com.kingroad.scheduler;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.kingroad.api.IUnifiedPlatformApi;
import com.kingroad.constant.SyncConstants;
import com.kingroad.scheduler.service.IRequestService;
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
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * UnifiedPlatformTask Description: 同步统一管理平台数据
 *
 * @author Alec
 * @date 2023-02-20 14:44
 */
@Component
@Slf4j
public class UnifiedPlatformTask {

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

    @PostConstruct
    public void init() {
        syncIncreaseOrgData();
        syncIncreaseUserData();
    }

    @Scheduled(cron = "0 0/5 * * * ?")
    void syncIncreaseOrgData() {
        log.info("----------------开始同步机构增量数据------------");

        //redis取出版本号
        String innerOrgNum = redisUtils.get(SyncConstants.INTER_ORG);
        innerOrgNum = innerOrgNum==null ? "0" : innerOrgNum;
        String outerOrgNum = redisUtils.get(SyncConstants.EXTER_ORG);
        outerOrgNum = outerOrgNum==null ? "0" : outerOrgNum;
        //增量内部机构同步
        handleIncrementalOrgData(SyncConstants.INTER_ORG, innerOrgNum);
        //增量外部机构同步
        handleIncrementalOrgData(SyncConstants.EXTER_ORG, outerOrgNum);

        log.info("----------------机构增量数据同步完毕-------------");
    }

    @Scheduled(cron = "0 0/5 * * * ?")
    void syncIncreaseUserData() {
        log.info("----------------开始同步人员增量数据------------");

        //redis取出版本号
        String innerUserNum = redisUtils.get(SyncConstants.INTER_USER);
        innerUserNum = innerUserNum==null ? "0" : innerUserNum;
        String outerUserNum = redisUtils.get(SyncConstants.EXTER_USER);
        outerUserNum = outerUserNum==null ? "0" : outerUserNum;
        //增量内部人员同步
        handleIncrementalUserData(SyncConstants.INTER_USER, innerUserNum);
        //增量外部人员同步
        handleIncrementalUserData(SyncConstants.EXTER_USER, outerUserNum);

        log.info("----------------人员增量数据同步完毕-------------");
    }

    @Transactional(rollbackFor = Exception.class)
    void handleIncrementalOrgData(String syncTable, String syncNum){
        boolean isInnerOrg;
        isInnerOrg = SyncConstants.INTER_ORG.equals(syncTable);

        Map<String, Object> map = requestService.getSyncMap(syncTable,syncNum);
        Map<String,String> header = (Map)map.get("header");
        Map<String,Object> params = (Map)map.get("body");

        JSONObject resJson = unifiedPlatformApi.increBasicData(header, params);
        if(resJson != null){
            JSONArray array = resJson.getJSONArray("data");
            if(isInnerOrg){
                List<TOrg> resInnerOrgList = new ArrayList<>();
                List<String> curInnerIdList = orgService.findAll().stream().map(TOrg::getId).collect(Collectors.toList());
                if(CollectionUtil.isNotEmpty(array)){
                    resInnerOrgList = array.toJavaList(TOrg.class);
                }
                for (TOrg org : resInnerOrgList) {
                    String id = org.getId();
                    if(curInnerIdList.contains(id)){
                        orgService.update(org);
                    }else{
                        orgService.save(org);
                    }
                }
            }else{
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
        }
    }

    @Transactional(rollbackFor = Exception.class)
    void handleIncrementalUserData(String syncTable, String syncNum){
        boolean isInnerUser;
        isInnerUser = SyncConstants.INTER_USER.equals(syncTable);

        Map<String, Object> map = requestService.getSyncMap(syncTable,syncNum);
        Map<String,String> header = (Map)map.get("header");
        Map<String,Object> params = (Map)map.get("body");

        JSONObject resJson = unifiedPlatformApi.increBasicData(header, params);

        if(resJson != null){
            JSONArray array = resJson.getJSONArray("data");
            List<TUser> resInnerUserList = new ArrayList<>();
            if(CollectionUtil.isNotEmpty(array)){
                resInnerUserList = array.toJavaList(TUser.class);
            }

            List<String> curUserIds;
            if(isInnerUser){
                curUserIds = userService.findAll().stream().filter(e -> "0".equals(e.getIsOutUser())).map(TUser::getId).collect(Collectors.toList());
            }else{
                curUserIds = userService.findAll().stream().filter(e -> "1".equals(e.getIsOutUser())).map(TUser::getId).collect(Collectors.toList());
            }

            for (TUser user : resInnerUserList) {
                String id = user.getId();
                if(curUserIds.contains(id)){
                    String sql = jointSql(user);
                    userMapper.updateBySql(sql);
                }else{
                    userService.save(user);
                }
            }
        }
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