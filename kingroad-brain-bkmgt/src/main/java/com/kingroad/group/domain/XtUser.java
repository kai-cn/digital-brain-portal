package com.kingroad.group.domain;

import com.kuiren.common.mybatis.util.GenerateUUID;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Id;
import javax.persistence.Table;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;



/**
 * 用户
 *
 * @author jiaokunpeng
 * @date 2021-11-14 12:39:51
 */
@ApiModel(value = "XtUser", description = "用户")
@Data
@AllArgsConstructor
@Table(name = "xt_user")
public class XtUser implements java.io.Serializable {

                    @Id
        @KeySql(genId = GenerateUUID.class)
            @ApiModelProperty(value = "员工编码")
    private String id;
                @ApiModelProperty(value = "所在区划id")
    private String regionId;
                @ApiModelProperty(value = "姓名")
    private String name;
                @ApiModelProperty(value = "昵称")
    private String nickName;
                @ApiModelProperty(value = "登录名")
    private String loginName;
                @ApiModelProperty(value = "登录密码")
    private String password;
                @ApiModelProperty(value = "姓名拼音")
    private String pingyinName;
                @ApiModelProperty(value = "头像(附件的Id)")
    private String headIcon;
                @ApiModelProperty(value = "籍贯")
    private String nativePlace;
                @ApiModelProperty(value = "民族(DICT)")
    private String national;
                @ApiModelProperty(value = "身份证")
    private String cardNum;
                @ApiModelProperty(value = "手机号码")
    private String mobileNum;
                @ApiModelProperty(value = "办公电话")
    private String officeTelNum;
                @ApiModelProperty(value = "工作邮箱")
    private String email;
                @ApiModelProperty(value = "微信号")
    private String weixin;
                @ApiModelProperty(value = "QQ号")
    private String qq;
                @ApiModelProperty(value = "工作地址")
    private String workAddress;
                @ApiModelProperty(value = "性别(DICT)")
    private String sex;
                @ApiModelProperty(value = "出生年月")
    private Date birthday;
                @ApiModelProperty(value = "逻辑删除")
    private Integer logicDelete;
                @ApiModelProperty(value = "个人介绍")
    private String descriptions;
                @ApiModelProperty(value = "注册方式(DICT)")
    private String registWay;
                @ApiModelProperty(value = "注册时间")
    private Date registTime;
                @ApiModelProperty(value = "注册设备")
    private String registDevice;
                @ApiModelProperty(value = "上次登录时间")
    private String lastLoginTime;
                @ApiModelProperty(value = "用户状态(DICT)")
    private String userState;
                @ApiModelProperty(value = "创建时间")
    private Date createTime;
                @ApiModelProperty(value = "创建人名称")
    private String createUser;
                @ApiModelProperty(value = "修改人时间")
    private Date updateTime;
                @ApiModelProperty(value = "修改人id")
    private String updateId;
                @ApiModelProperty(value = "修改人名称")
    private String updateUser;
                @ApiModelProperty(value = "创建人id")
    private String createId;
                @ApiModelProperty(value = "业务ID")
    private String systemId;
                @ApiModelProperty(value = "排序号")
    private Integer sortedNum;
                @ApiModelProperty(value = "AppToken")
    private String appToken;
                @ApiModelProperty(value = "所在机构ID")
    private String orgId;
                @ApiModelProperty(value = "上次登录设备")
    private String lastLoginDevice;
                @ApiModelProperty(value = "总积分")
    private Integer point;
                @ApiModelProperty(value = "战斗力")
    private String strength;
                @ApiModelProperty(value = "平台支付密码")
    private String plafPayPwd;
                @ApiModelProperty(value = "收入总金额")
    private Float totalIncome;
                @ApiModelProperty(value = "支出总金额")
    private Float totalOutcom;
                @ApiModelProperty(value = "是否同步到用户中心")
    private Integer hasSync;
                @ApiModelProperty(value = "工号")
    private String jobNum;
                @ApiModelProperty(value = "头像的图片路径")
    private String signPic;
                @ApiModelProperty(value = "主账号ID")
    private String mainAccountId;
                @ApiModelProperty(value = "微信openid")
    private String openId;
                @ApiModelProperty(value = "是否锁定")
    private String locking;
                @ApiModelProperty(value = "是否是外部人员（1：是，0：不是）")
    private String isOutUser;
                @ApiModelProperty(value = "人员类型id")
    private String userTypeId;
                @ApiModelProperty(value = "人员类型名称")
    private String userTypeName;
                @ApiModelProperty(value = "是否管理员1：是，0：否")
    private String isAdmin;
        public XtUser() {
    }

    public XtUser(String id) {
        this.id = id;
    }


    public boolean equals(Object obj) {
        if (obj instanceof XtUser) {
            XtUser xtUser = (XtUser) obj;
            if (id == null || xtUser.id == null){
                return false;
            }
            return (id.equals(xtUser.id));
        }
        return super.equals(obj);
    }

    public int hashCode() {
        if (id == null)
            return super.hashCode();
        else
            return id.hashCode();

    }

    public static class Fields {

        public static final String tableName = "xt_user";
        public static String PkName = "id";
        public static String PkColName = "id";

                    public static String idName = "id";
                    public static String regionIdName = "regionId";
                    public static String nameName = "name";
                    public static String nickNameName = "nickName";
                    public static String loginNameName = "loginName";
                    public static String passwordName = "password";
                    public static String pingyinNameName = "pingyinName";
                    public static String headIconName = "headIcon";
                    public static String nativePlaceName = "nativePlace";
                    public static String nationalName = "national";
                    public static String cardNumName = "cardNum";
                    public static String mobileNumName = "mobileNum";
                    public static String officeTelNumName = "officeTelNum";
                    public static String emailName = "email";
                    public static String weixinName = "weixin";
                    public static String qqName = "qq";
                    public static String workAddressName = "workAddress";
                    public static String sexName = "sex";
                    public static String birthdayName = "birthday";
                    public static String logicDeleteName = "logicDelete";
                    public static String descriptionsName = "descriptions";
                    public static String registWayName = "registWay";
                    public static String registTimeName = "registTime";
                    public static String registDeviceName = "registDevice";
                    public static String lastLoginTimeName = "lastLoginTime";
                    public static String userStateName = "userState";
                    public static String createTimeName = "createTime";
                    public static String createUserName = "createUser";
                    public static String updateTimeName = "updateTime";
                    public static String updateIdName = "updateId";
                    public static String updateUserName = "updateUser";
                    public static String createIdName = "createId";
                    public static String systemIdName = "systemId";
                    public static String sortedNumName = "sortedNum";
                    public static String appTokenName = "appToken";
                    public static String orgIdName = "orgId";
                    public static String lastLoginDeviceName = "lastLoginDevice";
                    public static String pointName = "point";
                    public static String strengthName = "strength";
                    public static String plafPayPwdName = "plafPayPwd";
                    public static String totalIncomeName = "totalIncome";
                    public static String totalOutcomName = "totalOutcom";
                    public static String hasSyncName = "hasSync";
                    public static String jobNumName = "jobNum";
                    public static String signPicName = "signPic";
                    public static String mainAccountIdName = "mainAccountId";
                    public static String openIdName = "openId";
                    public static String lockingName = "locking";
                    public static String isOutUserName = "isOutUser";
                    public static String userTypeIdName = "userTypeId";
                    public static String userTypeNameName = "userTypeName";
                    public static String isAdminName = "isAdmin";
        
        public static Map<String, String> propColsMap = new HashMap<String, String>() {
            {
                                    put(idName, "id");
                                    put(regionIdName, "region_id");
                                    put(nameName, "name");
                                    put(nickNameName, "nick_name");
                                    put(loginNameName, "login_name");
                                    put(passwordName, "password");
                                    put(pingyinNameName, "pingyin_name");
                                    put(headIconName, "head_icon");
                                    put(nativePlaceName, "native_place");
                                    put(nationalName, "national");
                                    put(cardNumName, "card_num");
                                    put(mobileNumName, "mobile_num");
                                    put(officeTelNumName, "office_tel_num");
                                    put(emailName, "email");
                                    put(weixinName, "weixin");
                                    put(qqName, "qq");
                                    put(workAddressName, "work_address");
                                    put(sexName, "sex");
                                    put(birthdayName, "birthday");
                                    put(logicDeleteName, "logic_delete");
                                    put(descriptionsName, "descriptions");
                                    put(registWayName, "regist_way");
                                    put(registTimeName, "regist_time");
                                    put(registDeviceName, "regist_device");
                                    put(lastLoginTimeName, "last_login_time");
                                    put(userStateName, "user_state");
                                    put(createTimeName, "create_time");
                                    put(createUserName, "create_user");
                                    put(updateTimeName, "update_time");
                                    put(updateIdName, "update_id");
                                    put(updateUserName, "update_user");
                                    put(createIdName, "create_id");
                                    put(systemIdName, "system_id");
                                    put(sortedNumName, "sorted_num");
                                    put(appTokenName, "app_token");
                                    put(orgIdName, "org_id");
                                    put(lastLoginDeviceName, "last_login_device");
                                    put(pointName, "point");
                                    put(strengthName, "strength");
                                    put(plafPayPwdName, "plaf_pay_pwd");
                                    put(totalIncomeName, "total_income");
                                    put(totalOutcomName, "total_outcom");
                                    put(hasSyncName, "has_sync");
                                    put(jobNumName, "job_num");
                                    put(signPicName, "sign_pic");
                                    put(mainAccountIdName, "main_account_id");
                                    put(openIdName, "open_id");
                                    put(lockingName, "locking");
                                    put(isOutUserName, "is_out_user");
                                    put(userTypeIdName, "user_type_id");
                                    put(userTypeNameName, "user_type_name");
                                    put(isAdminName, "is_admin");
                            }
        };

        public static String getColName(String fieldName) {
            return propColsMap.get(fieldName);
        }
    }

}
