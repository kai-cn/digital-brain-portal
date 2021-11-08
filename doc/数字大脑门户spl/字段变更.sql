
ALTER TABLE org_org ADD is_out_org VARCHAR(50) null default null comment '是否外部单位（1：外部单位，0：内部单位）';
ALTER TABLE org_org ADD jgfl VARCHAR(50) null default null comment '新机构业务类型(DICT)';
ALTER TABLE org_org ADD org_type VARCHAR(50) null default null comment '新机构组织类型(1：部门，0机构)';
ALTER TABLE org_org ADD org_level_code VARCHAR(500) null default null comment '机构层级序号';
ALTER TABLE oro_org ADD org_is_manager VARCHAR(50) null default null comment '是否管理单位，主要指是否是路段管理单位(1：是,0：否)';
ALTER TABLE org_org ADD org_is_authorized VARCHAR(50) null default null comment '是否授权机构 1：是0：否';
ALTER TABLE org_org ADD org_contact_name VARCHAR(50) null default null comment '系统联络人';
ALTER TABLE org_org ADD org_contact_phone VARCHAR(50) null default null comment '联系电话';
ALTER TABLE org_org ADD org_contact_qq VARCHAR(50) null default null comment '联系qq';
ALTER TABLE org_org ADD org_approve VARCHAR(50) null default null comment '人员审批权限（0：下级，1：本级及下级）';
ALTER TABLE org_org ADD update_time datetime null default null comment '编辑时间';
ALTER TABLE org_org ADD update_id VARCHAR(50) null default null comment '编辑人id';
ALTER TABLE org_org ADD update_user VARCHAR(50) null default null comment '编辑人名称';
ALTER TABLE org_org ADD create_id VARCHAR(50) null default null comment '新增人id';
ALTER TABLE org_org ADD leader_name VARCHAR(50) null default null comment '外部机构法人';
ALTER TABLE org_org ADD org_is_delete VARCHAR(50) null default null comment '是否删除（1：是，0：否）';
ALTER TABLE org_org ADD org_version int(11) null default null comment '版本号';
ALTER TABLE org_org ADD org_is_yh_autarky VARCHAR(50) null default null comment '是否养护自营单位';



ALTER TABLE xt_client ADD client_name VARCHAR(50) null default null comment '客户端名称';
ALTER TABLE xt_client ADD is_push VARCHAR(50) null default null comment '是否推送';
ALTER TABLE xt_client ADD is_empower VARCHAR(50) null default null comment '是否统一授权';
ALTER TABLE xt_client ADD push_url VARCHAR(50) null default null comment '推送地址';
ALTER TABLE xt_client ADD empower_url VARCHAR(50) null default null comment '统一授权地址';
ALTER TABLE xt_client ADD client_url VARCHAR(50) null default null comment '客户端地址';
ALTER TABLE xt_client ADD is_local VARCHAR(50) null default null comment '是否本机';
ALTER TABLE xt_client ADD status VARCHAR(50) null default null comment '是否启用';

ALTER TABLE xt_device_online ADD login_name VARCHAR(50) null default null comment '用户登录名';
ALTER TABLE xt_device_online ADD ip_url VARCHAR(50) null default null comment 'ip地址';
ALTER TABLE xt_device_online ADD type VARCHAR(50) null default null comment '在线状态';

ALTER TABLE xt_operate_log ADD IP_URL VARCHAR(50) null default null comment 'ip地址';


ALTER TABLE xt_user ADD update_time datetime null default null comment '编辑时间';
ALTER TABLE xt_user ADD update_id VARCHAR(50) null default null comment '编辑人id';
ALTER TABLE xt_user ADD update_user VARCHAR(50) null default null comment '编辑人名称';
ALTER TABLE xt_user ADD create_id VARCHAR(50) null default null comment '新增人id';
ALTER TABLE xt_user ADD is_out_user VARCHAR(50) null default null comment '是否是外部人员（1：是，0：不是）';
ALTER TABLE xt_user ADD user_type_id VARCHAR(50) null default null comment '人员类型id';
ALTER TABLE xt_user ADD user_type_name VARCHAR(50) null default null comment '人员类型名称';
ALTER TABLE xt_user ADD is_admin VARCHAR(50) null default null comment '是否管理员1：是，0：否';