/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 50731
 Source Host           : localhost:3306
 Source Schema         : lowcode01

 Target Server Type    : MySQL
 Target Server Version : 50731
 File Encoding         : 65001

 Date: 12/10/2020 16:27:35
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for account_info
-- ----------------------------
DROP TABLE IF EXISTS `account_info`;
CREATE TABLE `account_info`  (
  `id` bigint(20) NOT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `user_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `secret` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `public_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` int(11) DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `update_time` datetime(0) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for block_tx_info
-- ----------------------------
DROP TABLE IF EXISTS `block_tx_info`;
CREATE TABLE `block_tx_info`  (
  `id` bigint(20) NOT NULL,
  `rec_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `chain_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `block_hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `block_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `ret_val` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `src_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `nonce` bigint(20) DEFAULT NULL,
  `dest_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `gas_price` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `gas_limit` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `gas_used` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `amount` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `memos` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contract_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `method` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `method_params` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `sharding_flag` int(11) DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `update_time` datetime(0) DEFAULT NULL,
  `seq` bigint(20) DEFAULT NULL,
  `sum` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of block_tx_info
-- ----------------------------
INSERT INTO `block_tx_info` VALUES (1221327757129023488, '1221327590116032512', '008ac91d-d0d9-4d82-916e-9a61e85f243d', 'eth', '0x0f61033e7b77ed5b51c34217d4860fc946b711654f7ce78e4df7af5db8f9d411', '617188', '0x90f920388498da57f994e6d698a4f5c367f234c0e952571a1142169475b83da5', 'CONSENSUS', NULL, '0x5d8c773055adb77e277b009b513323ab092d004c', 639, '0x5d8c773055adb77e277b009b513323ab092d004c', '22000000000', '4300000', '0.000000000000027392', '0', 'eddsdfwddss1211', NULL, NULL, NULL, 0, NULL, NULL, 1, 1);
INSERT INTO `block_tx_info` VALUES (1221343243870928896, '1221343086651637760', 'e5f3fa32-433c-432b-bdc7-373801466337', 'eth', '0xd5c8c7dd6745a0f7293b48f76411a2b7efc868409b55de85cb6ac74429a2b49b', '617469', '0xdaaa489bcf15da060275b340da0e2a909a0827ea884177b7921050b90cf11498', 'CONSENSUS', NULL, '0x5d8c773055adb77e277b009b513323ab092d004c', 640, '0x5d8c773055adb77e277b009b513323ab092d004c', '22000000000', '4300000', '0.000000000000027392', '0', 'eddsdfwddss1211', NULL, NULL, NULL, 0, NULL, NULL, 1, 1);
INSERT INTO `block_tx_info` VALUES (1221344187564163072, '1221344122640531456', '4c33ddca-833f-4b54-9072-c1e1d93b9f24', 'eth', '0x3d5bf6d1c10ad6e7351166c306a87206ccf727231fea531025b3c86d0ff4eafa', '617493', '0x49faf64b25bf291ca783d662c226f8ac6845f3a9fe58351f2f673c15d2e7d200', 'CONSENSUS', NULL, '0x5d8c773055adb77e277b009b513323ab092d004c', 641, '0x5d8c773055adb77e277b009b513323ab092d004c', '22000000000', '4300000', '0.000000000000027392', '0', 'eddsdfwddss1211', NULL, NULL, NULL, 0, NULL, NULL, 1, 1);
INSERT INTO `block_tx_info` VALUES (1221344286847533056, '1221344222225891328', '661a7ce8-f789-4a6e-ae5a-68188eb39333', 'eth', '0xcb3272682e17aace60bd96dbd1e36fd9e68160c4b1b4ea9cc758d0eae57d3d52', '617496', '0xc77acaaff5beb136741f7db8c8e6366c25f8d7715aa26d7ab146dd00979c2255', 'CONSENSUS', NULL, '0x5d8c773055adb77e277b009b513323ab092d004c', 642, '0x5d8c773055adb77e277b009b513323ab092d004c', '22000000000', '4300000', '0.000000000000027392', '0', 'eddsdfwddss1211', NULL, NULL, NULL, 0, NULL, NULL, 1, 1);

-- ----------------------------
-- Table structure for contract_info
-- ----------------------------
DROP TABLE IF EXISTS `contract_info`;
CREATE TABLE `contract_info`  (
  `id` bigint(20) NOT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `full_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `md5` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `abi` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `bin` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `method_id_name_map_str` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contract_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `compile_result` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `compile_exception` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `update_time` datetime(0) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for data_attribute
-- ----------------------------
DROP TABLE IF EXISTS `data_attribute`;
CREATE TABLE `data_attribute`  (
  `attribute_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `entity_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `attribute_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `type` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `length` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `is_null` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `is_pk` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `default_value` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`attribute_id`) USING BTREE,
  INDEX `FK_Reference_3`(`entity_id`) USING BTREE,
  CONSTRAINT `data_attribute_ibfk_1` FOREIGN KEY (`entity_id`) REFERENCES `data_entity` (`entity_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for data_entity
-- ----------------------------
DROP TABLE IF EXISTS `data_entity`;
CREATE TABLE `data_entity`  (
  `entity_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `source_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `entity_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `is_physical` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` datetime(0) DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`entity_id`) USING BTREE,
  INDEX `FK_Reference_2`(`source_id`) USING BTREE,
  CONSTRAINT `data_entity_ibfk_1` FOREIGN KEY (`source_id`) REFERENCES `data_source` (`source_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for data_relation
-- ----------------------------
DROP TABLE IF EXISTS `data_relation`;
CREATE TABLE `data_relation`  (
  `relation_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `entity_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `entity_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `r_entity_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `r_entity_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `attribute_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `attribute_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `r_attribute_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `r_attribute_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`relation_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for data_source
-- ----------------------------
DROP TABLE IF EXISTS `data_source`;
CREATE TABLE `data_source`  (
  `source_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `catalog_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `source_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `database_type` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `database_name` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `version` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `IP` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `port` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `account` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `password` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` datetime(0) DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`source_id`) USING BTREE,
  INDEX `FK_Reference_1`(`catalog_id`) USING BTREE,
  CONSTRAINT `data_source_ibfk_1` FOREIGN KEY (`catalog_id`) REFERENCES `data_source_catalog` (`catalog_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for data_source_catalog
-- ----------------------------
DROP TABLE IF EXISTS `data_source_catalog`;
CREATE TABLE `data_source_catalog`  (
  `catalog_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `catalog_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `catalog_parent_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `remark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`catalog_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for flow_approval
-- ----------------------------
DROP TABLE IF EXISTS `flow_approval`;
CREATE TABLE `flow_approval`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `operate_time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `result` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of flow_approval
-- ----------------------------
INSERT INTO `flow_approval` VALUES (6, 'admin', '2020-03-14 21:25:40', 'agree', NULL, '313411612409417f85bea15eafcd70f6', '52d23754b08a426fa8ea8f1e2778e354', '', NULL);

-- ----------------------------
-- Table structure for flow_borrow
-- ----------------------------
DROP TABLE IF EXISTS `flow_borrow`;
CREATE TABLE `flow_borrow`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `amount` double DEFAULT NULL,
  `operate_time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `repayment_date` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of flow_borrow
-- ----------------------------
INSERT INTO `flow_borrow` VALUES (1, '系统管理员', '122', 12, '2020-02-29', NULL, '313411612409417f85bea15eafcd70f6', '');
INSERT INTO `flow_borrow` VALUES (2, 'admin', '', 2222, '2020-07-22 14:19:27', NULL, '2d6fbebfbfb341dd9654059fd8f943e5', '');

-- ----------------------------
-- Table structure for ledger_info
-- ----------------------------
DROP TABLE IF EXISTS `ledger_info`;
CREATE TABLE `ledger_info`  (
  `id` bigint(20) NOT NULL,
  `rec_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `tx_info_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `src_user_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `amount` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `dest_user_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `memos` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` int(11) DEFAULT NULL,
  `create_time` date DEFAULT NULL,
  `update_time` date DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for msg_attention
-- ----------------------------
DROP TABLE IF EXISTS `msg_attention`;
CREATE TABLE `msg_attention`  (
  `ID` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `CITY` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `COMMON_TYPE_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `COUNTRY` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `CREATE_USER` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `ICON_PATH` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `LANGUAGE` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `NICK_NAME` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `PARENT_OPENID` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `PROVINCE` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SCENCE_ID` int(11) DEFAULT NULL,
  `SEX` int(11) DEFAULT NULL,
  `SUBSCRIBE` int(11) DEFAULT NULL,
  `WECHAT_NUM` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `PHONE` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '手机号',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of msg_attention
-- ----------------------------
INSERT INTO `msg_attention` VALUES ('o7FMV1BwDGE5wyggVsA8G9Ogz-tc', '江门', '2f94a6819d4c47599674fcfbb988aa28', '中国', '2020-08-06 11:01:32', NULL, 'http://thirdwx.qlogo.cn/mmopen/QicByJlKGicDZ0UYCicTzQw981RvVUubRqXPmLsPAwHogaQwpl2Je4VEm8nLuYcSKMGHOo7ibxja81U2WSMucrGNEGAibaGuCR4d2/132', 'zh_CN', '\\enjoy🍉', NULL, '广东', NULL, 1, NULL, 'wxd6b5d58fd410d7fc', NULL);
INSERT INTO `msg_attention` VALUES ('o7FMV1FP1Ojz1L6e_jjzlUA3kqag', '南昌', '2f94a6819d4c47599674fcfbb988aa28', '中国', '2020-05-12 09:14:22', NULL, 'http://thirdwx.qlogo.cn/mmopen/t7qf201tSeuTibYql0oxpGGkppaGzPqQia3hjT1fsgUz9vx1Xhtib9fvrpRZk7FKg8ibeicqdbXRNWMs0iaia9MTlfeOA/132', 'zh_CN', '清秋梦', NULL, '江西', NULL, 1, NULL, 'wxd6b5d58fd410d7fc', NULL);
INSERT INTO `msg_attention` VALUES ('o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '南昌', '2f94a6819d4c47599674fcfbb988aa28', '中国', '2020-08-28 15:17:45', NULL, 'http://thirdwx.qlogo.cn/mmopen/vi_32/DYAIOgq83epU0zLoia2o1Yt3fQojsaqW60ibOYibkqXJuKxkQ7nRicE0piboqMuI2GYgSDoibTcy9AAa0YHZyPwX2h5w/132', 'zh_CN', '向之礼', NULL, '江西', 16, 1, NULL, 'wxd6b5d58fd410d7fc', NULL);
INSERT INTO `msg_attention` VALUES ('oQjsa49_2wZ26CTKRgsbuqF1wdEo', 'Nanchang', '7aa2f7c8d17f40d6b4144012ccdbf030', 'China', '2020-04-30 08:36:59', NULL, 'https://wx.qlogo.cn/mmopen/vi_32/DYAIOgq83eoHibcTjtJ60NFbFQAUG4bCl5Fk9giaAUXmYBfsuiaobAV60sY0NaF6XLIicazzl5zQ74EJzhlbDuFtNQ/132', NULL, '向之礼', NULL, 'Jiangxi', NULL, 1, NULL, 'wxdbc55143266e6950', NULL);
INSERT INTO `msg_attention` VALUES ('ww0ab729640fbaad0dWuXiangWen', NULL, '6e06b53d2539425595196578e74e116d', NULL, '2020-05-13 10:00:16', NULL, 'http://wework.qpic.cn/bizmail/5ByfgzXgZBbErqMPXWV3RvOxOeGIaPU3Hy3Qp9b4ibF2umM4gRC8icicw/0', 'cn', '吴相文', NULL, NULL, NULL, 1, NULL, 'ww0ab729640fbaad0d', '15179133068');

-- ----------------------------
-- Table structure for msg_messages
-- ----------------------------
DROP TABLE IF EXISTS `msg_messages`;
CREATE TABLE `msg_messages`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '消息主键',
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '发送用户ID',
  `contents` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '消息内容',
  `send_time` datetime(0) DEFAULT NULL COMMENT '发送时间',
  `type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '消息类型(DICT)',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `system_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '来源系统Id',
  `topic_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '主体ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '消息表（站内信）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for msg_messages_format
-- ----------------------------
DROP TABLE IF EXISTS `msg_messages_format`;
CREATE TABLE `msg_messages_format`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `CODE` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `CREATE_USER` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `FORMAT_CONTENT` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `MESSAGE_TYPE` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SORTED_NUM` int(11) DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for msg_messages_record
-- ----------------------------
DROP TABLE IF EXISTS `msg_messages_record`;
CREATE TABLE `msg_messages_record`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `account` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '接收账号',
  `check_code` varchar(1800) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '验证码',
  `send_time` datetime(0) DEFAULT NULL COMMENT '发送时间',
  `state` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '发送状态(DICT)',
  `type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '发送方式(DICT)',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `send_account` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '发送帐号',
  `message_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型(DICT)',
  `title` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '消息标题',
  `system_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '来源系统Id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '消息发送记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for msg_recv_messages
-- ----------------------------
DROP TABLE IF EXISTS `msg_recv_messages`;
CREATE TABLE `msg_recv_messages`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `message_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '站内信ID',
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '接收人ID',
  `read_time` datetime(0) DEFAULT NULL COMMENT '阅读时间',
  `state` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '阅读状态(DICT)',
  `logical_delete` int(11) DEFAULT NULL COMMENT '逻辑删除',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `msg_recv_messages_message_id_m`(`message_id`) USING BTREE,
  CONSTRAINT `msg_recv_messages_ibfk_1` FOREIGN KEY (`message_id`) REFERENCES `msg_messages` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `msg_recv_messages_ibfk_2` FOREIGN KEY (`message_id`) REFERENCES `msg_messages` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '接收消息（站内信）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for msg_wechat_menu
-- ----------------------------
DROP TABLE IF EXISTS `msg_wechat_menu`;
CREATE TABLE `msg_wechat_menu`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `APP_ID` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `BUT_KEY` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `BUZ_TYPE` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `COMMON_TYPE_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CONTENTS` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `CREATE_USER` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `NAME` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `PATH` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `PID` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SCOPES` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SERVICE_METHOD` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SORTED_NUM` int(11) DEFAULT NULL,
  `STATE` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `TYPE` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `mini_app_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '要跳转的小程序的appid',
  `page_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '要跳转的小程序的pagepath',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of msg_wechat_menu
-- ----------------------------
INSERT INTO `msg_wechat_menu` VALUES ('35a7463511b546af93a418d14346ee61', 'ww0ab729640fbaad0d', '202005134000003', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '6e06b53d2539425595196578e74e116d', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=ww0ab729640fbaad0d&redirect_uri=http%3A%2F%2Frdweixin.jxdevelop.com%2FauthServlet%3FcommonTypeCode%3Dqyweixin2020token&response_type=code&scope=snsapi_base&state=qyweixin2020token;1;http%3A%2F%2Frdweixin.jxdevelop.com%2Fwechat%2Fwechat-detail.do%3FcommonTypeCode%3Dqyweixin2020token#wechat_redirect', '2020-05-12 09:56:29', '40288193535929d2015359784df70006', '跳本系统', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=ww0ab729640fbaad0d&redirect_uri=http%3A%2F%2Frdweixin.jxdevelop.com%2FauthServlet%3FcommonTypeCode%3Dqyweixin2020token&response_type=code&scope=snsapi_base&state=qyweixin2020token;1;http%3A%2F%2Frdweixin.jxdevelop.com%2Fwechat%2Fwechat-detail.do%3FcommonTypeCode%3Dqyweixin2020token#wechat_redirect', '4b50a19a395849d0bfdc38f002445d6b', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('4b50a19a395849d0bfdc38f002445d6b', 'ww0ab729640fbaad0d', '202005133000001', 'WECHATMENUBUZTYPE_REPLY_TEXT', '6e06b53d2539425595196578e74e116d', '', '2020-05-12 09:56:11', '40288193535929d2015359784df70006', '授权相关', NULL, NULL, NULL, 'wechatMenuReplyText.reply', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_CLICKTEXT', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('8b0c5216237b4277ae3259b299fbb85b', 'wxd6b5d58fd410d7fc', '202004121000010', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '2f94a6819d4c47599674fcfbb988aa28', 'http://rdweixin.jxdevelop.com/wechat/wechat-authUrl.do', '2020-04-30 08:51:51', '40288193535929d2015359784df70006', '生成链接', 'http://rdweixin.jxdevelop.com/wechat/wechat-authUrl.do', 'd2712ab4db524b9d9c1ae04a935eb5d5', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('962fd4243cc344dd939a6075aa2b14e0', 'wxd6b5d58fd410d7fc', '202004121000001', 'WECHATMENUBUZTYPE_REPLY_TEXT', '2f94a6819d4c47599674fcfbb988aa28', '您好，请输入你想咨询的问题：\r\na  售前问题\r\nb  售后问题\r\nc  其他问题', '2020-04-30 08:48:56', '40288193535929d2015359784df70006', '自动回复', NULL, NULL, NULL, 'wechatMenuReplyText.reply', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_CLICKTEXT', NULL, NULL);
INSERT INTO `msg_wechat_menu` VALUES ('a07d76594a3447aa92ce6df0ba9c5cf2', 'ww0ab729640fbaad0d', '202005134000008', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '6e06b53d2539425595196578e74e116d', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=ww0ab729640fbaad0d&redirect_uri=http%3A%2F%2Frdweixin.jxdevelop.com%2FauthServlet%3FcommonTypeCode%3Dqyweixin2020token&response_type=code&scope=snsapi_base&state=qyweixin2020token;1;https%3A%2F%2Foa.jxfxkj.com%2Fwui%2Findex.html%3Flogintype%3D1%26_key%3D3r6nk2#wechat_redirect', '2020-05-13 08:51:48', '40288193535929d2015359784df70006', '跳转OA3', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=ww0ab729640fbaad0d&redirect_uri=http%3A%2F%2Frdweixin.jxdevelop.com%2FauthServlet%3FcommonTypeCode%3Dqyweixin2020token&response_type=code&scope=snsapi_base&state=qyweixin2020token;1;https%3A%2F%2Foa.jxfxkj.com%2Fwui%2Findex.html%3Flogintype%3D1%26_key%3D3r6nk2#wechat_redirect', '4b50a19a395849d0bfdc38f002445d6b', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('b0575ed3958548e582ea7358708ec6cd', 'wxd6b5d58fd410d7fc', '202008218000001', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '2f94a6819d4c47599674fcfbb988aa28', 'http://rdweixin.jxdevelop.com/workflow/flow/dailyTask/taskList', '2020-08-05 14:26:37', '40288193535929d2015359784df70006', '待办任务', 'http://rdweixin.jxdevelop.com/workflow/flow/dailyTask/taskList', 'd2712ab4db524b9d9c1ae04a935eb5d5', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('b8be8759353c46bc869ff1b7386d78e5', 'ww0ab729640fbaad0d', '202005134000001', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '6e06b53d2539425595196578e74e116d', 'http://rdweixin.jxdevelop.com/wechat/wechat-authUrl.do', '2020-05-13 08:51:08', '40288193535929d2015359784df70006', '授权链接', 'http://rdweixin.jxdevelop.com/wechat/wechat-authUrl.do', '4b50a19a395849d0bfdc38f002445d6b', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('bfc7972c0309480097882b8f00e88d62', 'wxd6b5d58fd410d7fc', '202008239000001', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '2f94a6819d4c47599674fcfbb988aa28', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=wxd6b5d58fd410d7fc&redirect_uri=http://rdweixin.jxdevelop.com/authServlet?commonTypeCode=fxkj2017token&response_type=code&scope=snsapi_userinfo&state=fxkj2017token;1;http://rdweixin.jxdevelop.com/wechat/xtGather/toDealList#wechat_redirect', '2020-04-30 08:50:26', '40288193535929d2015359784df70006', '采集任务', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=wxd6b5d58fd410d7fc&redirect_uri=http://rdweixin.jxdevelop.com/authServlet?commonTypeCode=fxkj2017token&response_type=code&scope=snsapi_userinfo&state=fxkj2017token;1;http://rdweixin.jxdevelop.com/wechat/xtGather/toDealList#wechat_redirect', 'd2712ab4db524b9d9c1ae04a935eb5d5', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('c4da98796d0046f1b5762b7f68e13c10', 'wxd6b5d58fd410d7fc', '202005134000002', 'WECHATMENUBUZTYPE_REDIRECT_PAGE', '2f94a6819d4c47599674fcfbb988aa28', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=wxd6b5d58fd410d7fc&redirect_uri=http://rdweixin.jxdevelop.com/authServlet?commonTypeCode=fxkj2017token&response_type=code&scope=snsapi_userinfo&state=fxkj2017token;1;http%3A%2F%2Frdweixin.jxdevelop.com%2Fwechat%2Fwechat-detail.do#wechat_redirect', '2020-04-30 08:51:32', '40288193535929d2015359784df70006', '跳本系统', 'https://open.weixin.qq.com/connect/oauth2/authorize?appid=wxd6b5d58fd410d7fc&redirect_uri=http://rdweixin.jxdevelop.com/authServlet?commonTypeCode=fxkj2017token&response_type=code&scope=snsapi_userinfo&state=fxkj2017token;1;http%3A%2F%2Frdweixin.jxdevelop.com%2Fwechat%2Fwechat-detail.do#wechat_redirect', 'd2712ab4db524b9d9c1ae04a935eb5d5', NULL, '', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_WXVIEW', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('cddc466fb6e743059af1c5c5f6f7389a', 'ww0ab729640fbaad0d', '202005129000001', 'WECHATMENUBUZTYPE_REPLY_TEXT', '6e06b53d2539425595196578e74e116d', '您好，请输入你想咨询的问题： a 售前问题 b 售后问题 c 其他问题', '2020-05-08 15:25:34', '40288193535929d2015359784df70006', '自动回复', NULL, NULL, NULL, 'wechatMenuReplyText.reply', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_CLICKTEXT', '', '');
INSERT INTO `msg_wechat_menu` VALUES ('d2712ab4db524b9d9c1ae04a935eb5d5', 'wxd6b5d58fd410d7fc', '202004121000002', 'WECHATMENUBUZTYPE_REPLY_TEXT', '2f94a6819d4c47599674fcfbb988aa28', '', '2020-04-30 08:49:59', '40288193535929d2015359784df70006', '授权相关', NULL, NULL, NULL, 'wechatMenuReplyText.reply', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_CLICKTEXT', NULL, NULL);
INSERT INTO `msg_wechat_menu` VALUES ('da3b4ebfe29841df959f4cb27d11cb7f', 'wxd6b5d58fd410d7fc', '202004121000013', 'WECHATMENUBUZTYPE_REDIRECT_MINI', '2f94a6819d4c47599674fcfbb988aa28', 'http://mp.weixin.qq.com', '2020-04-30 08:52:10', '40288193535929d2015359784df70006', '小程序', 'http://mp.weixin.qq.com', NULL, NULL, 'http://mp.weixin.qq.com', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_MINIPROGRAM', 'wxdbc55143266e6950', 'pages/index/index');
INSERT INTO `msg_wechat_menu` VALUES ('e1252fb5f5e04d8ab0f69b4ab4081b87', 'wxd6b5d58fd410d7fc', '202004121000015', 'WECHATMENUBUZTYPE_REPLY_QRCODE', '2f94a6819d4c47599674fcfbb988aa28', 'fxkj_ewm', '2020-04-30 15:43:15', '40288193535929d2015359784df70006', '体验版ewm', NULL, 'd2712ab4db524b9d9c1ae04a935eb5d5', NULL, 'wechatMenuReplyQRCode.reply', NULL, 'WECHATMENUSTATE_VALID', 'WECHATMENUTYPE_CLICKTEXT', '', '');

-- ----------------------------
-- Table structure for ns_news
-- ----------------------------
DROP TABLE IF EXISTS `ns_news`;
CREATE TABLE `ns_news`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `title` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '标题',
  `litte_title` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '小标题',
  `common_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用类型ID',
  `type` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类(DICT)',
  `contents` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '内容',
  `iconpath` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '图片路径',
  `hit` int(11) DEFAULT NULL COMMENT '点击数',
  `toped` int(11) DEFAULT NULL COMMENT '是否置顶',
  `state` int(11) DEFAULT NULL COMMENT '状态（DICT)',
  `sources` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '来源',
  `writer` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '作者名',
  `public_time` datetime(0) DEFAULT NULL COMMENT '发表时间',
  `key_words` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '关键字',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `display` int(11) DEFAULT 0 COMMENT '是否显示',
  `file_path` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件路径',
  `file_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件ID(AttachID)',
  `retain_1` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保留1',
  `retain_2` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保留2',
  `retain_3` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保留3',
  `retain_4` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保留4',
  `retain_5` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保留5',
  `retain_6` int(11) DEFAULT NULL COMMENT '保留6',
  `retain_7` int(11) DEFAULT NULL COMMENT '保留7',
  `retain_8` int(11) DEFAULT NULL COMMENT '保留8',
  `retain_9` int(11) DEFAULT NULL COMMENT '保留9',
  `retain_10` int(11) DEFAULT NULL COMMENT '保留10',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '新闻' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ns_news
-- ----------------------------
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36a20c8400ab', '食品生产许可分类目录', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:44:01', '许可，分类，目录', '2017-04-04 09:44:01', 'superadmin', 17, 1, NULL, '5e4c83c55af3083e015b36a1dd1700aa', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36a4ba8100ae', '食品生产许可管理办法', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:46:57', '许可，管理，办法', '2017-04-04 09:46:57', 'superadmin', 18, 1, NULL, '5e4c83c55af3083e015b36a4ae1600ad', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36a5d20b00b0', '食品安全法', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:48:08', '安全法', '2017-04-04 09:48:08', 'superadmin', 19, 1, NULL, '5e4c83c55af3083e015b36a5a4ab00af', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36a896d600b2', '食品生产许可审查通则', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:51:10', '审查通则', '2017-04-04 09:51:10', 'superadmin', 20, 1, NULL, '5e4c83c55af3083e015b36a8592000b1', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36aa852300b5', '现场核查首末次会议签到表', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:53:16', '首末次会议，签到', '2017-04-04 09:53:16', 'superadmin', 21, 1, NULL, '5e4c83c55af3083e015b36aa7b3e00b4', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36ab503e00b7', '食品、食品添加剂现场核查评分记录表', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:54:08', '核查，评分，记录表', '2017-04-04 09:54:08', 'superadmin', 22, 1, NULL, '5e4c83c55af3083e015b36ab43cf00b6', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36abe97a00b9', '食品、食品添加剂生产许可现场核查报告', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:54:47', '现场核查，报告', '2017-04-04 09:54:47', 'superadmin', 23, 1, NULL, '5e4c83c55af3083e015b36abe0eb00b8', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36ac891000bb', '食品、食品添加剂生产许可核查材料清单', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 09:55:28', '核查，材料清单', '2017-04-04 09:55:28', 'superadmin', 32, 1, '附件：4.食品、食品添加剂生产许可核查材料清单.docx', '5e4c83c55af3083e015b36b9c81000c4', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36b1634300be', 'GB2761-2011 食品中真菌毒素限量', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 10:00:46', '2761，真菌毒素', '2017-04-04 10:00:46', 'superadmin', 30, 1, '', '5e4c83c55af3083e015b36b158ff00bd', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36b42e1500c0', 'GB 2762-2012 食品中污染物限量', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 10:03:49', '2762，污染物', '2017-04-04 10:03:49', 'superadmin', 29, 1, '', '5e4c83c55af3083e015b36b426d200bf', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `ns_news` VALUES ('5e4c83c55af3083e015b36bcfa4000c9', 'GB2760-2014 食品添加剂使用标准', NULL, 'comm_standard', 'NEWSTYPE_TYPE1', NULL, NULL, 0, NULL, 1, NULL, NULL, '2017-04-04 10:13:26', '2760，添加剂', '2017-04-04 10:13:26', 'superadmin', 34, 1, NULL, '5e4c83c55af3083e015b36bce29100c8', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for org_duty
-- ----------------------------
DROP TABLE IF EXISTS `org_duty`;
CREATE TABLE `org_duty`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `descrption` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '描述',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '职务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of org_duty
-- ----------------------------
INSERT INTO `org_duty` VALUES ('402882e4581f9e7601581fbe4c400001', '专家', '专家', NULL, NULL, NULL);
INSERT INTO `org_duty` VALUES ('efcb52155d99613c015dabc2275a00f2', '系统管理员', '下发任务', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for org_org
-- ----------------------------
DROP TABLE IF EXISTS `org_org`;
CREATE TABLE `org_org`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '机构编码',
  `name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构名称',
  `short_name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构简称',
  `english_name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构英文名称',
  `pingyin` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构全拼名称',
  `short_pingyin` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构简拼名称',
  `multi_org_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '多机构类型(DICT)',
  `organization_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构组织类型(DICT)',
  `buz_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构业务类型(DICT)',
  `address` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构所在地点',
  `virtualed` int(11) DEFAULT NULL COMMENT '是否虑机构',
  `level_code` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构层级编码',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `principal` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '第一负责人',
  `parent_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '父机构ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '机构' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of org_org
-- ----------------------------
INSERT INTO `org_org` VALUES ('001', '江西省食品评审中心', '11', NULL, 'jiangxishengshipinpingshenzhongxin', NULL, 'INSTITUTIONS_LANYUAN', 'ORGANIZATION_EXPERT', 'BUSINESS_NONE', '36', 0, NULL, NULL, NULL, NULL, '管理员', '');
INSERT INTO `org_org` VALUES ('002', '外部专家组', '', NULL, 'waibuzhuanjiazu', NULL, 'INSTITUTIONS_LANYUAN', '', '', '36', 0, NULL, NULL, NULL, NULL, '', '001');
INSERT INTO `org_org` VALUES ('020110020', '江西锦路科技开发有限公司', '江西锦路科技开发有限公司', NULL, NULL, NULL, 'INSTITUTIONS_GAOSU', NULL, 'BUSINESS_NONE', NULL, 0, '1', '2020-05-18 15:17:18', 'wuxw', 180, NULL, '020000002');
INSERT INTO `org_org` VALUES ('360100', '南昌市食药监', NULL, NULL, 'nanchangshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3601', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360102', '东湖区食药监', NULL, NULL, 'donghuqushiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '360102', 0, NULL, NULL, NULL, NULL, NULL, '360100');
INSERT INTO `org_org` VALUES ('360103', '西湖区食药监', NULL, NULL, 'xihuqushiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '360103', 0, NULL, NULL, NULL, NULL, NULL, '360100');
INSERT INTO `org_org` VALUES ('360200', '景德镇市食药监', NULL, NULL, 'jingdezhenshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3602', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360300', '萍乡市食药监', NULL, NULL, 'pingxiangshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3603', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360400', '九江市食药监', NULL, NULL, 'jiujiangshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3604', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360482', '共青城市食药监', NULL, NULL, 'gongqingchengshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '360431', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360500', '新余市食药监', NULL, NULL, 'xinyushishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3605', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360600', '鹰潭市食药监', NULL, NULL, 'yingtanshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3606', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360700', '赣州市食药监', NULL, NULL, 'ganzhoushishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3607', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360781', '瑞金市食药监', NULL, NULL, 'ruijinshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '360781', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360800', '吉安市食药监', NULL, NULL, 'jianshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3608', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360829', '安福县食药监', NULL, NULL, 'anfuxianshiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '360829', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360900', '宜春市食药监', NULL, NULL, 'yichunshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3609', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('360981', '丰城市食药监', NULL, NULL, 'fengchengshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '360981', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('361000', '抚州市食药监', NULL, NULL, 'fuzhoushishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3610', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('361021', '南城县食药监', NULL, NULL, 'nanchengxianshiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '361021', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('361100', '上饶市食药监', NULL, NULL, 'shangraoshishiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '3611', 0, NULL, NULL, NULL, NULL, NULL, '001');
INSERT INTO `org_org` VALUES ('361128', '鄱阳县食药监', NULL, NULL, 'poyangxianshiyaojian', NULL, 'INSTITUTIONS_LANYUAN', NULL, NULL, '361128', 0, NULL, NULL, NULL, NULL, NULL, '001');

-- ----------------------------
-- Table structure for org_position
-- ----------------------------
DROP TABLE IF EXISTS `org_position`;
CREATE TABLE `org_position`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `org_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构编码Id',
  `descrption` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '描述',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `pos_lib` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '岗位库（DICT)',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `org_position_org_id_org_org_id`(`org_id`) USING BTREE,
  CONSTRAINT `org_position_ibfk_1` FOREIGN KEY (`org_id`) REFERENCES `org_org` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `org_position_ibfk_2` FOREIGN KEY (`org_id`) REFERENCES `org_org` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '岗位' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of org_position
-- ----------------------------
INSERT INTO `org_position` VALUES ('3bd08248cb074a81bf1860a188877ca8', '020110020', '管理层', NULL, NULL, 'POSITIONLIB_LEADER');
INSERT INTO `org_position` VALUES ('4028818a7037788901703778fbf20001', '001', 'dddddd', NULL, NULL, 'POSITIONLIB_CTO');
INSERT INTO `org_position` VALUES ('4028818a703778890170377ab4e60002', '001', 'dddd', NULL, NULL, 'POSITIONLIB_PM');
INSERT INTO `org_position` VALUES ('4028818a7037788901703781c3900003', '001', '777', NULL, NULL, 'POSITIONLIB_PM');

-- ----------------------------
-- Table structure for org_position_user
-- ----------------------------
DROP TABLE IF EXISTS `org_position_user`;
CREATE TABLE `org_position_user`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `position_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '岗位Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `org_position_user_position_id_`(`position_id`) USING BTREE,
  CONSTRAINT `org_position_user_ibfk_1` FOREIGN KEY (`position_id`) REFERENCES `org_position` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `org_position_user_ibfk_2` FOREIGN KEY (`position_id`) REFERENCES `org_position` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '岗位-用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of org_position_user
-- ----------------------------
INSERT INTO `org_position_user` VALUES ('8e192e6cb54c4bab859cd27f04a6c9ff', '3bd08248cb074a81bf1860a188877ca8', '2020-08-05 10:46:46', NULL, '402882e8586293a0015862b2eadf000d');
INSERT INTO `org_position_user` VALUES ('ba0de47f640b411abb1598939458f255', '3bd08248cb074a81bf1860a188877ca8', '2020-08-05 10:46:46', NULL, 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `org_position_user` VALUES ('d866ae8a71784234ae1600a095299ee1', '3bd08248cb074a81bf1860a188877ca8', '2020-08-05 10:46:46', NULL, '4028861a581f2eec01581f432c290002');

-- ----------------------------
-- Table structure for org_role_duty
-- ----------------------------
DROP TABLE IF EXISTS `org_role_duty`;
CREATE TABLE `org_role_duty`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `duty_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '职务Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色_ 职务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of org_role_duty
-- ----------------------------
INSERT INTO `org_role_duty` VALUES ('365bc9a2eb2c417ea3ee3eb63617195b', '402882e4581f9e7601581fbe4c400001', '2020-08-24 16:58:06', NULL, '002');

-- ----------------------------
-- Table structure for org_role_org
-- ----------------------------
DROP TABLE IF EXISTS `org_role_org`;
CREATE TABLE `org_role_org`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色ID',
  `org_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '机构Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `org_role_org_org_id_org_org_id`(`org_id`) USING BTREE,
  CONSTRAINT `org_role_org_ibfk_1` FOREIGN KEY (`org_id`) REFERENCES `org_org` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色_ 机构' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for org_role_position
-- ----------------------------
DROP TABLE IF EXISTS `org_role_position`;
CREATE TABLE `org_role_position`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `position_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '岗位Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `org_role_position_position_id_`(`position_id`) USING BTREE,
  CONSTRAINT `org_role_position_ibfk_1` FOREIGN KEY (`position_id`) REFERENCES `org_position` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `org_role_position_ibfk_2` FOREIGN KEY (`position_id`) REFERENCES `org_position` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色_ 岗位' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for org_role_position_lib
-- ----------------------------
DROP TABLE IF EXISTS `org_role_position_lib`;
CREATE TABLE `org_role_position_lib`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色ID',
  `pos_lib` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '岗位库（DICT)',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色-岗位库' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for org_user_duty
-- ----------------------------
DROP TABLE IF EXISTS `org_user_duty`;
CREATE TABLE `org_user_duty`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编号',
  `duty_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '职务编码',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户-职务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `BLOB_DATA` blob,
  PRIMARY KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) USING BTREE,
  INDEX `SCHED_NAME`(`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) USING BTREE,
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) REFERENCES `qrtz_triggers` (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `CALENDAR_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `CALENDAR` blob NOT NULL,
  PRIMARY KEY (`SCHED_NAME`, `CALENDAR_NAME`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `CRON_EXPRESSION` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TIME_ZONE_ID` varchar(80) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) USING BTREE,
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) REFERENCES `qrtz_triggers` (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------
INSERT INTO `qrtz_cron_triggers` VALUES ('TestScheduler1', '2c9198326f3fe41d016f3ff7091a0002', 'DEFAULT', '*/5 * * * * ?', 'Asia/Shanghai');
INSERT INTO `qrtz_cron_triggers` VALUES ('TestScheduler1', '4028818a6f424f4d016f426c0a5a0001', 'DEFAULT', '*/5 * * * * ?', 'Asia/Shanghai');
INSERT INTO `qrtz_cron_triggers` VALUES ('TestScheduler1', '402881ea6fd4d72e016fd4f551f70002', 'DEFAULT', '0 */1 * * * ?', 'Asia/Shanghai');
INSERT INTO `qrtz_cron_triggers` VALUES ('TestScheduler2', 'test', 'DEFAULT', '*/5 * * * * ?', 'Asia/Shanghai');

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `ENTRY_ID` varchar(95) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `INSTANCE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `FIRED_TIME` bigint(20) NOT NULL,
  `SCHED_TIME` bigint(20) NOT NULL,
  `PRIORITY` int(11) NOT NULL,
  `STATE` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `JOB_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `JOB_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `IS_NONCONCURRENT` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `REQUESTS_RECOVERY` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`SCHED_NAME`, `ENTRY_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------
INSERT INTO `qrtz_fired_triggers` VALUES ('TestScheduler2', 'LAPTOP-Q8IH6I0815982545822431598254581878', 'test', 'DEFAULT', 'LAPTOP-Q8IH6I081598254582243', 1598254655095, 1598254660000, 5, 'ACQUIRED', NULL, NULL, '0', '0');

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `JOB_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `JOB_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `DESCRIPTION` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `JOB_CLASS_NAME` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `IS_DURABLE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `IS_NONCONCURRENT` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `IS_UPDATE_DATA` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `REQUESTS_RECOVERY` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `JOB_DATA` blob,
  PRIMARY KEY (`SCHED_NAME`, `JOB_NAME`, `JOB_GROUP`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------
INSERT INTO `qrtz_job_details` VALUES ('TestScheduler1', '2c9198326f3fe41d016f3ff7091a0002', 'DEFAULT', NULL, 'com.lanyuan.quartz.DyncJob', '0', '0', '0', '0', 0xACED0005737200156F72672E71756172747A2E4A6F62446174614D61709FB083E8BFA9B0CB020000787200266F72672E71756172747A2E7574696C732E537472696E674B65794469727479466C61674D61708208E8C3FBC55D280200015A0013616C6C6F77735472616E7369656E74446174617872001D6F72672E71756172747A2E7574696C732E4469727479466C61674D617013E62EAD28760ACE0200025A000564697274794C00036D617074000F4C6A6176612F7574696C2F4D61703B787001737200116A6176612E7574696C2E486173684D61700507DAC1C31660D103000246000A6C6F6164466163746F724900097468726573686F6C6478703F4000000000000C770800000010000000047400017374001361624461746150756C6C6572536572766963657400046E616D657400203263393139383332366633666534316430313666336666373039316130303032740006706172616D73737200136A6176612E7574696C2E41727261794C6973747881D21D99C7619D03000149000473697A6578700000000177040000000173720026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E544461746150756C6C6572F1454CA055D548A502000E4C000B62697A5461626C654465667400124C6A6176612F6C616E672F537472696E673B4C000C62697A5461626C654E616D6571007E000F4C000A636F6E6E436F6E6669677400284C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F54436F6E6E436F6E6669673B4C000A63726561746554696D657400104C6A6176612F7574696C2F446174653B4C000A6372656174655573657271007E000F4C000863726F6E4578707271007E000F4C00096461746150617273657400274C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F544461746150617273653B4C0002696471007E000F4C00046E616D6571007E000F4C000770756C6C53716C71007E000F4C000870756C6C5479706571007E000F4C0009736F727465644E756D7400134C6A6176612F6C616E672F496E74656765723B4C0005737461746571007E00134C000B76616C43726F6E4578707271007E000F78720026636F6D2E6B756972656E2E636F6D6D6F6E2E68696265726E6174652E42617365456E74697479EE3CDBDA7E42EC480200024C0008706172616D4D617071007E00034C000774656D704D617071007E000378707371007E00053F4000000000000077080000001000000000787371007E00053F40000000000000770800000010000000007874000074000A666F6F645F636865636B737200346F72672E68696265726E6174652E70726F78792E706F6A6F2E6A61766173736973742E53657269616C697A61626C6550726F7879E09037B34A3C73880200084C000F636F6D706F6E656E744964547970657400224C6F72672F68696265726E6174652F747970652F436F6D706F73697465547970653B4C00186765744964656E7469666965724D6574686F64436C6173737400114C6A6176612F6C616E672F436C6173733B4C00176765744964656E7469666965724D6574686F644E616D6571007E000F5B000A696E74657266616365737400125B4C6A6176612F6C616E672F436C6173733B4C000F70657273697374656E74436C61737371007E001C4C00187365744964656E7469666965724D6574686F64436C61737371007E001C4C00177365744964656E7469666965724D6574686F644E616D6571007E000F5B00197365744964656E7469666965724D6574686F64506172616D7371007E001D7872002D6F72672E68696265726E6174652E70726F78792E416273747261637453657269616C697A61626C6550726F78793A8DEBD01102EB860200034C000A656E746974794E616D6571007E000F4C000269647400164C6A6176612F696F2F53657269616C697A61626C653B4C0008726561644F6E6C797400134C6A6176612F6C616E672F426F6F6C65616E3B7870740026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54436F6E6E436F6E6669677400203430323838616233366632336264393830313666323366313136343930303032737200116A6176612E6C616E672E426F6F6C65616ECD207280D59CFAEE0200015A000576616C75657870007076720026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54436F6E6E436F6E666967F5F56D5FFB21369A02000C4C000961646D696E4E616D6571007E000F4C000861646D696E50776471007E000F4C0008636F6E6E5479706571007E000F4C0007636F6E6E55726C71007E000F4C000A63726561746554696D6571007E00114C000A6372656174655573657271007E000F4C000664624E616D6571007E000F4C0005646250776471007E000F4C0002696471007E000F4C00046E616D6571007E000F4C0009736F727465644E756D71007E00134C000A7461626C65537061636571007E000F7871007E00147400056765744964757200125B4C6A6176612E6C616E672E436C6173733BAB16D7AECBCD5A99020000787000000001767200226F72672E68696265726E6174652E70726F78792E48696265726E61746550726F7879517E3626971BBE22020000787071007E002771007E002774000573657449647571007E002900000001767200106A6176612E6C616E672E537472696E67A0F0A4387A3BB3420200007870737200126A6176612E73716C2E54696D657374616D702618D5C80153BF650200014900056E616E6F737872000E6A6176612E7574696C2E44617465686A81014B597419030000787077080000016F3FF70940780000000074000561646D696E74000D2A2F35202A202A202A202A203F7371007E001A740025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E5444617461506172736574000764622D6C69737471007E00257076720025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54446174615061727365F87C7F2323E51F1502000B4C000A6175746F43726561746571007E00134C000A63726561746554696D6571007E00114C000A6372656174655573657271007E000F4C000B6465736372697074696F6E71007E000F4C0002696471007E000F4C000669735361766571007E00134C00046E616D6571007E000F4C00087061727365436C7A71007E000F4C000A70617273655368656C6C71007E000F4C0009736F727465644E756D71007E00134C00077570636861696E7400294C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F54446174615570636861696E3B7871007E001471007E00287571007E00290000000171007E002C71007E003B71007E003B71007E002D7571007E00290000000171007E003071007E000A740015E9A39FE59381E6A380E6B58BE8A1A8E68B89E58F9674001673656C656374202A2066726F6D2066745F636865636B74000D50554C4C545950455F43524F4E70737200116A6176612E6C616E672E496E746567657212E2A0A4F781873802000149000576616C7565787200106A6176612E6C616E672E4E756D62657286AC951D0B94E08B0200007870FFFFFFFE740003777777787400016D74000470756C6C7800);
INSERT INTO `qrtz_job_details` VALUES ('TestScheduler1', '4028818a6f424f4d016f426c0a5a0001', 'DEFAULT', NULL, 'com.lanyuan.quartz.DyncJob', '0', '0', '0', '0', 0xACED0005737200156F72672E71756172747A2E4A6F62446174614D61709FB083E8BFA9B0CB020000787200266F72672E71756172747A2E7574696C732E537472696E674B65794469727479466C61674D61708208E8C3FBC55D280200015A0013616C6C6F77735472616E7369656E74446174617872001D6F72672E71756172747A2E7574696C732E4469727479466C61674D617013E62EAD28760ACE0200025A000564697274794C00036D617074000F4C6A6176612F7574696C2F4D61703B787001737200116A6176612E7574696C2E486173684D61700507DAC1C31660D103000246000A6C6F6164466163746F724900097468726573686F6C6478703F4000000000000C7708000000100000000474000173740012616244624D6F6E69746F72536572766963657400046E616D657400203430323838313861366634323466346430313666343236633061356130303031740006706172616D73737200136A6176612E7574696C2E41727261794C6973747881D21D99C7619D03000149000473697A6578700000000177040000000173720025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E5444624D6F6E69746F72DC515B061371030802000E4C000B62697A5461626C654465667400124C6A6176612F6C616E672F537472696E673B4C000C62697A5461626C654E616D6571007E000F4C000A636F6E6E436F6E6669677400284C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F54436F6E6E436F6E6669673B4C000E6372656174655461626C6553716C71007E000F4C000A63726561746554696D657400104C6A6176612F7574696C2F446174653B4C001063726561746554726967676C6553716C71007E000F4C000A6372656174655573657271007E000F4C000863726F6E4578707271007E000F4C00096461746150617273657400274C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F544461746150617273653B4C0002696471007E000F4C000A6D6F6E69746F7253716C71007E000F4C00046E616D6571007E000F4C0009736F727465644E756D7400134C6A6176612F6C616E672F496E74656765723B4C0005737461746571007E001378720026636F6D2E6B756972656E2E636F6D6D6F6E2E68696265726E6174652E42617365456E74697479EE3CDBDA7E42EC480200024C0008706172616D4D617071007E00034C000774656D704D617071007E000378707371007E00053F4000000000000077080000001000000000787371007E00053F400000000000007708000000100000000078740000740008636865636B616263737200346F72672E68696265726E6174652E70726F78792E706F6A6F2E6A61766173736973742E53657269616C697A61626C6550726F7879E09037B34A3C73880200084C000F636F6D706F6E656E744964547970657400224C6F72672F68696265726E6174652F747970652F436F6D706F73697465547970653B4C00186765744964656E7469666965724D6574686F64436C6173737400114C6A6176612F6C616E672F436C6173733B4C00176765744964656E7469666965724D6574686F644E616D6571007E000F5B000A696E74657266616365737400125B4C6A6176612F6C616E672F436C6173733B4C000F70657273697374656E74436C61737371007E001C4C00187365744964656E7469666965724D6574686F64436C61737371007E001C4C00177365744964656E7469666965724D6574686F644E616D6571007E000F5B00197365744964656E7469666965724D6574686F64506172616D7371007E001D7872002D6F72672E68696265726E6174652E70726F78792E416273747261637453657269616C697A61626C6550726F78793A8DEBD01102EB860200034C000A656E746974794E616D6571007E000F4C000269647400164C6A6176612F696F2F53657269616C697A61626C653B4C0008726561644F6E6C797400134C6A6176612F6C616E672F426F6F6C65616E3B7870740026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54436F6E6E436F6E6669677400203430323838616233366632336264393830313666323366313136343930303032737200116A6176612E6C616E672E426F6F6C65616ECD207280D59CFAEE0200015A000576616C75657870007076720026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54436F6E6E436F6E666967F5F56D5FFB21369A02000C4C000961646D696E4E616D6571007E000F4C000861646D696E50776471007E000F4C0008636F6E6E5479706571007E000F4C0007636F6E6E55726C71007E000F4C000A63726561746554696D6571007E00114C000A6372656174655573657271007E000F4C000664624E616D6571007E000F4C0005646250776471007E000F4C0002696471007E000F4C00046E616D6571007E000F4C0009736F727465644E756D71007E00134C000A7461626C65537061636571007E000F7871007E00147400056765744964757200125B4C6A6176612E6C616E672E436C6173733BAB16D7AECBCD5A99020000787000000001767200226F72672E68696265726E6174652E70726F78792E48696265726E61746550726F7879517E3626971BBE22020000787071007E002771007E002774000573657449647571007E002900000001767200106A6176612E6C616E672E537472696E67A0F0A4387A3BB34202000078707400092361625F636865636B737200126A6176612E73716C2E54696D657374616D702618D5C80153BF650200014900056E616E6F737872000E6A6176612E7574696C2E44617465686A81014B597419030000787077080000016F426C08B078000000007400092366745F636865636B74000561646D696E74000D2A2F35202A202A202A202A203F7371007E001A740025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E5444617461506172736574000C64625F747269675F6C69737471007E00257076720025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54446174615061727365F87C7F2323E51F1502000B4C000A6175746F43726561746571007E00134C000A63726561746554696D6571007E00114C000A6372656174655573657271007E000F4C000B6465736372697074696F6E71007E000F4C0002696471007E000F4C000669735361766571007E00134C00046E616D6571007E000F4C00087061727365436C7A71007E000F4C000A70617273655368656C6C71007E000F4C0009736F727465644E756D71007E00134C00077570636861696E7400294C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F54446174615570636861696E3B7871007E001471007E00287571007E00290000000171007E002C71007E003D71007E003D71007E002D7571007E00290000000171007E003071007E000A74006E73656C65637420662E2A2C612E5F6F705F747970652066726F6D2061625F636865636B206120206C656674206A6F696E2066745F636865636B202066206F6E20612E5F62697A5F69643D662E69643B0D0A233B3B230D0A64656C657465202066726F6D2061625F636865636B203B7400043132777770737200116A6176612E6C616E672E496E746567657212E2A0A4F781873802000149000576616C7565787200106A6176612E6C616E672E4E756D62657286AC951D0B94E08B0200007870FFFFFFFF787400016D7400076D6F6E69746F727800);
INSERT INTO `qrtz_job_details` VALUES ('TestScheduler1', '402881ea6fd4d72e016fd4f551f70002', 'DEFAULT', NULL, 'com.lanyuan.quartz.DyncJob', '0', '0', '0', '0', 0xACED0005737200156F72672E71756172747A2E4A6F62446174614D61709FB083E8BFA9B0CB020000787200266F72672E71756172747A2E7574696C732E537472696E674B65794469727479466C61674D61708208E8C3FBC55D280200015A0013616C6C6F77735472616E7369656E74446174617872001D6F72672E71756172747A2E7574696C732E4469727479466C61674D617013E62EAD28760ACE0200025A000564697274794C00036D617074000F4C6A6176612F7574696C2F4D61703B787001737200116A6176612E7574696C2E486173684D61700507DAC1C31660D103000246000A6C6F6164466163746F724900097468726573686F6C6478703F4000000000000C770800000010000000047400017374001361624461746150756C6C6572536572766963657400046E616D657400203430323838316561366664346437326530313666643466353531663730303032740006706172616D73737200136A6176612E7574696C2E41727261794C6973747881D21D99C7619D03000149000473697A6578700000000177040000000173720026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E544461746150756C6C6572F1454CA055D548A502000E4C000B62697A5461626C654465667400124C6A6176612F6C616E672F537472696E673B4C000C62697A5461626C654E616D6571007E000F4C000A636F6E6E436F6E6669677400284C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F54436F6E6E436F6E6669673B4C000A63726561746554696D657400104C6A6176612F7574696C2F446174653B4C000A6372656174655573657271007E000F4C000863726F6E4578707271007E000F4C00096461746150617273657400274C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F544461746150617273653B4C0002696471007E000F4C00046E616D6571007E000F4C000770756C6C53716C71007E000F4C000870756C6C5479706571007E000F4C0009736F727465644E756D7400134C6A6176612F6C616E672F496E74656765723B4C0005737461746571007E00134C000B76616C43726F6E4578707271007E000F78720026636F6D2E6B756972656E2E636F6D6D6F6E2E68696265726E6174652E42617365456E74697479EE3CDBDA7E42EC480200024C0008706172616D4D617071007E00034C000774656D704D617071007E000378707371007E00053F4000000000000077080000001000000000787371007E00053F4000000000000077080000001000000000787400535B7B22636F6465223A223132222C226E616D65223A22333333222C226C656E677468223A223132227D2C7B22636F6465223A223232222C226E616D65223A22656565222C226C656E677468223A223332227D5D74000474657373737200346F72672E68696265726E6174652E70726F78792E706F6A6F2E6A61766173736973742E53657269616C697A61626C6550726F7879E09037B34A3C73880200084C000F636F6D706F6E656E744964547970657400224C6F72672F68696265726E6174652F747970652F436F6D706F73697465547970653B4C00186765744964656E7469666965724D6574686F64436C6173737400114C6A6176612F6C616E672F436C6173733B4C00176765744964656E7469666965724D6574686F644E616D6571007E000F5B000A696E74657266616365737400125B4C6A6176612F6C616E672F436C6173733B4C000F70657273697374656E74436C61737371007E001C4C00187365744964656E7469666965724D6574686F64436C61737371007E001C4C00177365744964656E7469666965724D6574686F644E616D6571007E000F5B00197365744964656E7469666965724D6574686F64506172616D7371007E001D7872002D6F72672E68696265726E6174652E70726F78792E416273747261637453657269616C697A61626C6550726F78793A8DEBD01102EB860200034C000A656E746974794E616D6571007E000F4C000269647400164C6A6176612F696F2F53657269616C697A61626C653B4C0008726561644F6E6C797400134C6A6176612F6C616E672F426F6F6C65616E3B7870740026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54436F6E6E436F6E6669677400203430323838616233366632336264393830313666323366313136343930303032737200116A6176612E6C616E672E426F6F6C65616ECD207280D59CFAEE0200015A000576616C75657870007076720026636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54436F6E6E436F6E666967F5F56D5FFB21369A02000C4C000961646D696E4E616D6571007E000F4C000861646D696E50776471007E000F4C0008636F6E6E5479706571007E000F4C0007636F6E6E55726C71007E000F4C000A63726561746554696D6571007E00114C000A6372656174655573657271007E000F4C000664624E616D6571007E000F4C0005646250776471007E000F4C0002696471007E000F4C00046E616D6571007E000F4C0009736F727465644E756D71007E00134C000A7461626C65537061636571007E000F7871007E00147400056765744964757200125B4C6A6176612E6C616E672E436C6173733BAB16D7AECBCD5A99020000787000000001767200226F72672E68696265726E6174652E70726F78792E48696265726E61746550726F7879517E3626971BBE22020000787071007E002771007E002774000573657449647571007E002900000001767200106A6176612E6C616E672E537472696E67A0F0A4387A3BB3420200007870737200126A6176612E73716C2E54696D657374616D702618D5C80153BF650200014900056E616E6F737872000E6A6176612E7574696C2E44617465686A81014B597419030000787077080000016FD4F55308780000000074000561646D696E74000D30202A2F31202A202A202A203F7371007E001A740025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E5444617461506172736574000764622D6C69737471007E00257076720025636F6D2E6D6769636F64652E6162696C6974792E646F6D61696E2E54446174615061727365F87C7F2323E51F1502000B4C000A6175746F43726561746571007E00134C000A63726561746554696D6571007E00114C000A6372656174655573657271007E000F4C000B6465736372697074696F6E71007E000F4C0002696471007E000F4C000669735361766571007E00134C00046E616D6571007E000F4C00087061727365436C7A71007E000F4C000A70617273655368656C6C71007E000F4C0009736F727465644E756D71007E00134C00077570636861696E7400294C636F6D2F6D6769636F64652F6162696C6974792F646F6D61696E2F54446174615570636861696E3B7871007E001471007E00287571007E00290000000171007E002C71007E003B71007E003B71007E002D7571007E00290000000171007E003071007E000A74000373737374001173656C656374202A2066726F6D2064646474000E50554C4C545950455F4D414E554C707070787400016D74000470756C6C7800);
INSERT INTO `qrtz_job_details` VALUES ('TestScheduler2', 'test', 'DEFAULT', NULL, 'com.lanyuan.quartz.DyncJob', '0', '0', '0', '0', 0xACED0005737200156F72672E71756172747A2E4A6F62446174614D61709FB083E8BFA9B0CB020000787200266F72672E71756172747A2E7574696C732E537472696E674B65794469727479466C61674D61708208E8C3FBC55D280200015A0013616C6C6F77735472616E7369656E74446174617872001D6F72672E71756172747A2E7574696C732E4469727479466C61674D617013E62EAD28760ACE0200025A000564697274794C00036D617074000F4C6A6176612F7574696C2F4D61703B787001737200116A6176612E7574696C2E486173684D61700507DAC1C31660D103000246000A6C6F6164466163746F724900097468726573686F6C6478703F4000000000000C770800000010000000047400017374000F7363686564756C6572416374696F6E7400046E616D6574000474657374740006706172616D73707400016D740004746573747800);

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `LOCK_NAME` varchar(40) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`SCHED_NAME`, `LOCK_NAME`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------
INSERT INTO `qrtz_locks` VALUES ('quartzScheduler', 'STATE_ACCESS');
INSERT INTO `qrtz_locks` VALUES ('quartzScheduler', 'TRIGGER_ACCESS');
INSERT INTO `qrtz_locks` VALUES ('TestScheduler1', 'STATE_ACCESS');
INSERT INTO `qrtz_locks` VALUES ('TestScheduler1', 'TRIGGER_ACCESS');
INSERT INTO `qrtz_locks` VALUES ('TestScheduler2', 'STATE_ACCESS');
INSERT INTO `qrtz_locks` VALUES ('TestScheduler2', 'TRIGGER_ACCESS');

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`SCHED_NAME`, `TRIGGER_GROUP`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `INSTANCE_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `LAST_CHECKIN_TIME` bigint(20) NOT NULL,
  `CHECKIN_INTERVAL` bigint(20) NOT NULL,
  PRIMARY KEY (`SCHED_NAME`, `INSTANCE_NAME`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------
INSERT INTO `qrtz_scheduler_state` VALUES ('quartzScheduler', 'PRK-PC1582768713788', 1582768733914, 20000);
INSERT INTO `qrtz_scheduler_state` VALUES ('TestScheduler1', 'PRK-PC1583891507129', 1583891507251, 20000);
INSERT INTO `qrtz_scheduler_state` VALUES ('TestScheduler2', 'LAPTOP-Q8IH6I081598254582243', 1598254653543, 20000);

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `REPEAT_COUNT` bigint(20) NOT NULL,
  `REPEAT_INTERVAL` bigint(20) NOT NULL,
  `TIMES_TRIGGERED` bigint(20) NOT NULL,
  PRIMARY KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) USING BTREE,
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) REFERENCES `qrtz_triggers` (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `STR_PROP_1` varchar(512) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `STR_PROP_2` varchar(512) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `STR_PROP_3` varchar(512) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `INT_PROP_1` int(11) DEFAULT NULL,
  `INT_PROP_2` int(11) DEFAULT NULL,
  `LONG_PROP_1` bigint(20) DEFAULT NULL,
  `LONG_PROP_2` bigint(20) DEFAULT NULL,
  `DEC_PROP_1` decimal(13, 4) DEFAULT NULL,
  `DEC_PROP_2` decimal(13, 4) DEFAULT NULL,
  `BOOL_PROP_1` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `BOOL_PROP_2` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) USING BTREE,
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) REFERENCES `qrtz_triggers` (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for qrtz_timing_task
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_timing_task`;
CREATE TABLE `qrtz_timing_task`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `service_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '服务名',
  `method_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '方法名',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `sorted_order` int(11) DEFAULT NULL COMMENT '排序',
  `exprs` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '表达式',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '定时任务' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_timing_task
-- ----------------------------
INSERT INTO `qrtz_timing_task` VALUES ('4028818a6f424f4d016f426c0a5a0001', 'abDbMonitorService', 'monitor', NULL, '2019-12-31 12:17:56', NULL, '*/5 * * * * ?');
INSERT INTO `qrtz_timing_task` VALUES ('402881ea6fd4d72e016fd4f551f70002', 'abDataPullerService', 'pull', NULL, '2020-01-24 09:01:59', NULL, '0 */1 * * * ?');
INSERT INTO `qrtz_timing_task` VALUES ('test', 'schedulerAction', 'test', NULL, '2020-08-24 15:36:34', NULL, '*/5 * * * * ?');

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`  (
  `SCHED_NAME` varchar(120) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `JOB_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `JOB_GROUP` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `DESCRIPTION` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `NEXT_FIRE_TIME` bigint(20) DEFAULT NULL,
  `PREV_FIRE_TIME` bigint(20) DEFAULT NULL,
  `PRIORITY` int(11) DEFAULT NULL,
  `TRIGGER_STATE` varchar(16) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `TRIGGER_TYPE` varchar(8) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `START_TIME` bigint(20) NOT NULL,
  `END_TIME` bigint(20) DEFAULT NULL,
  `CALENDAR_NAME` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `MISFIRE_INSTR` smallint(6) DEFAULT NULL,
  `JOB_DATA` blob,
  PRIMARY KEY (`SCHED_NAME`, `TRIGGER_NAME`, `TRIGGER_GROUP`) USING BTREE,
  INDEX `SCHED_NAME`(`SCHED_NAME`, `JOB_NAME`, `JOB_GROUP`) USING BTREE,
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`SCHED_NAME`, `JOB_NAME`, `JOB_GROUP`) REFERENCES `qrtz_job_details` (`SCHED_NAME`, `JOB_NAME`, `JOB_GROUP`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------
INSERT INTO `qrtz_triggers` VALUES ('TestScheduler1', '2c9198326f3fe41d016f3ff7091a0002', 'DEFAULT', '2c9198326f3fe41d016f3ff7091a0002', 'DEFAULT', NULL, 1577757295000, 1577757290000, 5, 'PAUSED', 'CRON', 1577757115000, 0, NULL, 0, '');
INSERT INTO `qrtz_triggers` VALUES ('TestScheduler1', '4028818a6f424f4d016f426c0a5a0001', 'DEFAULT', '4028818a6f424f4d016f426c0a5a0001', 'DEFAULT', NULL, 1577766045000, 1577766040000, 5, 'PAUSED', 'CRON', 1577765874000, 0, NULL, 0, '');
INSERT INTO `qrtz_triggers` VALUES ('TestScheduler1', '402881ea6fd4d72e016fd4f551f70002', 'DEFAULT', '402881ea6fd4d72e016fd4f551f70002', 'DEFAULT', NULL, 1579827780000, 1579827720000, 5, 'PAUSED', 'CRON', 1579827718000, 0, NULL, 0, '');
INSERT INTO `qrtz_triggers` VALUES ('TestScheduler2', 'test', 'DEFAULT', 'test', 'DEFAULT', NULL, 1598254660000, 1598254655000, 5, 'WAITING', 'CRON', 1598254593000, 0, NULL, 0, '');

-- ----------------------------
-- Table structure for record_info
-- ----------------------------
DROP TABLE IF EXISTS `record_info`;
CREATE TABLE `record_info`  (
  `id` bigint(20) NOT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `chain_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `stmt_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `store_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `msg_type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `src_user` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `src_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `token` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `amount` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `gas_price` bigint(20) DEFAULT NULL,
  `gas_limit` bigint(20) DEFAULT NULL,
  `nonce` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `dest_user` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `dest_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contract_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `memo` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `orign_record_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `orign_biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `update_order` bigint(20) DEFAULT NULL,
  `func_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `func_params` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `tx_size` int(11) DEFAULT NULL,
  `tx_ids` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `hashes` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `error_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `error_msg` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `update_time` datetime(0) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of record_info
-- ----------------------------
INSERT INTO `record_info` VALUES (1221327590116032512, '008ac91d-d0d9-4d82-916e-9a61e85f243d', 'eth', 'STORAGE', 'Memo', 'Msg', '', '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', NULL, NULL, NULL, '', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 'eddsdfwddss1211', '', '', 0, '', '', 1, '1221327612442312704', '0x90f920388498da57f994e6d698a4f5c367f234c0e952571a1142169475b83da5', NULL, NULL, 'CONSENSUS_ALL', '2020-01-26 00:00:00', '0158-00-22 00:00:00');
INSERT INTO `record_info` VALUES (1221343086651637760, 'e5f3fa32-433c-432b-bdc7-373801466337', 'eth', 'STORAGE', 'Memo', 'Msg', '', '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', NULL, NULL, NULL, '', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 'eddsdfwddss1211', '', '', 0, '', '', 1, '1221343096726355968', '0xdaaa489bcf15da060275b340da0e2a909a0827ea884177b7921050b90cf11498', NULL, NULL, 'RETURN_ALL_HASH', '2020-01-26 00:00:00', '2020-01-26 00:00:00');
INSERT INTO `record_info` VALUES (1221344122640531456, '4c33ddca-833f-4b54-9072-c1e1d93b9f24', 'eth', 'STORAGE', 'Memo', 'Msg', '', '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', NULL, NULL, NULL, '', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 'eddsdfwddss1211', '', '', 0, '', '', 1, '1221344123018018816', '0x49faf64b25bf291ca783d662c226f8ac6845f3a9fe58351f2f673c15d2e7d200', NULL, NULL, 'CONSENSUS_ALL', '2020-01-26 16:08:25', '0158-00-26 12:04:58');
INSERT INTO `record_info` VALUES (1221344222225891328, '661a7ce8-f789-4a6e-ae5a-68188eb39333', 'eth', 'STORAGE', 'Memo', 'Msg', '', '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', NULL, NULL, NULL, '', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 'eddsdfwddss1211', '', '', 0, '', '', 1, '1221344223089917952', '0xc77acaaff5beb136741f7db8c8e6366c25f8d7715aa26d7ab146dd00979c2255', NULL, NULL, 'CONSENSUS_ALL', '2020-01-26 16:08:49', '0158-00-26 14:41:31');

-- ----------------------------
-- Table structure for table_info
-- ----------------------------
DROP TABLE IF EXISTS `table_info`;
CREATE TABLE `table_info`  (
  `id` bigint(20) NOT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `db_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `type` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contents` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` date DEFAULT NULL,
  `update_time` date DEFAULT NULL,
  `hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for token_info
-- ----------------------------
DROP TABLE IF EXISTS `token_info`;
CREATE TABLE `token_info`  (
  `id` bigint(20) NOT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contract` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `supply` bigint(20) DEFAULT NULL,
  `precisions` int(11) DEFAULT NULL,
  `contract_abi` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contract_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `parse_cls_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `transfer_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `update_time` datetime(0) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for transaction_info
-- ----------------------------
DROP TABLE IF EXISTS `transaction_info`;
CREATE TABLE `transaction_info`  (
  `id` bigint(20) NOT NULL,
  `biz_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `record_info_id` bigint(20) DEFAULT NULL,
  `tx_size` int(11) DEFAULT NULL,
  `orders` int(11) DEFAULT NULL,
  `src_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `token` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `amount` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `dest_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `contract_addr` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `gas_price` bigint(20) DEFAULT NULL,
  `gas_limit` bigint(20) DEFAULT NULL,
  `nonce` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `memo` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `recv_block_height` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `error_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `error_msg` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `block_number` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `block_hash` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `gas_used` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `chain_tx_state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `update_time` datetime(0) DEFAULT NULL,
  `state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of transaction_info
-- ----------------------------
INSERT INTO `transaction_info` VALUES (1221327612442312704, '008ac91d-d0d9-4d82-916e-9a61e85f243d', 1221327590116032512, 1, 1, '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 22000000000, 4300000, '639', '0x26267370637b2262697a4964223a2230303861633931642d643064392d346438322d393136652d396136316538356632343364222c2264617461223a22656464736466776464737331323131222c22736571223a312c2273756d223a317d', '0x90f920388498da57f994e6d698a4f5c367f234c0e952571a1142169475b83da5', '617186', NULL, NULL, '617188', '0x0f61033e7b77ed5b51c34217d4860fc946b711654f7ce78e4df7af5db8f9d411', '0.000000000000027392', '', '2020-01-26 00:00:00', '0158-00-22 00:00:00', 'CONSENSUS');
INSERT INTO `transaction_info` VALUES (1221343096726355968, 'e5f3fa32-433c-432b-bdc7-373801466337', 1221343086651637760, 1, 1, '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 22000000000, 4300000, '640', '0x26267370637b2262697a4964223a2265356633666133322d343333632d343332622d626463372d333733383031343636333337222c2264617461223a22656464736466776464737331323131222c22736571223a312c2273756d223a317d', '0xdaaa489bcf15da060275b340da0e2a909a0827ea884177b7921050b90cf11498', '617467', NULL, NULL, NULL, NULL, NULL, NULL, '2020-01-26 00:00:00', NULL, 'RETURN_HASH');
INSERT INTO `transaction_info` VALUES (1221344123018018816, '4c33ddca-833f-4b54-9072-c1e1d93b9f24', 1221344122640531456, 1, 1, '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 22000000000, 4300000, '641', '0x26267370637b2262697a4964223a2234633333646463612d383333662d346235342d393037322d633165316439336239663234222c2264617461223a22656464736466776464737331323131222c22736571223a312c2273756d223a317d', '0x49faf64b25bf291ca783d662c226f8ac6845f3a9fe58351f2f673c15d2e7d200', '617492', NULL, NULL, '617493', '0x3d5bf6d1c10ad6e7351166c306a87206ccf727231fea531025b3c86d0ff4eafa', '0.000000000000027392', '', '2020-01-26 16:08:25', '0158-00-26 12:04:37', 'CONSENSUS');
INSERT INTO `transaction_info` VALUES (1221344223089917952, '661a7ce8-f789-4a6e-ae5a-68188eb39333', 1221344222225891328, 1, 1, '0x5d8c773055adb77e277b009b513323ab092d004c', 'ETH', '0', '0x5d8c773055adb77e277b009b513323ab092d004c', '', 22000000000, 4300000, '642', '0x26267370637b2262697a4964223a2236363161376365382d663738392d346136652d616535612d363831383865623339333333222c2264617461223a22656464736466776464737331323131222c22736571223a312c2273756d223a317d', '0xc77acaaff5beb136741f7db8c8e6366c25f8d7715aa26d7ab146dd00979c2255', '617495', NULL, NULL, '617496', '0xcb3272682e17aace60bd96dbd1e36fd9e68160c4b1b4ea9cc758d0eae57d3d52', '0.000000000000027392', '', '2020-01-26 16:08:49', '0158-00-26 14:41:18', 'CONSENSUS');

-- ----------------------------
-- Table structure for ut_commdata
-- ----------------------------
DROP TABLE IF EXISTS `ut_commdata`;
CREATE TABLE `ut_commdata`  (
  `_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `_appid` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_biz_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_log_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `data` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin,
  `_ctpl_hash` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_file_sha1` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_file_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_file_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_op_type` int(11) DEFAULT NULL,
  `_op_time` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_create_time` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ut_commdata
-- ----------------------------
INSERT INTO `ut_commdata` VALUES ('1219527486979702784', 'ctpl', '7a9583de-cff1-4c83-b90b-3a338904458b', '402881e56fc65e13016fc71419300002', '{\"json\":\"{\\\"msg\\\":\\\"this\'s comm-rexv.mgu test22222\\\",\\\"st\\\":\\\"memo\\\",\\\"appid\\\":\\\"ctpl\\\",\\\"bizid\\\":\\\"7a9583de-cff1-4c83-b90b-3a338904458b\\\",\\\"ut\\\":\\\"storage\\\"}\",\"map\":{\"msg\":\"this\'s comm-rexv.mgu test22222\",\"st\":\"memo\",\"appid\":\"ctpl\",\"bizid\":\"7a9583de-cff1-4c83-b90b-3a338904458b\",\"ut\":\"storage\"},\"methodName\":\"recv\",\"serviceName\":\"comm\"}', '1219527507431129088', NULL, NULL, NULL, NULL, NULL, '2020-01-21 15:49:45.28');
INSERT INTO `ut_commdata` VALUES ('1219542954692050944', 'ctpl', '43eec04e-8324-4984-b524-911355f2ec13', '402881e56fc65e13016fc74c6ec50004', '{\"json\":\"{\\\"msg\\\":\\\"this\'s comm-rexv.mgu test22222\\\",\\\"st\\\":\\\"memo\\\",\\\"appid\\\":\\\"ctpl\\\",\\\"bizid\\\":\\\"43eec04e-8324-4984-b524-911355f2ec13\\\",\\\"ut\\\":\\\"storage\\\"}\",\"map\":{\"msg\":\"this\'s comm-rexv.mgu test22222\",\"st\":\"memo\",\"appid\":\"ctpl\",\"bizid\":\"43eec04e-8324-4984-b524-911355f2ec13\",\"ut\":\"storage\"},\"methodName\":\"recv\",\"serviceName\":\"comm\"}', '1219542954700439552', NULL, NULL, NULL, NULL, NULL, '2020-01-21 16:51:13.068');

-- ----------------------------
-- Table structure for ut_food_check
-- ----------------------------
DROP TABLE IF EXISTS `ut_food_check`;
CREATE TABLE `ut_food_check`  (
  `_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `_appid` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_biz_id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_log_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `rule_num` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `rule1` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `rule3` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `rule2` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `big_type_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `report_doc` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `sorted_num` int(11) DEFAULT NULL,
  `check_result` int(11) DEFAULT NULL,
  `id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `state` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `common_type_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `create_time` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `zero_count` int(11) DEFAULT NULL,
  `video_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `check_master_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `no_check_reason` int(11) DEFAULT NULL,
  `big_type_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `enterprise_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `check_master_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `check_end_time` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `check_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `create_user` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `enterprise_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `check_group_id` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `check_time` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `region_code` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_ctpl_hash` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_file_sha1` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_file_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_file_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_op_type` int(11) DEFAULT NULL,
  `_op_time` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `_create_time` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ut_food_check
-- ----------------------------
INSERT INTO `ut_food_check` VALUES ('1214735505808162816', 'ctpl', '5deb4c2454c94491c5c3f7078c60e5b9', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '肉制品', NULL, 0, 0, '40288a815deb6cb4015deb70e8cf0006', 'TASKSTATE_DISPATCH', '402880fa599b044801599b13081a0007,402880fa599b044801599b1462ac0008,402880fa599b044801599b16ad36000f,402880fa599b044801599b17218a0011', '2017-08-16 22:27:10', 0, NULL, 'efcb52155d99613c015db1d0e3210268', 0, '402882e45825690901582571666a0005', '402882e658a486300158a52e932100d5', '万承波', '2017-08-22 00:00:00', '12212w1223', '肉制品-发酵肉制品-发酵火腿制品,肉制品-发酵肉制品-发酵灌制品', 'superadmin', '南昌双汇食品有限公司', '40288a815deb6cb4015deb70e4c10001', '2017-08-23 00:00:00', '36', '1214735506881904640', '5deb4c2454c94491c5c3f7078c60e5b9', NULL, NULL, 0, NULL, '2020-01-08 10:28:07.936');
INSERT INTO `ut_food_check` VALUES ('1214735506957402112', 'ctpl', 'bed3dffd6dd7ce99e6a079d441acf5bb', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '乳制品', NULL, 0, 0, '40288a815deb6cb4015deb70ef34004a', 'TASKSTATE_DISPATCH', '402880fa599b044801599b13081a0007,402880fa599b044801599b1462ac0008,402880fa599b044801599b16ad36000f,402880fa599b044801599b17218a0011', '2017-08-16 22:27:11', 0, NULL, 'efcb52155d99613c015db1d0e3210268', 0, '402882e45825690901582571de950006', '402882e658a486300158a52e932100d5', '万承波', '2017-08-22 00:00:00', '122322', '乳制品-液体乳-灭菌乳,乳制品-液体乳-巴氏杀菌乳', 'superadmin', '南昌双汇食品有限公司', '40288a815deb6cb4015deb70e4c10001', '2017-08-23 00:00:00', '36', '1214735506974179328', 'bed3dffd6dd7ce99e6a079d441acf5bb', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.21');
INSERT INTO `ut_food_check` VALUES ('1214735506999345152', 'ctpl', 'd12f5388aa0b2448c63f38f470ca7276', '2c9198326f82faa7016f82faf2ff0001', NULL, '1255', 'gjj', 'bjjj', 'hjkkk', '粮食加工品', NULL, 0, 1, '5e4c83c55a45d412015a45f8f587001c', 'TASKSTATE_FINISH', '402880fa599abcc401599ace8f330002,402880fa599abcc401599ad356ca0006,402880fa599abcc401599ad700c1000f', '2017-02-16 16:10:28', 0, NULL, '402882e658a486300158a55b939b00dc', 0, '402882e4582569090158256ff82a0002', '402882e658a486300158a52e222700d4', '武有新', '2017-02-19 00:00:00', '南昌达利食品有限公司', NULL, 'superadmin', '南昌达利食品有限公司', '5e4c83c55a45d412015a45f8f55f0018', '2017-02-15 00:00:00', '36', '1214735507011928064', 'd12f5388aa0b2448c63f38f470ca7276', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.22');
INSERT INTO `ut_food_check` VALUES ('1214735507037093888', 'ctpl', '793cadc0f4b20268ab65769b3bcb1a09', '2c9198326f82faa7016f82faf2ff0001', NULL, 'fggh', 'gjj', 'bjjj', 'hjkkk', '调味品', NULL, 0, 0, '5e4c83c55a45d412015a45f8f5b30060', 'TASKSTATE_FINISH', '402880fa599abcc401599ace8f330002,402880fa599abcc401599ad356ca0006,402880fa599abcc401599ad700c1000f', '2017-02-16 16:10:28', 2, NULL, '402882e658a486300158a55b939b00dc', 0, '402882e45825690901582570d2cd0004', '402882e658a486300158a52e222700d4', '武有新', '2017-02-19 00:00:00', '南昌达利食品有限公司', NULL, 'superadmin', '南昌达利食品有限公司', '5e4c83c55a45d412015a45f8f55f0018', '2017-02-15 00:00:00', '36', '1214735507045482496', '793cadc0f4b20268ab65769b3bcb1a09', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.229');
INSERT INTO `ut_food_check` VALUES ('1214735507079036928', 'ctpl', '5bac93aa8db2fd088374951194153630', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, '粮食加工品审查细则', '调味品审查细则', '肉制品审查细则', '粮食加工品', NULL, 0, 0, '5e4c83c55a45d412015a4af3e3c600bc', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f,402880fa599b044801599b0573fe0000', '2017-02-17 15:23:01', 2, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e4582569090158256ff82a0002', '402882e658a486300158a52e932100d5', '刘波平', '2017-02-22 00:00:00', '南昌双汇食品有限公司', NULL, 'admin', '南昌双汇食品有限公司', '5e4c83c55a45d412015a4af3e3b600b8', '2017-02-16 00:00:00', '36', '1214735507087425536', '5bac93aa8db2fd088374951194153630', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.239');
INSERT INTO `ut_food_check` VALUES ('1214735507112591360', 'ctpl', 'a0f3e9bf0cffa952261bcb252c57f423', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, '粮食加工品审查细则', '调味品审查细则', '肉制品审查细则', '调味品', NULL, 0, 1, '5e4c83c55a45d412015a4af3e3dd00ff', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f,402880fa599b044801599b0573fe0000', '2017-02-17 15:23:01', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825690901582570d2cd0004', '402882e658a486300158a52e932100d5', '刘波平', '2017-02-22 00:00:00', '南昌双汇食品有限公司', NULL, 'admin', '南昌双汇食品有限公司', '5e4c83c55a45d412015a4af3e3b600b8', '2017-02-16 00:00:00', '36', '1214735507120979968', 'a0f3e9bf0cffa952261bcb252c57f423', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.247');
INSERT INTO `ut_food_check` VALUES ('1214735507146145792', 'ctpl', '52e6221e18608caf4331ed747163acca', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, '粮食加工品审查细则', '调味品审查细则', '肉制品审查细则', '肉制品', NULL, 0, 1, '5e4c83c55a45d412015a4af3e4760142', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f,402880fa599b044801599b0573fe0000', '2017-02-17 15:23:02', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825690901582571666a0005', '402882e658a486300158a52e932100d5', '刘波平', '2017-02-22 00:00:00', '南昌双汇食品有限公司', NULL, 'admin', '南昌双汇食品有限公司', '5e4c83c55a45d412015a4af3e3b600b8', '2017-02-16 00:00:00', '36', '1214735507158728704', '52e6221e18608caf4331ed747163acca', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.256');
INSERT INTO `ut_food_check` VALUES ('1214735507188088832', 'ctpl', '8cf75c19a6f669917b49d6f79393a407', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB23586', '肉制品审查细则', NULL, NULL, '肉制品', NULL, 0, 0, '5e4c83c55a4b3803015a69d77b57013e', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b06c25f0001', '2017-02-23 15:20:13', 2, NULL, '5e4c83c55a4b3803015a64b78bc60014', 0, '402882e45825690901582571666a0005', '5e4c83c55a4b3803015a69d73fc7013b', '余实', '2017-02-28 00:00:00', '变更111221', NULL, 'superadmin', '汪氏蜂蜜园', '5e4c83c55a4b3803015a69d77b49013c', '2017-02-23 00:00:00', '3601', '1214735507192283136', '8cf75c19a6f669917b49d6f79393a407', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.265');
INSERT INTO `ut_food_check` VALUES ('1214735507221643264', 'ctpl', '7d810e131e341f2cffb726c3183d9fc9', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '蜂产品', NULL, 0, 1, '5e4c83c55a4b3803015a69fdfac1018d', 'TASKSTATE_EXCUTE', '402880fa599b044801599b8eeede00dc', '2017-02-23 16:02:16', 0, NULL, '5e4c83c55a4b3803015a64b78bc60014', 0, '402882e45825853e0158258b4c530015', '5e4c83c55a4b3803015a69d73fc7013b', '余实', '2017-02-25 00:00:00', '换证2222', NULL, 'superadmin', '汪氏蜂蜜园', '5e4c83c55a4b3803015a69fdfab8018b', '2017-02-23 00:00:00', '3601', '1214735507230031872', '7d810e131e341f2cffb726c3183d9fc9', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.273');
INSERT INTO `ut_food_check` VALUES ('1214735507259392000', 'ctpl', 'a3d984e6c4710b6b1164975767f2c987', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '食品添加剂', NULL, 0, 0, '5e4c83c55a4b3803015a7f139c2901dc', 'TASKSTATE_EXCUTE', '402880fa599b044801599b95be0e00ef', '2017-02-27 18:17:56', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825853e0158258d1f62001b', '5e4c83c55a4b3803015a69d73fc7013b', '刘波平', '2017-03-01 00:00:00', '变更122122', NULL, 'superadmin', '汪氏蜂蜜园', '5e4c83c55a4b3803015a7f139c1b01da', '2017-02-27 00:00:00', '3601', '1214735507267780608', 'a3d984e6c4710b6b1164975767f2c987', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.282');
INSERT INTO `ut_food_check` VALUES ('1214735507292946432', 'ctpl', '8ec4c0f340fa2f62029a926ef4c1d01d', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '特殊膳食食品', NULL, 0, 0, '5e4c83c55a4b3803015a83fece3103c1', 'TASKSTATE_EXCUTE', '402880fa599b044801599b92d1c500e6', '2017-02-28 17:13:18', 1, NULL, '5e4c83c55a4b3803015a82ad6c770229', 0, '402882e45825853e0158258c76050019', '5e4c83c55a4b3803015a83fd487803be', '陈巧云', '2017-03-01 00:00:00', '2017年第6次', NULL, 'superadmin', '江西枫树生态科技食品有限公司', '5e4c83c55a4b3803015a83fece2b03bf', '2017-03-01 00:00:00', '3601', '1214735507301335040', '8ec4c0f340fa2f62029a926ef4c1d01d', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.29');
INSERT INTO `ut_food_check` VALUES ('1214735507334889472', 'ctpl', 'ed3e858c18b1e2f17a83213ee814ab5d', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB19644', '婴幼儿配方乳粉生产许可', NULL, '乳制品', '乳制品', NULL, 0, 1, '5e4c83c55a4b3803015ab5e6eaa70414', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b186d7a0016,402880fa599b044801599b91d5e000e3,402880fa599b044801599b921b6d00e4,402880fa599b044801599b92643f00e5', '2017-03-10 09:48:13', 0, NULL, '5e4c83c55a4b3803015ab5e41be1040c', 0, '402882e45825690901582571de950006', '5e4c83c55a4b3803015ab5dea79d040b', '卢兆芸', '2017-03-11 00:00:00', '2017年第722', NULL, 'superadmin', '江西美庐乳业集团有限公司', '5e4c83c55a4b3803015ab5e6ea8f040f', '2017-03-10 00:00:00', '3601', '1214735507339083776', 'ed3e858c18b1e2f17a83213ee814ab5d', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.3');
INSERT INTO `ut_food_check` VALUES ('1214735507368443904', 'ctpl', 'b346520b8c39552ccdec98fe98f6a27b', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB10765', '婴幼儿配方乳粉生产许可', NULL, '乳制品', '婴幼儿配方食品', NULL, 0, 0, '5e4c83c55a4b3803015ab5e6eaba0457', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b186d7a0016,402880fa599b044801599b91d5e000e3,402880fa599b044801599b921b6d00e4,402880fa599b044801599b92643f00e5', '2017-03-10 09:48:13', 0, NULL, '5e4c83c55a4b3803015ab5e41be1040c', 0, '402882e45825853e0158258c37800018', '5e4c83c55a4b3803015ab5dea79d040b', '卢兆芸', '2017-03-11 00:00:00', '2017年第7次', NULL, 'superadmin', '江西美庐乳业集团有限公司', '5e4c83c55a4b3803015ab5e6ea8f040f', '2017-03-10 00:00:00', '3601', '1214735507381026816', 'b346520b8c39552ccdec98fe98f6a27b', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.309');
INSERT INTO `ut_food_check` VALUES ('1214735507406192640', 'ctpl', '12a84b98ca29d466f19f7045f9791d2d', '2c9198326f82faa7016f82faf2ff0001', NULL, 'vhjj', 'tyhhh', 'fhjj', 'dghh', '食用油、油脂及其制品', NULL, 0, 0, '5e4c83c55af2d2bb015af2e401040004', 'TASKSTATE_CHECKFINISH', '402880fa599abcc401599ad5ace6000c,402880fa599abcc401599ad700c1000f', '2017-03-22 06:01:53', 0, NULL, '402882e658a486300158a559172300d9', 0, '402882e4582569090158257068950003', '5e4c83c55a4b3803015a69d73fc7013b', '杨睿', '2017-03-23 00:00:00', '汪氏蜂蜜园', '食用油、油脂及其制品-食用植物油-食用植物油', 'admin', '汪氏蜂蜜园', '5e4c83c55af2d2bb015af2e400dd0001', '2017-03-14 00:00:00', '3601', '1214735507414581248', '12a84b98ca29d466f19f7045f9791d2d', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.317');
INSERT INTO `ut_food_check` VALUES ('1214735507435552768', 'ctpl', '827fa781a3f504ea0a688744916c0bf4', '2c9198326f82faa7016f82faf2ff0001', NULL, 'ghmn', 'tyhhh', 'fhjj', 'dghh', '调味品', NULL, 0, 0, '5e4c83c55af2d2bb015af2e4013d0047', 'TASKSTATE_CHECKFINISH', '402880fa599abcc401599ad5ace6000c,402880fa599abcc401599ad700c1000f', '2017-03-22 06:01:53', 1, NULL, '402882e658a486300158a559172300d9', 0, '402882e45825690901582570d2cd0004', '5e4c83c55a4b3803015a69d73fc7013b', '杨睿', '2017-03-23 00:00:00', '汪氏蜂蜜园', '调味品-酱油-酿造酱油', 'admin', '汪氏蜂蜜园', '5e4c83c55af2d2bb015af2e400dd0001', '2017-03-14 00:00:00', '3602', '1214735507448135680', '827fa781a3f504ea0a688744916c0bf4', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.325');
INSERT INTO `ut_food_check` VALUES ('1214735507477495808', 'ctpl', '036fb5e80a9eb91453f090284af378b6', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB19645 GB25191 GB25190 GB19302', '乳制品', NULL, NULL, '乳制品', NULL, 0, 1, '5e4c83c55af3083e015af5197e40000e', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b16ad36000f,402880fa599b044801599b16e8040010,402880fa599b044801599b17218a0011,402880fa599b044801599b176b870012', '2017-03-22 16:19:33', 0, NULL, '5e4c83c55a4b3803015ab5e41be1040c', 0, '402882e45825690901582571de950006', '5e4c83c55af3083e015af51614a50007', '卢兆芸', '2017-03-25 00:00:00', '2017年第12次', '乳制品-液体乳-发酵乳,乳制品-液体乳-调制,乳制品-液体乳-灭菌乳,乳制品-液体乳-巴氏杀菌乳', 'superadmin', '于都高山青草奶业有限公司', '5e4c83c55af3083e015af5197e120009', '2017-03-24 00:00:00', '3602', '1214735507485884416', '036fb5e80a9eb91453f090284af378b6', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.334');
INSERT INTO `ut_food_check` VALUES ('1214735507536216064', 'ctpl', '3e644e86b5e8a47a5189a31c370557d9', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB1886.233', '食品添加剂审查细则', NULL, NULL, '食品添加剂', NULL, 0, 0, '5e4c83c55af3083e015b3ca7017b011c', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b95be0e00ef', '2017-04-05 13:47:09', 14, NULL, '5e4c83c55af3083e015b3c95800500cf', 0, '402882e45825853e0158258d1f62001b', '5e4c83c55af3083e015b3c92b30500cc', '彭冬英', '2017-04-10 00:00:00', '2017年第13次', '食品添加剂-食品添加剂-食品添加剂产品名称', 'superadmin', '江西省巴斯夫生物科技有限公司', '5e4c83c55af3083e015b3ca70173011a', '2017-04-09 00:00:00', '3602', '1214735507552993280', '3e644e86b5e8a47a5189a31c370557d9', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.349');
INSERT INTO `ut_food_check` VALUES ('1214735507578159104', 'ctpl', '64d08797e4cdad3cc5e3095de46c485a', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '食品添加剂', NULL, 0, 0, '5e4c83c55b4dced2015b665b8b2e013d', 'TASKSTATE_EXCUTE', '402880fa599b044801599b95be0e00ef', '2017-04-13 16:08:47', 0, NULL, '5e4c83c55af3083e015b3c95800500cf', 0, '402882e45825853e0158258d1f62001b', '5e4c83c55b4dced2015b659c505d00ec', '彭冬英', '2017-04-19 00:00:00', '第14次任务', '食品添加剂-食品添加剂-食品添加剂产品名称', 'superadmin', '江西俊欧实业有限公司', '5e4c83c55b4dced2015b665b8b24013b', '2017-04-13 00:00:00', '3602', '1214735507586547712', '64d08797e4cdad3cc5e3095de46c485a', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.358');
INSERT INTO `ut_food_check` VALUES ('1214735507615907840', 'ctpl', '0240e0fb09a06a9997e9037714b03612', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, '婴幼儿辅助食品生产许可审查细则', NULL, NULL, '饮料', NULL, 0, 1, 'efcb52155c8516a4015c9b9a0678000c', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b20d8720032,402880fa599b044801599b22721d0037,402880fa599b044801599b58980a0045,402880fa599b044801599b92d1c500e6', '2017-06-12 17:19:41', 0, NULL, '5e4c83c55a4b3803015a64b78bc60014', 0, '402882e45825853e015825869c9d0001', 'efcb52155c8516a4015c9b946e320005', '余实', '2017-06-13 00:00:00', '江西德煦实业有限公司', '饮料-固体饮料-蛋白固体饮料,饮料-固体饮料-其他固体饮料', 'superadmin', '江西德煦实业有限公司', 'efcb52155c8516a4015c9b9a058e0007', '2017-06-13 00:00:00', '3602', '1214735507624296448', '0240e0fb09a06a9997e9037714b03612', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.367');
INSERT INTO `ut_food_check` VALUES ('1214735507653656576', 'ctpl', 'a5870a4578a1ee7f11c1ddd6bf437443', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, '婴幼儿辅助食品生产许可审查细则', NULL, NULL, '方便食品', NULL, 0, 1, 'efcb52155c8516a4015c9b9a082e0050', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b20d8720032,402880fa599b044801599b22721d0037,402880fa599b044801599b58980a0045,402880fa599b044801599b92d1c500e6', '2017-06-12 17:19:42', 0, NULL, '5e4c83c55a4b3803015a64b78bc60014', 0, '402882e45825853e01582586ef7a0002', 'efcb52155c8516a4015c9b946e320005', '余实', '2017-06-13 00:00:00', '江西德煦实业有限公司', '方便食品-其他方便食品-冲调类', 'superadmin', '江西德煦实业有限公司', 'efcb52155c8516a4015c9b9a058e0007', '2017-06-13 00:00:00', '3602', '1214735507662045184', 'a5870a4578a1ee7f11c1ddd6bf437443', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.376');
INSERT INTO `ut_food_check` VALUES ('1214735507687211008', 'ctpl', 'ff2c5e7c8bd95d7173db6fee4aad01a9', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB10769-2010', '婴幼儿辅助食品生产许可审查细则', NULL, NULL, '特殊膳食食品', NULL, 0, 0, 'efcb52155c8516a4015c9b9a12010093', 'TASKSTATE_CHECKFINISH', '402880fa599b044801599b20d8720032,402880fa599b044801599b22721d0037,402880fa599b044801599b58980a0045,402880fa599b044801599b92d1c500e6', '2017-06-12 17:19:44', 0, NULL, '5e4c83c55a4b3803015a64b78bc60014', 0, '402882e45825853e0158258c76050019', 'efcb52155c8516a4015c9b946e320005', '余实', '2017-06-13 00:00:00', '江西德煦实业有限公司', '特殊膳食食品-婴幼儿谷类辅助食品-婴幼儿谷物辅助食品', 'superadmin', '江西德煦实业有限公司', 'efcb52155c8516a4015c9b9a058e0007', '2017-06-13 00:00:00', '3603', '1214735507691405312', 'ff2c5e7c8bd95d7173db6fee4aad01a9', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.384');
INSERT INTO `ut_food_check` VALUES ('1214735507712376832', 'ctpl', '13d8876b76ef96806d381787ceeb9be8', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB5570-2010,GB 14751-2010,GB14753-2010', '盐酸硫胺素', '叶酸', '维生素B6', '食品添加剂', NULL, 0, 1, 'efcb52155d05ca5b015d1bc31451000c', 'TASKSTATE_FINISH', '402880fa599b044801599b95be0e00ef', '2017-07-07 14:35:55', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825853e0158258d1f62001b', 'efcb52155d05ca5b015d1bbec4e20007', '刘波平', '2017-07-09 00:00:00', '江西天新药业有限公司', '食品添加剂-食品添加剂-食品添加剂产品名称', 'superadmin', '江西天新药业有限公司', 'efcb52155d05ca5b015d1bc31403000a', '2017-07-08 00:00:00', '3603', '1214735507724959744', '13d8876b76ef96806d381787ceeb9be8', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.391');
INSERT INTO `ut_food_check` VALUES ('1214735507741736960', 'ctpl', '015f614d21e0fbe129c07ba098f66916', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '食品添加剂', NULL, 0, 0, 'efcb52155d05ca5b015d1bc470d00051', 'TASKSTATE_EXCUTE', '402880fa599b044801599b95be0e00ef', '2017-07-07 14:37:25', 0, NULL, 'efcb52155c8516a4015c9b99bc9c0006', 0, '402882e45825853e0158258d1f62001b', 'efcb52155d05ca5b015d1bbfdf530008', '于化泓', '2017-07-16 00:00:00', '江西兄弟医药有限公司', '食品添加剂-食品添加剂-食品添加剂产品名称', 'superadmin', '江西兄弟医药有限公司', 'efcb52155d05ca5b015d1bc470b1004f', '2017-07-08 00:00:00', '3603', '1214735507754319872', '015f614d21e0fbe129c07ba098f66916', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.398');
INSERT INTO `ut_food_check` VALUES ('1214735507771097088', 'ctpl', '9fad17bddcd97d73759df21ea159337a', '2c9198326f82faa7016f82faf2ff0001', NULL, 'SB/T 10347', '汤料食品生产许可审查规范', '蜂产品审查细则，代用茶审查细则', '糖果生产许可 审查细则', '糖果制品', NULL, 0, 1, 'efcb52155d3eac39015d3efc87b9000a', 'TASKSTATE_EXCUTE', '402880fa599b044801599b647fc40069,402880fa599b044801599b70feb7008c,402880fa599b044801599b8f3aa800dd,402880fa599b044801599b95755500ee', '2017-07-14 10:45:23', 0, NULL, 'efcb52155d3eac39015d3ef7e4450003', 0, '402882e45825853e0158258863b50008', 'efcb52155d3eac39015d3ef334af0001', '马冰峰', '2017-07-17 00:00:00', '江西龙开河健康产业有限公司', '糖果制品-糖果-压片糖果', 'superadmin', '江西龙开河健康产业有限公司', 'efcb52155d3eac39015d3efc86ab0005', '2017-07-17 00:00:00', '3603', '1214735507783680000', '9fad17bddcd97d73759df21ea159337a', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.405');
INSERT INTO `ut_food_check` VALUES ('1214735507808845824', 'ctpl', '92020636e89d0d4e96dbdea4ff79edbe', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GH/T 1091-2014', '汤料食品生产许可审查规范', '蜂产品审查细则，代用茶审查细则', '糖果生产许可 审查细则', '酒类', NULL, 0, 1, 'efcb52155d3eac39015d3efc8940004d', 'TASKSTATE_EXCUTE', '402880fa599b044801599b647fc40069,402880fa599b044801599b70feb7008c,402880fa599b044801599b8f3aa800dd,402880fa599b044801599b95755500ee', '2017-07-14 10:45:23', 0, NULL, 'efcb52155d3eac39015d3ef7e4450003', 0, '402882e45825853e01582588dedf000a', 'efcb52155d3eac39015d3ef334af0001', '马冰峰', '2017-07-17 00:00:00', '江西龙开河健康产业有限公司', '酒类-其他酒-混合类代用茶', 'superadmin', '江西龙开河健康产业有限公司', 'efcb52155d3eac39015d3efc86ab0005', '2017-07-17 00:00:00', '3603', '1214735507817234432', '92020636e89d0d4e96dbdea4ff79edbe', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.414');
INSERT INTO `ut_food_check` VALUES ('1214735507838205952', 'ctpl', 'c5202a548eeb011f07ebaf11cbf9953c', '2c9198326f82faa7016f82faf2ff0001', NULL, 'QJLKH 0005S-2016', '汤料食品生产许可审查规范', '蜂产品审查细则，代用茶审查细则', '糖果生产许可 审查细则', '蜂产品', NULL, 0, 1, 'efcb52155d3eac39015d3efc931b0090', 'TASKSTATE_EXCUTE', '402880fa599b044801599b647fc40069,402880fa599b044801599b70feb7008c,402880fa599b044801599b8f3aa800dd,402880fa599b044801599b95755500ee', '2017-07-14 10:45:26', 0, NULL, 'efcb52155d3eac39015d3ef7e4450003', 0, '402882e45825853e0158258b4c530015', 'efcb52155d3eac39015d3ef334af0001', '马冰峰', '2017-07-17 00:00:00', '江西龙开河健康产业有限公司', '蜂产品-蜂产品制品-蜂产品制品', 'superadmin', '江西龙开河健康产业有限公司', 'efcb52155d3eac39015d3efc86ab0005', '2017-07-17 00:00:00', '3604', '1214735507850788864', 'c5202a548eeb011f07ebaf11cbf9953c', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.421');
INSERT INTO `ut_food_check` VALUES ('1214735507875954688', 'ctpl', 'c02ab9dda52460fdd328798e2e9f88e6', '2c9198326f82faa7016f82faf2ff0001', NULL, 'Q/JLKH 0001S-2016; Q/JLKH 0002S-2016', '汤料食品生产许可审查规范', '蜂产品审查细则，代用茶审查细则', '糖果生产许可 审查细则', '其他食品', NULL, 0, 1, 'efcb52155d3eac39015d3efc986a00d3', 'TASKSTATE_EXCUTE', '402880fa599b044801599b647fc40069,402880fa599b044801599b70feb7008c,402880fa599b044801599b8f3aa800dd,402880fa599b044801599b95755500ee', '2017-07-14 10:45:27', 0, NULL, 'efcb52155d3eac39015d3ef7e4450003', 0, '402882e45825853e0158258cd277001a', 'efcb52155d3eac39015d3ef334af0001', '马冰峰', '2017-07-17 00:00:00', '江西龙开河健康产业有限公司', '其他食品-其他食品-其他食品', 'superadmin', '江西龙开河健康产业有限公司', 'efcb52155d3eac39015d3efc86ab0005', '2017-07-17 00:00:00', '3604', '1214735507875954689', 'c02ab9dda52460fdd328798e2e9f88e6', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.429');
INSERT INTO `ut_food_check` VALUES ('1214735507905314816', 'ctpl', 'ba25d9da9301531627e93643c9d24f47', '2c9198326f82faa7016f82faf2ff0001', NULL, 'QB/T4577-2013', '其他食品甜酒曲', NULL, NULL, '其他食品', NULL, 0, 0, 'efcb52155d4f23a5015d659f10700097', 'TASKSTATE_FINISH', '402880fa599b044801599b95755500ee', '2017-07-21 22:48:29', 3, NULL, 'efcb52155d3eac39015d3ef7e4450003', 0, '402882e45825853e0158258cd277001a', 'efcb52155d4f23a5015d64c7424a0093', '马冰峰', '2017-07-23 00:00:00', '江西寿长微生物技术开发有限公司', '其他食品-其他食品-其他食品', 'superadmin', '江西寿长微生物技术开发有限公司', 'efcb52155d4f23a5015d659f10120095', '2017-07-22 00:00:00', '3604', '1214735507913703424', 'ba25d9da9301531627e93643c9d24f47', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.436');
INSERT INTO `ut_food_check` VALUES ('1214735507934674944', 'ctpl', '48444bf1ba35532cd6cf45775543d1af', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '食用油、油脂及其制品', NULL, 0, 0, 'efcb52155d4f23a5015d67d629cc0127', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad5ace6000c', '2017-07-22 09:07:54', 2, NULL, '5e4c83c55af3083e015af51933880008', 0, '402882e4582569090158257068950003', '402882e658a486300158a52a813000d1', '黄翔', '2017-07-18 00:00:00', 'tes', '食用油、油脂及其制品-食用植物油-食用植物油', 'admin', '江西煌上煌集团食品股份有限公司', 'efcb52155d4f23a5015d64175ffc0008', '2017-06-27 00:00:00', '3604', '1214735507943063552', '48444bf1ba35532cd6cf45775543d1af', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.443');
INSERT INTO `ut_food_check` VALUES ('1214735507972423680', 'ctpl', '0a19ec9a15543771a3bd5d060bed82a9', '2c9198326f82faa7016f82faf2ff0001', NULL, '刚刚', '一样', '干活', 'vv', '调味品', NULL, 0, 1, 'efcb52155d4f23a5015d67d67689016b', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad700c1000f', '2017-07-22 09:08:14', 0, NULL, '5e4c83c55af3083e015af51933880008', 0, '402882e45825690901582570d2cd0004', '402882e658a463770158a472132c0005', '杨涛', '2017-07-11 00:00:00', 'ddd', '调味品-酱油-酿造酱油', 'admin', '江中药业有限公司', 'efcb52155d3eac39015d3f21a532011c', '2017-07-11 00:00:00', '3604', '1214735507980812288', '0a19ec9a15543771a3bd5d060bed82a9', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.452');
INSERT INTO `ut_food_check` VALUES ('1214735508010172416', 'ctpl', '5fa0380df344fb04d0cb81e4300f7945', '2c9198326f82faa7016f82faf2ff0001', NULL, '骨灰盒', '哈哈哈', 'v呵呵', '发骨灰盒', '食用油、油脂及其制品', NULL, 0, 1, 'efcb52155d4f23a5015d67d76b4d01b0', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad5ace6000c', '2017-07-22 09:09:17', 0, NULL, '5e4c83c55af3083e015af51933880008', 0, '402882e4582569090158257068950003', '402882e658a463770158a472132c0005', '唐丽君', '2017-07-26 00:00:00', 'ewwdd', '食用油、油脂及其制品-食用植物油-食用植物油', 'admin', '江中药业有限公司', 'efcb52155d4f23a5015d67d76b2a01ae', '2017-07-12 00:00:00', '3604', '1214735508018561024', '5fa0380df344fb04d0cb81e4300f7945', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.461');
INSERT INTO `ut_food_check` VALUES ('1214735508043726848', 'ctpl', '86f445fc50a630e10a791e23274b249c', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '粮食加工品', NULL, 0, 0, 'efcb52155d8478ea015d849e557c008f', 'TASKSTATE_DISPATCH', '402880fa599abcc401599ace8f330002,402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f', '2017-07-27 23:15:55', 0, NULL, '402882e658a486300158a559172300d9', 0, '402882e4582569090158256ff82a0002', '402882e658a463770158a472132c0005', '赵凯诚', '2017-07-19 00:00:00', 'tddd', '粮食加工品-小麦粉-通用,粮食加工品-小麦粉-专用', 'superadmin', '江中药业有限公司', 'efcb52155d4f23a5015d641a1fac004e', '2017-06-27 00:00:00', '36', '1214735508052115456', '86f445fc50a630e10a791e23274b249c', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.47');
INSERT INTO `ut_food_check` VALUES ('1214735508077281280', 'ctpl', '05331cf3b62506f6737eae47d3c1fab0', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '调味品', NULL, 0, 0, 'efcb52155d8478ea015d849e56b900d3', 'TASKSTATE_DISPATCH', '402880fa599abcc401599ace8f330002,402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f', '2017-07-27 23:15:55', 0, NULL, '402882e658a486300158a559172300d9', 0, '402882e45825690901582570d2cd0004', '402882e658a463770158a472132c0005', '赵凯诚', '2017-07-19 00:00:00', 'tddd', '调味品-酱油-酿造酱油', 'superadmin', '江中药业有限公司', 'efcb52155d4f23a5015d641a1fac004e', '2017-06-27 00:00:00', '36', '1214735508085669888', '05331cf3b62506f6737eae47d3c1fab0', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.477');
INSERT INTO `ut_food_check` VALUES ('1214735508110835712', 'ctpl', 'cbb339c3bc5b8b8978b7536650b4e673', '2c9198326f82faa7016f82faf2ff0001', NULL, 'bhjk', 'uui', 'bhjj', 'ghh', '肉制品', NULL, 0, 1, 'efcb52155d8478ea015d84a017e9011a', 'TASKSTATE_EXCUTE', '402880fa599b044801599b0573fe0000,402880fa599b044801599b06c25f0001', '2017-07-27 23:17:50', 0, NULL, '5e4c83c55af3083e015af51933880008', 0, '402882e45825690901582571666a0005', '402882e658a486300158a52a813000d1', '唐丽君', '2017-07-19 00:00:00', '0717', '肉制品-热加工熟肉制品-熏烧烤肉制品,肉制品-热加工熟肉制品-酱卤肉制品', 'superadmin', '江西煌上煌集团食品股份有限公司', 'efcb52155d8478ea015d84a0176b0117', '2017-07-15 00:00:00', '36', '1214735508127612928', 'cbb339c3bc5b8b8978b7536650b4e673', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.485');
INSERT INTO `ut_food_check` VALUES ('1214735508156973056', 'ctpl', '6e07cc18574155e586ba74c65b9107e4', '2c9198326f82faa7016f82faf2ff0001', NULL, 'GB/T20293-2006', '调味品（半固态调味料）', NULL, NULL, '调味品', NULL, 0, 0, 'efcb52155d99613c015daba6093a006a', 'TASKSTATE_FINISH', '402880fa599abcc401599adb4dbb0018,402880fa599b044801599b795c1d009f', '2017-08-04 13:09:31', 7, NULL, 'efcb52155d99613c015dab4676f10010', 0, '402882e45825690901582570d2cd0004', 'efcb52155d99613c015daba10efd0022', '胡国英', '2017-08-05 00:00:00', '第1次', '调味品-调味料-半固态(酱)调味料', 'jjadmin', '德安农乡缘食品有限公司', 'efcb52155d99613c015daba315560023', '2017-08-05 00:00:00', '3604', '1214735508165361664', '6e07cc18574155e586ba74c65b9107e4', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.496');
INSERT INTO `ut_food_check` VALUES ('1214735508198916096', 'ctpl', '8e3bd6304e4a1d83f1947ac7367ea0fc', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '食品添加剂', NULL, 0, 1, 'efcb52155d99613c015dac43fce8011b', 'TASKSTATE_EXCUTE', '402880fa599b044801599b95be0e00ef', '2017-08-04 16:02:03', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825853e0158258d1f62001b', 'efcb52155d99613c015dac42072b0117', '刘波平', '2017-08-10 00:00:00', '创先精细', '食品添加剂-食品添加剂-食品添加剂产品名称', 'jaadmin', '江西创先精细钙业有限公司', 'efcb52155d99613c015dac43fc9a0119', '2017-08-05 00:00:00', '3608', '1214735508203110400', '8e3bd6304e4a1d83f1947ac7367ea0fc', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.506');
INSERT INTO `ut_food_check` VALUES ('1214735508232470528', 'ctpl', 'f90f174ad6ac7fcbe1f963f0f8b2148e', '2c9198326f82faa7016f82faf2ff0001', NULL, NULL, NULL, NULL, NULL, '食品添加剂', NULL, 0, 1, 'efcb52155d99613c015dac50893001a9', 'TASKSTATE_EXCUTE', '402880fa599b044801599b966d5a00f1,402882e45825853e0158273e8fcf0073', '2017-08-04 16:15:45', 0, NULL, 'efcb52155d99613c015dabcb2f5400f8', 0, '402882e45825853e0158258d1f62001b', 'efcb52155d99613c015dac49c48e015f', '罗斌', '2017-08-10 00:00:00', '华汉', '食品添加剂-食品用香精-复配食品添加剂明细', 'gzadmin', '赣州华汉生物科技有限公司', 'efcb52155d99613c015dac4fe7040163', '2017-08-05 00:00:00', '3607', '1214735508240859136', 'f90f174ad6ac7fcbe1f963f0f8b2148e', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.514');
INSERT INTO `ut_food_check` VALUES ('1214735508261830656', 'ctpl', '7739d1dc201047f2ae1738388bcee0ca', '2c9198326f82faa7016f82faf2ff0001', NULL, '《荞头罐头》QB1400-91', '《罐头》食品生产许可审查细则', NULL, NULL, '罐头', NULL, 0, 1, 'efcb52155d99613c015db1d7fd3702b8', 'TASKSTATE_FINISH', '402880fa599b044801599b5a6f7f004a', '2017-08-05 18:01:48', 0, NULL, 'efcb52155d99613c015db1d0e3210268', 0, '402882e45825853e0158258768e70004', 'efcb52155d99613c015db1bd34a3021c', '万承波', '2017-08-06 00:00:00', '宜春第1次任务', '罐头-果蔬罐头-蔬菜罐头', 'ycadmin', '江西其门堂蔬菜食品有限公司', 'efcb52155d99613c015db1c10a3b021e', '2017-08-06 00:00:00', '3609', '1214735508270219264', '7739d1dc201047f2ae1738388bcee0ca', NULL, NULL, 0, NULL, '2020-01-08 10:28:08.521');
INSERT INTO `ut_food_check` VALUES ('1219887800741003264', 'ctpl', '9dac6d5b5332f85100fb379a830d8441', '4028818a6fcc0bb7016fcc32fae20001', NULL, NULL, NULL, NULL, NULL, '肉制品', NULL, 0, 0, '40288a815deb6cb4015deb70e8cf0006', 'TASKSTATE_DISPATCH', '402880fa599b044801599b13081a0007,402880fa599b044801599b1462ac0008,402880fa599b044801599b16ad36000f,402880fa599b044801599b17218a0011', '2017-08-16 22:27:10', 0, NULL, 'efcb52155d99613c015db1d0e3210268', 0, '402882e45825690901582571666a0005', '402882e658a486300158a52e932100d5', '万承波', '2017-08-22 00:00:00', '12212w1223', '肉制品-发酵肉制品-发酵火腿制品,肉制品-发酵肉制品-发酵灌制品', 'superadmin', '南昌双汇食品有限公司1', '40288a815deb6cb4015deb70e4c10001', '2017-08-23 00:00:00', '36', '1219887802083180544', '9dac6d5b5332f85100fb379a830d8441', NULL, NULL, 0, NULL, '2020-01-22 15:41:30.774');
INSERT INTO `ut_food_check` VALUES ('1219887802188038144', 'ctpl', '3cc68fd64a086f0a034cee7c1c03b0f4', '4028818a6fcc0bb7016fcc32fae20001', NULL, NULL, NULL, NULL, NULL, '乳制品', NULL, 0, 0, '40288a815deb6cb4015deb70ef34004a', 'TASKSTATE_DISPATCH', '402880fa599b044801599b13081a0007,402880fa599b044801599b1462ac0008,402880fa599b044801599b16ad36000f,402880fa599b044801599b17218a0011', '2017-08-16 22:27:11', 0, NULL, 'efcb52155d99613c015db1d0e3210268', 0, '402882e45825690901582571de950006', '402882e658a486300158a52e932100d5', '万承波', '2017-08-22 00:00:00', '122322', '乳制品-液体乳-灭菌乳,乳制品-液体乳-巴氏杀菌乳', 'superadmin', '南昌双汇食品有限公司3', '40288a815deb6cb4015deb70e4c10001', '2017-08-23 00:00:00', '36', '1219887802213203968', '3cc68fd64a086f0a034cee7c1c03b0f4', NULL, NULL, 0, NULL, '2020-01-22 15:41:31.119');
INSERT INTO `ut_food_check` VALUES ('1219887802234175488', 'ctpl', '4ed8ddd2686edf706332e7746857b18d', '4028818a6fcc0bb7016fcc32fae20001', NULL, '1255', 'gjj', 'bjjj', 'hjkkk', '粮食加工品', NULL, 0, 1, '5e4c83c55a45d412015a45f8f587001c', 'TASKSTATE_FINISH', '402880fa599abcc401599ace8f330002,402880fa599abcc401599ad356ca0006,402880fa599abcc401599ad700c1000f', '2017-02-16 16:10:28', 0, NULL, '402882e658a486300158a55b939b00dc', 0, '402882e4582569090158256ff82a0002', '402882e658a486300158a52e222700d4', '武有新', '2017-02-19 00:00:00', '南昌达利食品有限公司12', NULL, 'superadmin', '南昌达利食品有限公司2', '5e4c83c55a45d412015a45f8f55f0018', '2017-02-15 00:00:00', '36', '1219887802250952704', '4ed8ddd2686edf706332e7746857b18d', NULL, NULL, 0, NULL, '2020-01-22 15:41:31.13');
INSERT INTO `ut_food_check` VALUES ('1219887802280312832', 'ctpl', '676a999d06ccb9136d8c666b05c99eeb', '4028818a6fcc0bb7016fcc32fae20001', NULL, 'fggh', 'gjj', 'bjjj', 'hjkkk', '调味品', NULL, 0, 0, '5e4c83c55a45d412015a45f8f5b30060', 'TASKSTATE_FINISH', '402880fa599abcc401599ace8f330002,402880fa599abcc401599ad356ca0006,402880fa599abcc401599ad700c1000f', '2017-02-16 16:10:28', 2, NULL, '402882e658a486300158a55b939b00dc', 0, '402882e45825690901582570d2cd0004', '402882e658a486300158a52e222700d4', '武有新', '2017-02-19 00:00:00', '南昌达利食品有限公司1', NULL, 'superadmin', '南昌达利食品有限公司', '5e4c83c55a45d412015a45f8f55f0018', '2017-02-15 00:00:00', '36', '1219887802288701440', '676a999d06ccb9136d8c666b05c99eeb', NULL, NULL, 0, NULL, '2020-01-22 15:41:31.141');
INSERT INTO `ut_food_check` VALUES ('1219887802318061568', 'ctpl', '38def4a083bbd49fea35ad0237f88a55', '4028818a6fcc0bb7016fcc32fae20001', NULL, NULL, '粮食加工品审查细则', '调味品审查细则', '肉制品审查细则', '粮食加工品', NULL, 0, 0, '5e4c83c55a45d412015a4af3e3c600bc', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f,402880fa599b044801599b0573fe0000', '2017-02-17 15:23:01', 2, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e4582569090158256ff82a0002', '402882e658a486300158a52e932100d5', '刘波平', '2017-02-22 00:00:00', '南昌双汇食品有限公司1', NULL, 'admin', '南昌双汇食品有限公司', '5e4c83c55a45d412015a4af3e3b600b8', '2017-02-16 00:00:00', '36', '1219887802326450176', '38def4a083bbd49fea35ad0237f88a55', NULL, NULL, 0, NULL, '2020-01-22 15:41:31.149');
INSERT INTO `ut_food_check` VALUES ('1219887802355810304', 'ctpl', '46465cea3a59539a68e37ffe7acfff61', '4028818a6fcc0bb7016fcc32fae20001', NULL, NULL, '粮食加工品审查细则', '调味品审查细则', '肉制品审查细则', '调味品', NULL, 0, 1, '5e4c83c55a45d412015a4af3e3dd00ff', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f,402880fa599b044801599b0573fe0000', '2017-02-17 15:23:01', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825690901582570d2cd0004', '402882e658a486300158a52e932100d5', '刘波平', '2017-02-22 00:00:00', '南昌双汇食品有限公司2', NULL, 'admin', '南昌双汇食品有限公司', '5e4c83c55a45d412015a4af3e3b600b8', '2017-02-16 00:00:00', '36', '1219887802364198912', '46465cea3a59539a68e37ffe7acfff61', NULL, NULL, 0, NULL, '2020-01-22 15:41:31.158');
INSERT INTO `ut_food_check` VALUES ('1219887802389364736', 'ctpl', '2d7c7ba98cbb4c4f21075c569ff3ed0d', '4028818a6fcc0bb7016fcc32fae20001', NULL, NULL, '粮食加工品审查细则', '调味品审查细则', '肉制品审查细则', '肉制品', NULL, 0, 1, '5e4c83c55a45d412015a4af3e4760142', 'TASKSTATE_EXCUTE', '402880fa599abcc401599ad068b00004,402880fa599abcc401599ad700c1000f,402880fa599b044801599b0573fe0000', '2017-02-17 15:23:02', 0, NULL, '5e4c83c55a45d412015a4af07dd700b4', 0, '402882e45825690901582571666a0005', '402882e658a486300158a52e932100d5', '刘波平', '2017-02-22 00:00:00', '南昌双汇食品有限公司3', NULL, 'admin', '南昌双汇食品有限公司', '5e4c83c55a45d412015a4af3e3b600b8', '2017-02-16 00:00:00', '36', '1219887802401947648', '2d7c7ba98cbb4c4f21075c569ff3ed0d', NULL, NULL, 0, NULL, '2020-01-22 15:41:31.167');

-- ----------------------------
-- Table structure for wf_cc_order
-- ----------------------------
DROP TABLE IF EXISTS `wf_cc_order`;
CREATE TABLE `wf_cc_order`  (
  `order_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程实例ID',
  `actor_Id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '参与者ID',
  `status` tinyint(1) DEFAULT NULL COMMENT '状态',
  `creator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '发起人',
  `create_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '创建时间',
  `finish_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '完成时间',
  INDEX `IDX_CCORDER_ORDER`(`order_Id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '抄送实例表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wf_hist_order
-- ----------------------------
DROP TABLE IF EXISTS `wf_hist_order`;
CREATE TABLE `wf_hist_order`  (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '主键ID',
  `process_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '流程定义ID',
  `order_State` tinyint(1) NOT NULL COMMENT '状态',
  `creator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '发起人',
  `create_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '发起时间',
  `end_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '完成时间',
  `expire_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '期望完成时间',
  `priority` tinyint(1) DEFAULT NULL COMMENT '优先级',
  `parent_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '父流程ID',
  `order_No` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程实例编号',
  `variable` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '附属变量json存储',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `IDX_HIST_ORDER_PROCESSID`(`process_Id`) USING BTREE,
  INDEX `IDX_HIST_ORDER_NO`(`order_No`) USING BTREE,
  INDEX `FK_HIST_ORDER_PARENTID`(`parent_Id`) USING BTREE,
  CONSTRAINT `wf_hist_order_ibfk_1` FOREIGN KEY (`parent_Id`) REFERENCES `wf_hist_order` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `wf_hist_order_ibfk_2` FOREIGN KEY (`process_Id`) REFERENCES `wf_process` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '历史流程实例表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_hist_order
-- ----------------------------
INSERT INTO `wf_hist_order` VALUES ('0236c0ddb3924e0ca5d116c99fd08643', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-19 14:31:12', NULL, NULL, NULL, NULL, '20200819-14:31:12-567-301', '{\"instanceId\":\"0236c0ddb3924e0ca5d116c99fd08643\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('089913c580c044ccb06eb7c277e7da22', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 16:50:26', '2020-08-25 16:18:20', NULL, NULL, NULL, '20200804-16:50:26-104-116', '{\"instanceId\":\"089913c580c044ccb06eb7c277e7da22\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('0ab18a3c5aa1420fbaaf4a19211de9a2', '9026287ed5a049d498ce9eb3870f9ccd', 1, '123456', '2020-08-05 18:00:16', NULL, NULL, NULL, NULL, '20200805-18:00:16-606-653', '{\"instanceId\":\"0ab18a3c5aa1420fbaaf4a19211de9a2\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('0ea488a5367142689ff7087118f1794c', '9026287ed5a049d498ce9eb3870f9ccd', 1, '123456', '2020-08-20 14:08:27', NULL, NULL, NULL, NULL, '20200820-14:08:27-663-771', '{\"instanceId\":\"0ea488a5367142689ff7087118f1794c\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('1ff8b3f31d32485d9a174e8a657b70e2', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-05 16:36:34', '2020-08-05 16:52:25', NULL, NULL, NULL, '20200805-16:36:34-903-995', '{\"instanceId\":\"1ff8b3f31d32485d9a174e8a657b70e2\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('26cb5a93abde43f2b636bea644f753ca', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-04 16:29:38', NULL, NULL, NULL, NULL, '20200804-16:29:38-196-57', '{\"instanceId\":\"26cb5a93abde43f2b636bea644f753ca\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('27b5c60b24e848c7b816f5209223a4e4', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 16:43:26', '2020-08-25 16:23:16', NULL, NULL, NULL, '20200804-16:43:26-497-939', '{\"instanceId\":\"27b5c60b24e848c7b816f5209223a4e4\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('48d8d014d53f487eb964f2468e9f5813', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-25 16:26:45', NULL, NULL, NULL, NULL, '20200825-16:26:45-999-693', '{\"instanceId\":\"48d8d014d53f487eb964f2468e9f5813\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('545d4ee006894fa5be86d9229629d044', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-05 17:38:35', '2020-08-05 17:53:44', NULL, NULL, NULL, '20200805-17:38:35-812-778', '{\"instanceId\":\"545d4ee006894fa5be86d9229629d044\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('588b55c816944a40ad5ef66686483079', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-20 14:10:25', NULL, NULL, NULL, NULL, '20200820-14:10:25-277-898', '{\"instanceId\":\"588b55c816944a40ad5ef66686483079\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('5bdc8ccec4944b2f84b92b7e9fe9028a', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 17:27:08', '2020-08-25 16:14:57', NULL, NULL, NULL, '20200804-17:27:08-945-883', '{\"instanceId\":\"5bdc8ccec4944b2f84b92b7e9fe9028a\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('5cde5e58920e40d3b66b12cdc77dd217', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-05 16:34:26', '2020-08-05 16:50:04', NULL, NULL, NULL, '20200805-16:34:26-314-924', '{\"instanceId\":\"5cde5e58920e40d3b66b12cdc77dd217\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('61d74294417543cda23dd263525f2ed1', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 17:28:50', '2020-08-25 16:12:45', NULL, NULL, NULL, '20200804-17:28:50-109-486', '{\"instanceId\":\"61d74294417543cda23dd263525f2ed1\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('73f1b45a4f8b4047ba21bc106ab60107', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-04 16:41:33', NULL, NULL, NULL, NULL, '20200804-16:41:33-592-563', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('835014f112674367996b18f526bb8c62', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 17:31:02', '2020-08-25 15:45:42', NULL, NULL, NULL, '20200804-17:31:02-513-952', '{\"instanceId\":\"835014f112674367996b18f526bb8c62\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('87dc60b68c054e89ba7e2ec3cc7bf73c', '9026287ed5a049d498ce9eb3870f9ccd', 1, '123456', '2020-08-05 17:37:49', NULL, NULL, NULL, NULL, '20200805-17:37:49-370-874', '{\"instanceId\":\"87dc60b68c054e89ba7e2ec3cc7bf73c\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('8974958df04d4f409dfb89b00c3a8d69', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-04 16:34:52', NULL, NULL, NULL, NULL, '20200804-16:34:52-749-712', '{\"instanceId\":\"8974958df04d4f409dfb89b00c3a8d69\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('9449f9258f7042729abab9f8ec010c08', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-06 09:04:59', '2020-08-06 09:08:53', NULL, NULL, NULL, '20200806-09:04:59-313-807', '{\"instanceId\":\"9449f9258f7042729abab9f8ec010c08\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('98a4d6bc685d4e26a3aff0ad52e67b66', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 16:49:47', '2020-08-25 16:19:24', NULL, NULL, NULL, '20200804-16:49:47-897-258', '{\"instanceId\":\"98a4d6bc685d4e26a3aff0ad52e67b66\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('99f96de09494412fa625e94ad069fbee', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-04 16:42:07', NULL, NULL, NULL, NULL, '20200804-16:42:07-456-784', '{\"instanceId\":\"99f96de09494412fa625e94ad069fbee\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('a7b94fbdb2b1465b9dbda0d9448dde37', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-19 16:15:14', NULL, NULL, NULL, NULL, '20200819-16:15:14-729-924', '{\"instanceId\":\"a7b94fbdb2b1465b9dbda0d9448dde37\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('b6d36a72f1a14fb99303a416dd9b7d06', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-25 16:27:44', '2020-08-25 16:27:59', NULL, NULL, NULL, '20200825-16:27:44-368-281', '{\"instanceId\":\"b6d36a72f1a14fb99303a416dd9b7d06\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('c368a9151a5e4585bf5a3bc3e4c32d16', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-20 14:25:15', '2020-08-20 15:14:37', NULL, NULL, NULL, '20200820-14:25:15-173-937', '{\"instanceId\":\"c368a9151a5e4585bf5a3bc3e4c32d16\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('d0734dc688af44c28a286edfb4d3a10a', '9026287ed5a049d498ce9eb3870f9ccd', 1, '123456', '2020-08-05 16:39:19', NULL, NULL, NULL, NULL, '20200805-16:39:19-201-802', '{\"instanceId\":\"d0734dc688af44c28a286edfb4d3a10a\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('d108b83596144395a0019f42fdb91ff2', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 16:47:38', '2020-08-25 16:22:42', NULL, NULL, NULL, '20200804-16:47:38-076-601', '{\"instanceId\":\"d108b83596144395a0019f42fdb91ff2\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('d4f4642b4aac4604827d63b5790a417f', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-04 16:37:31', NULL, NULL, NULL, NULL, '20200804-16:37:31-032-296', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('d77cc6eef60a4d7c8ff7dcc1abd6a947', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-05 16:55:17', '2020-08-05 17:37:05', NULL, NULL, NULL, '20200805-16:55:17-114-235', '{\"instanceId\":\"d77cc6eef60a4d7c8ff7dcc1abd6a947\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('d80125f64cbd4571bdf01991d9f3e7d8', '9026287ed5a049d498ce9eb3870f9ccd', 0, '123456', '2020-08-20 16:51:28', '2020-08-20 16:53:01', NULL, NULL, NULL, '20200820-16:51:29-058-710', '{\"instanceId\":\"d80125f64cbd4571bdf01991d9f3e7d8\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_order` VALUES ('e9fa4089f2244cb6903c2eaf9ac6b7de', '9026287ed5a049d498ce9eb3870f9ccd', 1, 'admin', '2020-08-04 16:29:05', NULL, NULL, NULL, NULL, '20200804-16:29:05-735-568', '{\"instanceId\":\"e9fa4089f2244cb6903c2eaf9ac6b7de\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_order` VALUES ('eaf58ab156bf4866a6d7da57717a09d6', '9026287ed5a049d498ce9eb3870f9ccd', 0, 'admin', '2020-08-04 17:28:22', '2020-08-25 16:13:59', NULL, NULL, NULL, '20200804-17:28:22-309-56', '{\"instanceId\":\"eaf58ab156bf4866a6d7da57717a09d6\",\"xtTask.operator\":\"admin\"}');

-- ----------------------------
-- Table structure for wf_hist_task
-- ----------------------------
DROP TABLE IF EXISTS `wf_hist_task`;
CREATE TABLE `wf_hist_task`  (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '主键ID',
  `order_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '流程实例ID',
  `task_Name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务名称',
  `display_Name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务显示名称',
  `task_Type` tinyint(1) NOT NULL COMMENT '任务类型',
  `perform_Type` tinyint(1) DEFAULT NULL COMMENT '参与类型',
  `task_State` tinyint(1) NOT NULL COMMENT '任务状态',
  `operator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务处理人',
  `create_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务创建时间',
  `finish_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务完成时间',
  `expire_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务期望完成时间',
  `action_Url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务处理url',
  `parent_Task_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '父任务ID',
  `variable` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '附属变量json存储',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `IDX_HIST_TASK_ORDER`(`order_Id`) USING BTREE,
  INDEX `IDX_HIST_TASK_TASKNAME`(`task_Name`) USING BTREE,
  INDEX `IDX_HIST_TASK_PARENTTASK`(`parent_Task_Id`) USING BTREE,
  CONSTRAINT `wf_hist_task_ibfk_1` FOREIGN KEY (`order_Id`) REFERENCES `wf_hist_order` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '历史任务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_hist_task
-- ----------------------------
INSERT INTO `wf_hist_task` VALUES ('02278ab52b0b482db65a2c0d03055955', '73f1b45a4f8b4047ba21bc106ab60107', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:41:35', '2020-08-04 16:41:35', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('0a49ae6919ff435093d3f3551e9d5035', '99f96de09494412fa625e94ad069fbee', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 16:42:12', '2020-08-25 16:26:02', NULL, '/workflow/flow/dailyTask/taskApproval', '4da1b596d22b488ea7d7672b10f41860', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('0dec10b143084900879edbb30fee1e04', 'd4f4642b4aac4604827d63b5790a417f', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:38:50', '2020-08-04 16:38:50', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('0f84bb1995cd4db898b131a4b7b6b697', '9449f9258f7042729abab9f8ec010c08', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-06 09:05:00', '2020-08-06 09:08:53', NULL, '/workflow/flow/dailyTask/taskApproval', '2ea8668ced4b47dea072682bf9a08c85', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('1140d6ec62e54219b13395b3f22c88bb', '089913c580c044ccb06eb7c277e7da22', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:50:26', '2020-08-04 16:50:26', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"089913c580c044ccb06eb7c277e7da22\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('1ace33a89a0947c8b92b844a5728e31f', '5bdc8ccec4944b2f84b92b7e9fe9028a', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 17:27:09', '2020-08-25 16:14:56', NULL, '/workflow/flow/dailyTask/taskApproval', '3dbbaeb117da4d66b68b0925e5ebf890', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('1d90b3bf6d484dce96ccf926211d8121', '588b55c816944a40ad5ef66686483079', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-20 14:10:25', '2020-08-20 14:10:25', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"588b55c816944a40ad5ef66686483079\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('1e06029a9c924171b9ceca9a5f81464f', '089913c580c044ccb06eb7c277e7da22', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 16:50:26', '2020-08-25 16:18:20', NULL, '/workflow/flow/dailyTask/taskApproval', '1140d6ec62e54219b13395b3f22c88bb', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('292a3396b51d47299650b8785fdf69ae', '0ab18a3c5aa1420fbaaf4a19211de9a2', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-05 18:00:17', '2020-08-05 18:03:29', NULL, '/workflow/flow/dailyTask/taskApproval', 'c6a9782fdc064085b91226065838e45e', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('2a029bcd26234057a61fe9836e551a89', 'c368a9151a5e4585bf5a3bc3e4c32d16', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-20 14:25:15', '2020-08-20 14:25:15', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"c368a9151a5e4585bf5a3bc3e4c32d16\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('2ea8668ced4b47dea072682bf9a08c85', '9449f9258f7042729abab9f8ec010c08', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-06 09:04:59', '2020-08-06 09:04:59', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"9449f9258f7042729abab9f8ec010c08\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('31212b56994e4b39a7d96527bd77765e', 'd0734dc688af44c28a286edfb4d3a10a', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 16:39:19', '2020-08-05 16:39:39', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d0734dc688af44c28a286edfb4d3a10a\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('323876fbb39142e7a5f9ec44722d0b3d', '0236c0ddb3924e0ca5d116c99fd08643', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-19 14:31:12', '2020-08-19 14:31:12', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"0236c0ddb3924e0ca5d116c99fd08643\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('35bed20d196a41a7a9538301d2cc1ac5', '26cb5a93abde43f2b636bea644f753ca', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:29:38', '2020-08-04 16:29:38', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"26cb5a93abde43f2b636bea644f753ca\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('3b0e589600844ca39dcb790203bc9a51', '835014f112674367996b18f526bb8c62', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 17:31:02', '2020-08-04 17:31:02', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"835014f112674367996b18f526bb8c62\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('3dbbaeb117da4d66b68b0925e5ebf890', '5bdc8ccec4944b2f84b92b7e9fe9028a', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 17:27:08', '2020-08-04 17:27:09', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"5bdc8ccec4944b2f84b92b7e9fe9028a\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('45155937d9f0467e951c5a197d6a567c', '8974958df04d4f409dfb89b00c3a8d69', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:34:52', '2020-08-04 16:34:52', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"8974958df04d4f409dfb89b00c3a8d69\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('4da1b596d22b488ea7d7672b10f41860', '99f96de09494412fa625e94ad069fbee', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:42:07', '2020-08-04 16:42:09', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"99f96de09494412fa625e94ad069fbee\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('4ed1f3d427fd451496a72c8edc68225c', '835014f112674367996b18f526bb8c62', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 17:31:02', '2020-08-25 15:45:41', NULL, '/workflow/flow/dailyTask/taskApproval', '3b0e589600844ca39dcb790203bc9a51', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('52a5860e5b58486aae1dfd357b53e321', '87dc60b68c054e89ba7e2ec3cc7bf73c', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 17:37:49', '2020-08-05 17:37:49', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"87dc60b68c054e89ba7e2ec3cc7bf73c\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('544604ee21e24e4288ff87cca08bbf8f', 'a7b94fbdb2b1465b9dbda0d9448dde37', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-19 16:15:14', '2020-08-19 16:15:15', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"a7b94fbdb2b1465b9dbda0d9448dde37\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('5856a8eed2a74c79bc0343066ce4346e', 'd77cc6eef60a4d7c8ff7dcc1abd6a947', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 16:55:37', '2020-08-05 16:56:09', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d77cc6eef60a4d7c8ff7dcc1abd6a947\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('5f8ca55a60d64c2494f327648a86e4aa', '545d4ee006894fa5be86d9229629d044', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-05 17:38:36', '2020-08-05 17:53:43', NULL, '/workflow/flow/dailyTask/taskApproval', '8d6357b50661414db5e999a3fac667f6', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('690169ff0aa24678b18e7d42881367d2', '27b5c60b24e848c7b816f5209223a4e4', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:43:26', '2020-08-04 16:43:26', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"27b5c60b24e848c7b816f5209223a4e4\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('6c7ce45b27754d9eb6485c139f88a9c5', '1ff8b3f31d32485d9a174e8a657b70e2', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 16:36:46', '2020-08-05 16:37:06', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"1ff8b3f31d32485d9a174e8a657b70e2\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('6fdcae96245b469fb0fe079fac98f656', 'e9fa4089f2244cb6903c2eaf9ac6b7de', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:29:05', '2020-08-04 16:29:05', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"e9fa4089f2244cb6903c2eaf9ac6b7de\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('742e69e84acc48c8bd2b720be388e395', '99f96de09494412fa625e94ad069fbee', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 16:42:12', '2020-08-25 16:26:15', NULL, '/workflow/flow/dailyTask/taskApproval', '4da1b596d22b488ea7d7672b10f41860', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('78e03cf933fa4a95b8ee68661a3410b1', 'd77cc6eef60a4d7c8ff7dcc1abd6a947', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-05 16:56:09', '2020-08-05 17:37:05', NULL, '/workflow/flow/dailyTask/taskApproval', '5856a8eed2a74c79bc0343066ce4346e', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('7ace9553a9d646f3aa9052c72c349e26', 'eaf58ab156bf4866a6d7da57717a09d6', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 17:28:22', '2020-08-04 17:28:22', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"eaf58ab156bf4866a6d7da57717a09d6\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('829becbaa6174d9eb2215c45a7da8146', 'eaf58ab156bf4866a6d7da57717a09d6', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 17:28:22', '2020-08-25 16:13:59', NULL, '/workflow/flow/dailyTask/taskApproval', '7ace9553a9d646f3aa9052c72c349e26', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('85a0768facc042ab8c5ac7634518c53d', 'c368a9151a5e4585bf5a3bc3e4c32d16', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-20 14:25:15', '2020-08-20 15:14:37', NULL, '/workflow/flow/dailyTask/taskApproval', '2a029bcd26234057a61fe9836e551a89', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('8d6357b50661414db5e999a3fac667f6', '545d4ee006894fa5be86d9229629d044', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 17:38:35', '2020-08-05 17:38:36', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"545d4ee006894fa5be86d9229629d044\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('a2f4db5d799e40dba4e7946a4a4a9fab', 'b6d36a72f1a14fb99303a416dd9b7d06', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-25 16:27:45', '2020-08-25 16:27:59', NULL, '/workflow/flow/dailyTask/taskApproval', 'f88f885c43414c149e5996d86bcd98c1', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('ac68332b34c94a6ab4448cf65056196f', 'd108b83596144395a0019f42fdb91ff2', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:47:38', '2020-08-04 16:47:38', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d108b83596144395a0019f42fdb91ff2\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('ad983a8ec8aa422298c5f7a873ff06d8', '98a4d6bc685d4e26a3aff0ad52e67b66', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 16:49:47', '2020-08-04 16:49:47', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"98a4d6bc685d4e26a3aff0ad52e67b66\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('b25e447702c44d328bcaf661dc3489f9', '61d74294417543cda23dd263525f2ed1', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 17:28:50', '2020-08-25 16:12:44', NULL, '/workflow/flow/dailyTask/taskApproval', 'd1d9589c90764454be43d640e5c25992', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('bdcc2523404f48dfb06b976a7a2e7ad0', 'd80125f64cbd4571bdf01991d9f3e7d8', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-20 16:51:31', '2020-08-20 16:53:00', NULL, '/workflow/flow/dailyTask/taskApproval', 'cd16ce1a13f145c39b5c9f5a0f868b18', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('becf502caf4d4e17b5977a97295cf039', '48d8d014d53f487eb964f2468e9f5813', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-25 16:26:46', '2020-08-25 16:26:46', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"48d8d014d53f487eb964f2468e9f5813\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('c6a9782fdc064085b91226065838e45e', '0ab18a3c5aa1420fbaaf4a19211de9a2', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 18:00:16', '2020-08-05 18:00:17', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"0ab18a3c5aa1420fbaaf4a19211de9a2\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('c7135684ca104a0d84a34c3dc18e0533', '5cde5e58920e40d3b66b12cdc77dd217', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-05 16:35:49', '2020-08-05 16:48:09', NULL, '/workflow/flow/dailyTask/taskApproval', 'da3a94b5edff452894856b1d17e4a3d4', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('cb07711a58a549fcb78200f8d012188a', 'd108b83596144395a0019f42fdb91ff2', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 16:47:38', '2020-08-25 16:22:42', NULL, '/workflow/flow/dailyTask/taskApproval', 'ac68332b34c94a6ab4448cf65056196f', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('cd16ce1a13f145c39b5c9f5a0f868b18', 'd80125f64cbd4571bdf01991d9f3e7d8', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-20 16:51:29', '2020-08-20 16:51:29', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d80125f64cbd4571bdf01991d9f3e7d8\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('d1d9589c90764454be43d640e5c25992', '61d74294417543cda23dd263525f2ed1', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-04 17:28:50', '2020-08-04 17:28:50', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"61d74294417543cda23dd263525f2ed1\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');
INSERT INTO `wf_hist_task` VALUES ('d31db5a716ff42e091f87f1973e81270', '98a4d6bc685d4e26a3aff0ad52e67b66', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 16:49:48', '2020-08-25 16:19:24', NULL, '/workflow/flow/dailyTask/taskApproval', 'ad983a8ec8aa422298c5f7a873ff06d8', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('d59864f9c16049f69558259338cf80f2', '1ff8b3f31d32485d9a174e8a657b70e2', 'approval', '任务审批', 0, 0, 0, 'a22edfca51c341a8adf708fabc90af36', '2020-08-05 16:37:49', '2020-08-05 16:52:25', NULL, '/workflow/flow/dailyTask/taskApproval', '6c7ce45b27754d9eb6485c139f88a9c5', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('da3a94b5edff452894856b1d17e4a3d4', '5cde5e58920e40d3b66b12cdc77dd217', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-05 16:34:26', '2020-08-05 16:35:49', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"5cde5e58920e40d3b66b12cdc77dd217\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('ec13d943290449059259ae6f30e8c4d6', '27b5c60b24e848c7b816f5209223a4e4', 'approval', '任务审批', 0, 0, 0, '40288193535929d2015359784df70006', '2020-08-04 16:43:29', '2020-08-25 16:23:15', NULL, '/workflow/flow/dailyTask/taskApproval', '690169ff0aa24678b18e7d42881367d2', '{\"result\":\"agree\"}');
INSERT INTO `wf_hist_task` VALUES ('ec50ed6e4fe54efeb1276a51a54a3b2d', '0ea488a5367142689ff7087118f1794c', 'xtTask', '工作任务', 0, 0, 0, '123456', '2020-08-20 14:08:27', '2020-08-20 14:08:28', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"0ea488a5367142689ff7087118f1794c\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"123456\"}');
INSERT INTO `wf_hist_task` VALUES ('f88f885c43414c149e5996d86bcd98c1', 'b6d36a72f1a14fb99303a416dd9b7d06', 'xtTask', '工作任务', 0, 0, 0, 'admin', '2020-08-25 16:27:44', '2020-08-25 16:27:44', NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"b6d36a72f1a14fb99303a416dd9b7d06\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}');

-- ----------------------------
-- Table structure for wf_hist_task_actor
-- ----------------------------
DROP TABLE IF EXISTS `wf_hist_task_actor`;
CREATE TABLE `wf_hist_task_actor`  (
  `task_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务ID',
  `actor_Id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '参与者ID',
  INDEX `IDX_HIST_TASKACTOR_TASK`(`task_Id`) USING BTREE,
  CONSTRAINT `wf_hist_task_actor_ibfk_1` FOREIGN KEY (`task_Id`) REFERENCES `wf_hist_task` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '历史任务参与者表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_hist_task_actor
-- ----------------------------
INSERT INTO `wf_hist_task_actor` VALUES ('c7135684ca104a0d84a34c3dc18e0533', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('d59864f9c16049f69558259338cf80f2', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('78e03cf933fa4a95b8ee68661a3410b1', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('5f8ca55a60d64c2494f327648a86e4aa', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('292a3396b51d47299650b8785fdf69ae', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('0f84bb1995cd4db898b131a4b7b6b697', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('85a0768facc042ab8c5ac7634518c53d', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('bdcc2523404f48dfb06b976a7a2e7ad0', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_hist_task_actor` VALUES ('4ed1f3d427fd451496a72c8edc68225c', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('b25e447702c44d328bcaf661dc3489f9', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('829becbaa6174d9eb2215c45a7da8146', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('1ace33a89a0947c8b92b844a5728e31f', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('1e06029a9c924171b9ceca9a5f81464f', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('d31db5a716ff42e091f87f1973e81270', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('cb07711a58a549fcb78200f8d012188a', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('ec13d943290449059259ae6f30e8c4d6', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('0a49ae6919ff435093d3f3551e9d5035', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('742e69e84acc48c8bd2b720be388e395', '40288193535929d2015359784df70006');
INSERT INTO `wf_hist_task_actor` VALUES ('a2f4db5d799e40dba4e7946a4a4a9fab', '40288193535929d2015359784df70006');

-- ----------------------------
-- Table structure for wf_order
-- ----------------------------
DROP TABLE IF EXISTS `wf_order`;
CREATE TABLE `wf_order`  (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '主键ID',
  `parent_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '父流程ID',
  `process_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '流程定义ID',
  `creator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '发起人',
  `create_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '发起时间',
  `expire_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '期望完成时间',
  `last_Update_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '上次更新时间',
  `last_Updator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '上次更新人',
  `priority` tinyint(1) DEFAULT NULL COMMENT '优先级',
  `parent_Node_Name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '父流程依赖的节点名称',
  `order_No` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程实例编号',
  `variable` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '附属变量json存储',
  `version` int(11) DEFAULT NULL COMMENT '版本',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `IDX_ORDER_PROCESSID`(`process_Id`) USING BTREE,
  INDEX `IDX_ORDER_NO`(`order_No`) USING BTREE,
  INDEX `FK_ORDER_PARENTID`(`parent_Id`) USING BTREE,
  CONSTRAINT `wf_order_ibfk_1` FOREIGN KEY (`parent_Id`) REFERENCES `wf_order` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `wf_order_ibfk_2` FOREIGN KEY (`process_Id`) REFERENCES `wf_process` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '流程实例表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_order
-- ----------------------------
INSERT INTO `wf_order` VALUES ('0236c0ddb3924e0ca5d116c99fd08643', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-19 14:31:12', NULL, '2020-08-19 14:31:13', 'admin', NULL, NULL, '20200819-14:31:12-567-301', '{\"instanceId\":\"0236c0ddb3924e0ca5d116c99fd08643\",\"xtTask.operator\":\"admin\"}', 1);
INSERT INTO `wf_order` VALUES ('0ab18a3c5aa1420fbaaf4a19211de9a2', NULL, '9026287ed5a049d498ce9eb3870f9ccd', '123456', '2020-08-05 18:00:16', NULL, '2020-08-05 18:00:17', '123456', NULL, NULL, '20200805-18:00:16-606-653', '{\"instanceId\":\"0ab18a3c5aa1420fbaaf4a19211de9a2\",\"xtTask.operator\":\"123456\"}', 1);
INSERT INTO `wf_order` VALUES ('0ea488a5367142689ff7087118f1794c', NULL, '9026287ed5a049d498ce9eb3870f9ccd', '123456', '2020-08-20 14:08:27', NULL, '2020-08-20 14:08:28', '123456', NULL, NULL, '20200820-14:08:27-663-771', '{\"instanceId\":\"0ea488a5367142689ff7087118f1794c\",\"xtTask.operator\":\"123456\"}', 1);
INSERT INTO `wf_order` VALUES ('48d8d014d53f487eb964f2468e9f5813', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-25 16:26:45', NULL, '2020-08-25 16:26:46', 'admin', NULL, NULL, '20200825-16:26:45-999-693', '{\"instanceId\":\"48d8d014d53f487eb964f2468e9f5813\",\"xtTask.operator\":\"admin\"}', 1);
INSERT INTO `wf_order` VALUES ('588b55c816944a40ad5ef66686483079', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-20 14:10:25', NULL, '2020-08-20 14:10:25', 'admin', NULL, NULL, '20200820-14:10:25-277-898', '{\"instanceId\":\"588b55c816944a40ad5ef66686483079\",\"xtTask.operator\":\"admin\"}', 1);
INSERT INTO `wf_order` VALUES ('73f1b45a4f8b4047ba21bc106ab60107', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-04 16:41:33', NULL, '2020-08-04 16:41:35', 'admin', NULL, NULL, '20200804-16:41:33-592-563', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"xtTask.operator\":\"admin\"}', 1);
INSERT INTO `wf_order` VALUES ('87dc60b68c054e89ba7e2ec3cc7bf73c', NULL, '9026287ed5a049d498ce9eb3870f9ccd', '123456', '2020-08-05 17:37:49', NULL, '2020-08-05 17:37:49', '123456', NULL, NULL, '20200805-17:37:49-370-874', '{\"instanceId\":\"87dc60b68c054e89ba7e2ec3cc7bf73c\",\"xtTask.operator\":\"123456\"}', 1);
INSERT INTO `wf_order` VALUES ('99f96de09494412fa625e94ad069fbee', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-04 16:42:07', NULL, '2020-08-25 16:26:15', '40288193535929d2015359784df70006', NULL, NULL, '20200804-16:42:07-456-784', '{\"instanceId\":\"99f96de09494412fa625e94ad069fbee\",\"xtTask.operator\":\"admin\"}', 3);
INSERT INTO `wf_order` VALUES ('a7b94fbdb2b1465b9dbda0d9448dde37', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-19 16:15:14', NULL, '2020-08-19 16:15:15', 'admin', NULL, NULL, '20200819-16:15:14-729-924', '{\"instanceId\":\"a7b94fbdb2b1465b9dbda0d9448dde37\",\"xtTask.operator\":\"admin\"}', 1);
INSERT INTO `wf_order` VALUES ('d0734dc688af44c28a286edfb4d3a10a', NULL, '9026287ed5a049d498ce9eb3870f9ccd', '123456', '2020-08-05 16:39:19', NULL, '2020-08-05 16:39:49', '123456', NULL, NULL, '20200805-16:39:19-201-802', '{\"instanceId\":\"d0734dc688af44c28a286edfb4d3a10a\",\"xtTask.operator\":\"123456\"}', 1);
INSERT INTO `wf_order` VALUES ('d4f4642b4aac4604827d63b5790a417f', NULL, '9026287ed5a049d498ce9eb3870f9ccd', 'admin', '2020-08-04 16:37:31', NULL, '2020-08-04 16:38:50', 'admin', NULL, NULL, '20200804-16:37:31-032-296', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"xtTask.operator\":\"admin\"}', 1);

-- ----------------------------
-- Table structure for wf_process
-- ----------------------------
DROP TABLE IF EXISTS `wf_process`;
CREATE TABLE `wf_process`  (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '主键ID',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程名称',
  `display_Name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程显示名称',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程类型',
  `instance_Url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '实例url',
  `state` tinyint(1) DEFAULT NULL COMMENT '流程是否可用',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin COMMENT '流程模型定义',
  `version` int(11) DEFAULT NULL COMMENT '版本',
  `create_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '创建时间',
  `creator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `IDX_PROCESS_NAME`(`name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '流程定义表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_process
-- ----------------------------
INSERT INTO `wf_process` VALUES ('25fe73fd74f643b2867fdd4711229572', 'leave', '请假流程测试', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\r\n<!--\r\n  ~ /* Copyright 2013-2014 the original author or authors.\r\n  ~  *\r\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\r\n  ~  * you may not use this file except in compliance with the License.\r\n  ~  * You may obtain a copy of the License at\r\n  ~  *\r\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\r\n  ~  *\r\n  ~  * Unless required by applicable law or agreed to in writing, software\r\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\r\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\r\n  ~  * See the License for the specific language governing permissions and\r\n  ~  * limitations under the License.\r\n  ~  */\r\n  -->\r\n\r\n<process displayName=\"请假流程测试\" instanceUrl=\"/workflow/flow/all\" name=\"leave\">\r\n    <start displayName=\"start1\" layout=\"24,124,-1,-1\" name=\"start1\">\r\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\r\n    </start>\r\n    <end displayName=\"end1\" layout=\"570,124,-1,-1\" name=\"end1\"/>\r\n    <task assignee=\"apply.operator\" displayName=\"请假申请\" form=\"/workflow/flow/leave/apply\" layout=\"117,122,-1,-1\" name=\"apply\"\r\n          performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approveDept\"/>\r\n    </task>\r\n    <task assignee=\"approveDept.operator\" displayName=\"部门经理审批\" form=\"/workflow/flow/leave/approveDept\" layout=\"272,122,-1,-1\"\r\n          name=\"approveDept\" performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\r\n    </task>\r\n    <decision displayName=\"decision1\" expr=\"#day &gt; 2 ? \'transition5\' : \'transition4\'\" layout=\"426,124,-1,-1\"\r\n              name=\"decision1\">\r\n        <transition displayName=\"&lt;=2天\" g=\"\" name=\"transition4\" offset=\"0,0\" to=\"end1\"/>\r\n        <transition displayName=\"&gt;2天\" g=\"\" name=\"transition5\" offset=\"0,0\" to=\"approveBoss\"/>\r\n    </decision>\r\n    <task assignee=\"approveBoss.operator\" displayName=\"总经理审批\" form=\"/workflow/flow/leave/approveBoss\" layout=\"404,231,-1,-1\"\r\n          name=\"approveBoss\" performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition6\" offset=\"0,0\" to=\"end1\"/>\r\n    </task>\r\n</process>\r\n', 3, '2020-08-25 11:23:27', NULL);
INSERT INTO `wf_process` VALUES ('3431e5c7200a4c3fb82c2183b9f005e3', 'leave', '请假流程测试', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\r\n<!--\r\n  ~ /* Copyright 2013-2014 the original author or authors.\r\n  ~  *\r\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\r\n  ~  * you may not use this file except in compliance with the License.\r\n  ~  * You may obtain a copy of the License at\r\n  ~  *\r\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\r\n  ~  *\r\n  ~  * Unless required by applicable law or agreed to in writing, software\r\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\r\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\r\n  ~  * See the License for the specific language governing permissions and\r\n  ~  * limitations under the License.\r\n  ~  */\r\n  -->\r\n\r\n<process displayName=\"请假流程测试\" instanceUrl=\"/workflow/flow/all\" name=\"leave\">\r\n    <start displayName=\"start1\" layout=\"24,124,-1,-1\" name=\"start1\">\r\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\r\n    </start>\r\n    <end displayName=\"end1\" layout=\"570,124,-1,-1\" name=\"end1\"/>\r\n    <task assignee=\"apply.operator\" displayName=\"请假申请\" form=\"/workflow/flow/leave/apply\" layout=\"117,122,-1,-1\" name=\"apply\"\r\n          performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approveDept\"/>\r\n    </task>\r\n    <task assignee=\"approveDept.operator\" displayName=\"部门经理审批\" form=\"/workflow/flow/leave/approveDept\" layout=\"272,122,-1,-1\"\r\n          name=\"approveDept\" performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\r\n    </task>\r\n    <decision displayName=\"decision1\" expr=\"#day &gt; 2 ? \'transition5\' : \'transition4\'\" layout=\"426,124,-1,-1\"\r\n              name=\"decision1\">\r\n        <transition displayName=\"&lt;=2天\" g=\"\" name=\"transition4\" offset=\"0,0\" to=\"end1\"/>\r\n        <transition displayName=\"&gt;2天\" g=\"\" name=\"transition5\" offset=\"0,0\" to=\"approveBoss\"/>\r\n    </decision>\r\n    <task assignee=\"approveBoss.operator\" displayName=\"总经理审批\" form=\"/workflow/flow/leave/approveBoss\" layout=\"404,231,-1,-1\"\r\n          name=\"approveBoss\" performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition6\" offset=\"0,0\" to=\"end1\"/>\r\n    </task>\r\n</process>\r\n', 1, '2020-08-19 11:09:51', NULL);
INSERT INTO `wf_process` VALUES ('568ba1de677342fbb0e83f76cc6e2fa6', 'borrow', '借款申请流程', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\r\n<!--\r\n  ~ /* Copyright 2013-2014 the original author or authors.\r\n  ~  *\r\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\r\n  ~  * you may not use this file except in compliance with the License.\r\n  ~  * You may obtain a copy of the License at\r\n  ~  *\r\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\r\n  ~  *\r\n  ~  * Unless required by applicable law or agreed to in writing, software\r\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\r\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\r\n  ~  * See the License for the specific language governing permissions and\r\n  ~  * limitations under the License.\r\n  ~  */\r\n  -->\r\n\r\n<process displayName=\"借款申请流程\" instanceUrl=\"/workflow/flow/all\" name=\"borrow\">\r\n    <start displayName=\"start1\" layout=\"42,118,-1,-1\" name=\"start1\">\r\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\r\n    </start>\r\n    <end displayName=\"end1\" layout=\"479,118,-1,-1\" name=\"end1\"/>\r\n    <task assignee=\"apply.operator\" autoExecute=\"Y\" displayName=\"借款申请\" form=\"/workflow/flow/borrow/apply\" layout=\"126,116,-1,-1\"\r\n          name=\"apply\" performType=\"ANY\" taskType=\"Major\">\r\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approval\"/>\r\n    </task>\r\n    <task assignee=\"approval.operator\" autoExecute=\"Y\" displayName=\"审批\" form=\"/workflow/flow/approval\"\r\n          layout=\"252,116,-1,-1\" name=\"approval\" performType=\"ANY\" taskType=\"Major\">\r\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\r\n    </task>\r\n    <decision displayName=\"decision1\" expr=\"#result\" layout=\"384,118,-1,-1\" name=\"decision1\">\r\n        <transition displayName=\"同意\" g=\"\" name=\"agree\" offset=\"0,0\" to=\"end1\"/>\r\n        <transition displayName=\"不同意\" g=\"408,68;172,68\" name=\"disagree\" offset=\"0,0\" to=\"apply\"/>\r\n    </decision>\r\n</process>\r\n', 3, '2020-08-25 11:23:27', NULL);
INSERT INTO `wf_process` VALUES ('7c634c1b04864aba896b1ca0a02c9fb9', 'leave', '请假流程测试', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n<!--\n  ~ /* Copyright 2013-2014 the original author or authors.\n  ~  *\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\n  ~  * you may not use this file except in compliance with the License.\n  ~  * You may obtain a copy of the License at\n  ~  *\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\n  ~  *\n  ~  * Unless required by applicable law or agreed to in writing, software\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\n  ~  * See the License for the specific language governing permissions and\n  ~  * limitations under the License.\n  ~  */\n  -->\n\n<process displayName=\"请假流程测试\" instanceUrl=\"/workflow/flow/all\" name=\"leave\">\n    <start displayName=\"start1\" layout=\"24,124,-1,-1\" name=\"start1\">\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\n    </start>\n    <end displayName=\"end1\" layout=\"570,124,-1,-1\" name=\"end1\"/>\n    <task assignee=\"apply.operator\" displayName=\"请假申请\" form=\"/workflow/flow/leave/apply\" layout=\"117,122,-1,-1\" name=\"apply\"\n          performType=\"ANY\">\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approveDept\"/>\n    </task>\n    <task assignee=\"approveDept.operator\" displayName=\"部门经理审批\" form=\"/workflow/flow/leave/approveDept\" layout=\"272,122,-1,-1\"\n          name=\"approveDept\" performType=\"ANY\">\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\n    </task>\n    <decision displayName=\"decision1\" expr=\"#day &gt; 2 ? \'transition5\' : \'transition4\'\" layout=\"426,124,-1,-1\"\n              name=\"decision1\">\n        <transition displayName=\"&lt;=2天\" g=\"\" name=\"transition4\" offset=\"0,0\" to=\"end1\"/>\n        <transition displayName=\"&gt;2天\" g=\"\" name=\"transition5\" offset=\"0,0\" to=\"approveBoss\"/>\n    </decision>\n    <task assignee=\"approveBoss.operator\" displayName=\"总经理审批\" form=\"/workflow/flow/leave/approveBoss\" layout=\"404,231,-1,-1\"\n          name=\"approveBoss\" performType=\"ANY\">\n        <transition g=\"\" name=\"transition6\" offset=\"0,0\" to=\"end1\"/>\n    </task>\n</process>\n', 0, '2020-06-12 17:21:32', NULL);
INSERT INTO `wf_process` VALUES ('9026287ed5a049d498ce9eb3870f9ccd', 'workTask', '工作任务流程', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n<process name=\"workTask\" displayName=\"工作任务流程\" instanceUrl=\"/workflow/flow/all\" >\n<start layout=\"35,112,50,50\" name=\"start\" >\n<transition offset=\"1,-8\" to=\"xtTask\" name=\"path12\" displayName=\"path12\" />\n</start>\n<task layout=\"125,111,100,50\" name=\"xtTask\" displayName=\"工作任务\" form=\"/workflow/flow/dailyTask/taskInput\" taskType=\"Major\" performType=\"ANY\" postInterceptors=\"com.mgicode.workflow.interceptor.DailyInterceptor\" autoExecute=\"Y\" >\n<transition offset=\"0,-10\" to=\"approval\" name=\"path13\" displayName=\"path13\" />\n</task>\n<task layout=\"273,112,100,50\" name=\"approval\" displayName=\"任务审批\" form=\"/workflow/flow/dailyTask/taskApproval\" assignee=\"40288193535929d2015359784df70006\" assigneeDisplay=\"管理员\" taskType=\"Major\" performType=\"ANY\" >\n<transition offset=\"0,-10\" to=\"decision1\" name=\"path14\" displayName=\"path14\" />\n</task>\n<decision layout=\"449,110,52,50\" name=\"decision1\" expr=\"#result\" >\n<transition offset=\"0,-10\" to=\"end\" name=\"agree\" displayName=\"同意\" />\n<transition offset=\"0,-10\" to=\"xtTask\"  g=\"477,53;176,50\" name=\"disagree\" displayName=\"不通过\" />\n</decision>\n<end layout=\"569,110,50,50\" name=\"end\" >\n</end>\n</process>', 5, '2020-07-29 14:31:33', NULL);
INSERT INTO `wf_process` VALUES ('a0d205b838a64f09b2b93891e0974900', 'borrow', '借款申请流程', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\r\n<!--\r\n  ~ /* Copyright 2013-2014 the original author or authors.\r\n  ~  *\r\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\r\n  ~  * you may not use this file except in compliance with the License.\r\n  ~  * You may obtain a copy of the License at\r\n  ~  *\r\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\r\n  ~  *\r\n  ~  * Unless required by applicable law or agreed to in writing, software\r\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\r\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\r\n  ~  * See the License for the specific language governing permissions and\r\n  ~  * limitations under the License.\r\n  ~  */\r\n  -->\r\n\r\n<process displayName=\"借款申请流程\" instanceUrl=\"/workflow/flow/all\" name=\"borrow\">\r\n    <start displayName=\"start1\" layout=\"42,118,-1,-1\" name=\"start1\">\r\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\r\n    </start>\r\n    <end displayName=\"end1\" layout=\"479,118,-1,-1\" name=\"end1\"/>\r\n    <task assignee=\"apply.operator\" autoExecute=\"Y\" displayName=\"借款申请\" form=\"/workflow/flow/borrow/apply\" layout=\"126,116,-1,-1\"\r\n          name=\"apply\" performType=\"ANY\" taskType=\"Major\">\r\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approval\"/>\r\n    </task>\r\n    <task assignee=\"approval.operator\" autoExecute=\"Y\" displayName=\"审批\" form=\"/workflow/flow/approval\"\r\n          layout=\"252,116,-1,-1\" name=\"approval\" performType=\"ANY\" taskType=\"Major\">\r\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\r\n    </task>\r\n    <decision displayName=\"decision1\" expr=\"#result\" layout=\"384,118,-1,-1\" name=\"decision1\">\r\n        <transition displayName=\"同意\" g=\"\" name=\"agree\" offset=\"0,0\" to=\"end1\"/>\r\n        <transition displayName=\"不同意\" g=\"408,68;172,68\" name=\"disagree\" offset=\"0,0\" to=\"apply\"/>\r\n    </decision>\r\n</process>\r\n', 2, '2020-08-19 14:27:51', NULL);
INSERT INTO `wf_process` VALUES ('af52fa98e10c41ad8acf4cd21af90e74', 'borrow', '借款申请流程', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\n<process name=\"borrow\" displayName=\"借款申请流程\" instanceUrl=\"/workflow/flow/all\" >\n<start layout=\"42,118,50,50\" name=\"start1\" displayName=\"start1\" >\n<transition offset=\"0,0\" to=\"apply\" name=\"transition1\" />\n</start>\n<end layout=\"479,118,50,50\" name=\"end1\" displayName=\"end1\" >\n</end>\n<task layout=\"126,116,100,50\" name=\"apply\" displayName=\"借款申请\" form=\"/workflow/flow/borrow/apply\" assignee=\"apply.operator\" assigneeDisplay=\"apply.operator\" taskType=\"Major\" performType=\"ANY\" autoExecute=\"Y\" >\n<transition offset=\"0,0\" to=\"approval\" name=\"transition2\" />\n</task>\n<task layout=\"252,116,100,50\" name=\"approval\" displayName=\"审批\" form=\"/workflow/flow/approval\" assignee=\"402882e8586293a0015862b22b3e000c\" taskType=\"Major\" performType=\"ANY\" autoExecute=\"Y\" >\n<transition offset=\"0,0\" to=\"decision1\" name=\"transition3\" />\n</task>\n<decision layout=\"384,118,50,50\" name=\"decision1\" expr=\"#result\" displayName=\"decision1\" >\n<transition offset=\"0,0\" to=\"end1\" name=\"agree\" displayName=\"同意\" />\n<transition offset=\"0,0\" to=\"apply\"  g=\"408,68;172,68\" name=\"disagree\" displayName=\"不同意\" />\n</decision>\n</process>', 0, '2020-06-12 17:21:33', NULL);
INSERT INTO `wf_process` VALUES ('e7fc92561f0b4af3a3428203909d2932', 'leave', '请假流程测试', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\r\n<!--\r\n  ~ /* Copyright 2013-2014 the original author or authors.\r\n  ~  *\r\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\r\n  ~  * you may not use this file except in compliance with the License.\r\n  ~  * You may obtain a copy of the License at\r\n  ~  *\r\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\r\n  ~  *\r\n  ~  * Unless required by applicable law or agreed to in writing, software\r\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\r\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\r\n  ~  * See the License for the specific language governing permissions and\r\n  ~  * limitations under the License.\r\n  ~  */\r\n  -->\r\n\r\n<process displayName=\"请假流程测试\" instanceUrl=\"/workflow/flow/all\" name=\"leave\">\r\n    <start displayName=\"start1\" layout=\"24,124,-1,-1\" name=\"start1\">\r\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\r\n    </start>\r\n    <end displayName=\"end1\" layout=\"570,124,-1,-1\" name=\"end1\"/>\r\n    <task assignee=\"apply.operator\" displayName=\"请假申请\" form=\"/workflow/flow/leave/apply\" layout=\"117,122,-1,-1\" name=\"apply\"\r\n          performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approveDept\"/>\r\n    </task>\r\n    <task assignee=\"approveDept.operator\" displayName=\"部门经理审批\" form=\"/workflow/flow/leave/approveDept\" layout=\"272,122,-1,-1\"\r\n          name=\"approveDept\" performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\r\n    </task>\r\n    <decision displayName=\"decision1\" expr=\"#day &gt; 2 ? \'transition5\' : \'transition4\'\" layout=\"426,124,-1,-1\"\r\n              name=\"decision1\">\r\n        <transition displayName=\"&lt;=2天\" g=\"\" name=\"transition4\" offset=\"0,0\" to=\"end1\"/>\r\n        <transition displayName=\"&gt;2天\" g=\"\" name=\"transition5\" offset=\"0,0\" to=\"approveBoss\"/>\r\n    </decision>\r\n    <task assignee=\"approveBoss.operator\" displayName=\"总经理审批\" form=\"/workflow/flow/leave/approveBoss\" layout=\"404,231,-1,-1\"\r\n          name=\"approveBoss\" performType=\"ANY\">\r\n        <transition g=\"\" name=\"transition6\" offset=\"0,0\" to=\"end1\"/>\r\n    </task>\r\n</process>\r\n', 2, '2020-08-19 14:27:51', NULL);
INSERT INTO `wf_process` VALUES ('f40882641a73448f8dd53cc34cca7a2c', 'borrow', '借款申请流程', NULL, '/workflow/flow/all', 1, '<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>\r\n<!--\r\n  ~ /* Copyright 2013-2014 the original author or authors.\r\n  ~  *\r\n  ~  * Licensed under the Apache License, Version 2.0 (the \"License\");\r\n  ~  * you may not use this file except in compliance with the License.\r\n  ~  * You may obtain a copy of the License at\r\n  ~  *\r\n  ~  *     http://www.apache.org/licenses/LICENSE-2.0\r\n  ~  *\r\n  ~  * Unless required by applicable law or agreed to in writing, software\r\n  ~  * distributed under the License is distributed on an \"AS IS\" BASIS,\r\n  ~  * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.\r\n  ~  * See the License for the specific language governing permissions and\r\n  ~  * limitations under the License.\r\n  ~  */\r\n  -->\r\n\r\n<process displayName=\"借款申请流程\" instanceUrl=\"/workflow/flow/all\" name=\"borrow\">\r\n    <start displayName=\"start1\" layout=\"42,118,-1,-1\" name=\"start1\">\r\n        <transition g=\"\" name=\"transition1\" offset=\"0,0\" to=\"apply\"/>\r\n    </start>\r\n    <end displayName=\"end1\" layout=\"479,118,-1,-1\" name=\"end1\"/>\r\n    <task assignee=\"apply.operator\" autoExecute=\"Y\" displayName=\"借款申请\" form=\"/workflow/flow/borrow/apply\" layout=\"126,116,-1,-1\"\r\n          name=\"apply\" performType=\"ANY\" taskType=\"Major\">\r\n        <transition g=\"\" name=\"transition2\" offset=\"0,0\" to=\"approval\"/>\r\n    </task>\r\n    <task assignee=\"approval.operator\" autoExecute=\"Y\" displayName=\"审批\" form=\"/workflow/flow/approval\"\r\n          layout=\"252,116,-1,-1\" name=\"approval\" performType=\"ANY\" taskType=\"Major\">\r\n        <transition g=\"\" name=\"transition3\" offset=\"0,0\" to=\"decision1\"/>\r\n    </task>\r\n    <decision displayName=\"decision1\" expr=\"#result\" layout=\"384,118,-1,-1\" name=\"decision1\">\r\n        <transition displayName=\"同意\" g=\"\" name=\"agree\" offset=\"0,0\" to=\"end1\"/>\r\n        <transition displayName=\"不同意\" g=\"408,68;172,68\" name=\"disagree\" offset=\"0,0\" to=\"apply\"/>\r\n    </decision>\r\n</process>\r\n', 1, '2020-08-19 11:09:51', NULL);

-- ----------------------------
-- Table structure for wf_surrogate
-- ----------------------------
DROP TABLE IF EXISTS `wf_surrogate`;
CREATE TABLE `wf_surrogate`  (
  `id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '主键ID',
  `process_Name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '流程名称',
  `operator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '授权人',
  `surrogate` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '代理人',
  `odate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作时间',
  `sdate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '开始时间',
  `edate` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结束时间',
  `state` tinyint(1) DEFAULT NULL COMMENT '状态',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `IDX_SURROGATE_OPERATOR`(`operator`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '委托代理表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for wf_task
-- ----------------------------
DROP TABLE IF EXISTS `wf_task`;
CREATE TABLE `wf_task`  (
  `id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '主键ID',
  `order_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '流程实例ID',
  `task_Name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务名称',
  `display_Name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务显示名称',
  `task_Type` tinyint(1) NOT NULL COMMENT '任务类型',
  `perform_Type` tinyint(1) DEFAULT NULL COMMENT '参与类型',
  `operator` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务处理人',
  `create_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务创建时间',
  `finish_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务完成时间',
  `expire_Time` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务期望完成时间',
  `action_Url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '任务处理的url',
  `parent_Task_Id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '父任务ID',
  `variable` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL COMMENT '附属变量json存储',
  `version` tinyint(1) DEFAULT NULL COMMENT '版本',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `IDX_TASK_ORDER`(`order_Id`) USING BTREE,
  INDEX `IDX_TASK_TASKNAME`(`task_Name`) USING BTREE,
  INDEX `IDX_TASK_PARENTTASK`(`parent_Task_Id`) USING BTREE,
  CONSTRAINT `wf_task_ibfk_1` FOREIGN KEY (`order_Id`) REFERENCES `wf_order` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '任务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_task
-- ----------------------------
INSERT INTO `wf_task` VALUES ('097160ec13cd4886b10857c63692bc7e', 'd0734dc688af44c28a286edfb4d3a10a', 'approval', '任务审批', 0, 0, NULL, '2020-08-05 16:39:49', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '31212b56994e4b39a7d96527bd77765e', '{\"instanceId\":\"d0734dc688af44c28a286edfb4d3a10a\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"123456\"}', 0);
INSERT INTO `wf_task` VALUES ('172ddb320c8041708fffa56d5bc088ad', 'a7b94fbdb2b1465b9dbda0d9448dde37', 'approval', '任务审批', 0, 0, NULL, '2020-08-19 16:15:15', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '544604ee21e24e4288ff87cca08bbf8f', '{\"instanceId\":\"a7b94fbdb2b1465b9dbda0d9448dde37\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('22ca6835633b415f80ff90f6fbac17e0', '73f1b45a4f8b4047ba21bc106ab60107', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:41:35', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '02278ab52b0b482db65a2c0d03055955', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('2963bf07516d4d02928a46320d0eed52', '73f1b45a4f8b4047ba21bc106ab60107', 'xtTask', '工作任务', 0, 0, NULL, '2020-08-04 16:41:35', NULL, NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('644e3c2fe36a4b69b111b10e8cf053fc', 'd4f4642b4aac4604827d63b5790a417f', 'xtTask', '工作任务', 0, 0, NULL, '2020-08-04 16:38:50', NULL, NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('7146a123646349f7bf6e4c10a5a72523', '588b55c816944a40ad5ef66686483079', 'approval', '任务审批', 0, 0, NULL, '2020-08-20 14:10:25', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '1d90b3bf6d484dce96ccf926211d8121', '{\"instanceId\":\"588b55c816944a40ad5ef66686483079\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('75824fce80404ab1b33878c49e45d2ee', 'd4f4642b4aac4604827d63b5790a417f', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:40:57', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '0dec10b143084900879edbb30fee1e04', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('7c8397686d144b86a0b919d231eaebc6', '73f1b45a4f8b4047ba21bc106ab60107', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:41:35', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '02278ab52b0b482db65a2c0d03055955', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('845ad0e129724b8c8228bbe47a32b05c', '99f96de09494412fa625e94ad069fbee', 'xtTask', '工作任务', 0, 0, NULL, '2020-08-04 16:42:07', NULL, NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"99f96de09494412fa625e94ad069fbee\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('90f0c5968bb74a77ba03a43ba84178d4', '0236c0ddb3924e0ca5d116c99fd08643', 'approval', '任务审批', 0, 0, NULL, '2020-08-19 14:31:13', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '323876fbb39142e7a5f9ec44722d0b3d', '{\"instanceId\":\"0236c0ddb3924e0ca5d116c99fd08643\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('948b018fdde341bfadd1326a1309d866', '73f1b45a4f8b4047ba21bc106ab60107', 'xtTask', '工作任务', 0, 0, NULL, '2020-08-04 16:41:35', NULL, NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('a550f6de6edf4f3f9bfcecfadb353bf3', '87dc60b68c054e89ba7e2ec3cc7bf73c', 'approval', '任务审批', 0, 0, NULL, '2020-08-05 17:37:49', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '52a5860e5b58486aae1dfd357b53e321', '{\"instanceId\":\"87dc60b68c054e89ba7e2ec3cc7bf73c\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"123456\"}', 0);
INSERT INTO `wf_task` VALUES ('ac10a0e6362e45699ede96e6c953484d', '0ea488a5367142689ff7087118f1794c', 'approval', '任务审批', 0, 0, NULL, '2020-08-20 14:08:28', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', 'ec50ed6e4fe54efeb1276a51a54a3b2d', '{\"instanceId\":\"0ea488a5367142689ff7087118f1794c\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"123456\"}', 0);
INSERT INTO `wf_task` VALUES ('b49fc810b6474d789324af19ccac9fa1', 'd4f4642b4aac4604827d63b5790a417f', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:40:59', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '0dec10b143084900879edbb30fee1e04', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('b6c33cf4698e4e918c6eb0753b3b1e92', '99f96de09494412fa625e94ad069fbee', 'xtTask', '工作任务', 0, 0, NULL, '2020-08-04 16:42:07', NULL, NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"99f96de09494412fa625e94ad069fbee\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('be9092a75955433d963e300e12ccf47e', '48d8d014d53f487eb964f2468e9f5813', 'approval', '任务审批', 0, 0, NULL, '2020-08-25 16:26:46', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', 'becf502caf4d4e17b5977a97295cf039', '{\"instanceId\":\"48d8d014d53f487eb964f2468e9f5813\",\"S-ACTOR\":\"a22edfca51c341a8adf708fabc90af36\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('c6ae47d4097542f38965f728519137d1', '99f96de09494412fa625e94ad069fbee', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:42:12', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '4da1b596d22b488ea7d7672b10f41860', '{\"instanceId\":\"99f96de09494412fa625e94ad069fbee\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('dba3a283f25145e1a462f1cfd60e36e6', 'd4f4642b4aac4604827d63b5790a417f', 'xtTask', '工作任务', 0, 0, NULL, '2020-08-04 16:38:50', NULL, NULL, '/workflow/flow/dailyTask/taskInput', 'start', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"S-ACTOR\":\"\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('e12ca613dfe744ecb03e99f8868d32c5', 'd4f4642b4aac4604827d63b5790a417f', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:40:38', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '0dec10b143084900879edbb30fee1e04', '{\"instanceId\":\"d4f4642b4aac4604827d63b5790a417f\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);
INSERT INTO `wf_task` VALUES ('e37df66d7bd24a58a08f251d55ae0e22', '73f1b45a4f8b4047ba21bc106ab60107', 'approval', '任务审批', 0, 0, NULL, '2020-08-04 16:41:35', NULL, NULL, '/workflow/flow/dailyTask/taskApproval', '02278ab52b0b482db65a2c0d03055955', '{\"instanceId\":\"73f1b45a4f8b4047ba21bc106ab60107\",\"S-ACTOR\":\"40288193535929d2015359784df70006\",\"xtTask.operator\":\"admin\"}', 0);

-- ----------------------------
-- Table structure for wf_task_actor
-- ----------------------------
DROP TABLE IF EXISTS `wf_task_actor`;
CREATE TABLE `wf_task_actor`  (
  `task_Id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '任务ID',
  `actor_Id` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '参与者ID',
  INDEX `IDX_TASKACTOR_TASK`(`task_Id`) USING BTREE,
  CONSTRAINT `wf_task_actor_ibfk_1` FOREIGN KEY (`task_Id`) REFERENCES `wf_task` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '任务参与者表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of wf_task_actor
-- ----------------------------
INSERT INTO `wf_task_actor` VALUES ('e12ca613dfe744ecb03e99f8868d32c5', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('75824fce80404ab1b33878c49e45d2ee', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('b49fc810b6474d789324af19ccac9fa1', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('22ca6835633b415f80ff90f6fbac17e0', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('e37df66d7bd24a58a08f251d55ae0e22', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('7c8397686d144b86a0b919d231eaebc6', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('c6ae47d4097542f38965f728519137d1', '40288193535929d2015359784df70006');
INSERT INTO `wf_task_actor` VALUES ('097160ec13cd4886b10857c63692bc7e', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_task_actor` VALUES ('a550f6de6edf4f3f9bfcecfadb353bf3', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_task_actor` VALUES ('90f0c5968bb74a77ba03a43ba84178d4', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_task_actor` VALUES ('172ddb320c8041708fffa56d5bc088ad', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_task_actor` VALUES ('ac10a0e6362e45699ede96e6c953484d', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_task_actor` VALUES ('7146a123646349f7bf6e4c10a5a72523', 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `wf_task_actor` VALUES ('be9092a75955433d963e300e12ccf47e', 'a22edfca51c341a8adf708fabc90af36');

-- ----------------------------
-- Table structure for wf_workitem
-- ----------------------------
DROP TABLE IF EXISTS `wf_workitem`;
CREATE TABLE `wf_workitem`  (
  `task_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `process_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `process_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `instance_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `parent_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `creator` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_expire_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `order_variable` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_key` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `operator` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_create_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_end_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_expire_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `action_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `task_type` int(11) DEFAULT NULL,
  `perform_type` int(11) DEFAULT NULL,
  `task_variable` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`task_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_app_version
-- ----------------------------
DROP TABLE IF EXISTS `xt_app_version`;
CREATE TABLE `xt_app_version`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `code` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `version_num` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '当前版本号',
  `apk_id` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'apk包Id(ATTID)',
  `bundlejs_id` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'bundlejs文件(ATTID)',
  `pics_ids` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '修改的图片IDS',
  `pics_names` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '修改的图片文件名s',
  `update_reqire` int(11) DEFAULT NULL COMMENT '更新要求',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序',
  `is_now_version` int(11) DEFAULT NULL COMMENT '是否当前版本',
  `is_force` int(11) DEFAULT NULL COMMENT '是否强制更新',
  `is_silent` int(11) DEFAULT NULL COMMENT '是否静默更新',
  `type` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型(DICT)',
  `file_size` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '文件大小',
  `update_desc` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '更新描述',
  `int_version_num` int(11) DEFAULT NULL COMMENT '当前版本号int',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = 'APP版本' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_app_version
-- ----------------------------
INSERT INTO `xt_app_version` VALUES ('0257007702b44b758721d8ae709ccc69', '11111', '111111', '33333', NULL, '', NULL, NULL, 3, NULL, '2020-04-16 16:24:26', NULL, 0, 1, 1, 'APPTYPE_IOS', NULL, '', -1);
INSERT INTO `xt_app_version` VALUES ('402882e45a3ca86c015a3cb7dd8c0001', 'com.foodcheck', 'com.foodcheck', '1.0.1', NULL, '', NULL, NULL, 3, NULL, '2017-02-14 21:02:47', NULL, 0, 1, 1, 'APPTYPE_ANDROID', NULL, '', 2);

-- ----------------------------
-- Table structure for xt_attach
-- ----------------------------
DROP TABLE IF EXISTS `xt_attach`;
CREATE TABLE `xt_attach`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `xt_attach_class_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '附件类型ID',
  `real_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '真实名称',
  `save_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保存名称',
  `save_path` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '保存路径',
  `attach_size` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '附件大小',
  `status` int(11) DEFAULT NULL COMMENT '状态',
  `creator` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `thumbnail_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '缩微图名',
  `phone_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'phonePICName',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_attach_xt_attach_class_id_x`(`xt_attach_class_id`) USING BTREE,
  CONSTRAINT `xt_attach_ibfk_1` FOREIGN KEY (`xt_attach_class_id`) REFERENCES `xt_attach_class` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_attach_ibfk_2` FOREIGN KEY (`xt_attach_class_id`) REFERENCES `xt_attach_class` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '附件' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_attach_class
-- ----------------------------
DROP TABLE IF EXISTS `xt_attach_class`;
CREATE TABLE `xt_attach_class`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '主键',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型名称',
  `description` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '说明',
  `table_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '表名',
  `creator` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '附件类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_attach_sign
-- ----------------------------
DROP TABLE IF EXISTS `xt_attach_sign`;
CREATE TABLE `xt_attach_sign`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `system_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在系统',
  `class_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类名(服务名）',
  `method_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '方法名',
  `description` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '说明',
  `creator` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '附件标识' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_brand
-- ----------------------------
DROP TABLE IF EXISTS `xt_brand`;
CREATE TABLE `xt_brand`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `creator` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '品牌(大分类）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_brand_version
-- ----------------------------
DROP TABLE IF EXISTS `xt_brand_version`;
CREATE TABLE `xt_brand_version`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `brand_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '品牌Id',
  `all_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '型号全名',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '型号名称',
  `brand_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '品牌名称',
  `common_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用类型Id',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `creator` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_brand_version_brand_id_xt_b`(`brand_id`) USING BTREE,
  INDEX `xt_brand_version_common_type_i`(`common_type_id`) USING BTREE,
  CONSTRAINT `xt_brand_version_ibfk_1` FOREIGN KEY (`brand_id`) REFERENCES `xt_brand` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_brand_version_ibfk_2` FOREIGN KEY (`common_type_id`) REFERENCES `xt_common_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_brand_version_ibfk_3` FOREIGN KEY (`brand_id`) REFERENCES `xt_brand` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_brand_version_ibfk_4` FOREIGN KEY (`common_type_id`) REFERENCES `xt_common_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '品牌型号(常见默认值的分类)' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_common_type
-- ----------------------------
DROP TABLE IF EXISTS `xt_common_type`;
CREATE TABLE `xt_common_type`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `pid` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '父ID',
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类编码',
  `typename` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '分类名称',
  `display_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '显示编码',
  `type` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类类型(DICT)',
  `status` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态(DICT)',
  `user_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户ID',
  `remark` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  `sorted_order` int(11) DEFAULT NULL COMMENT '排序号',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `icons` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '显示图标(ATTachId)',
  `mark` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '标识(DICT)',
  `units` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类对象单位（DICTTYPE）',
  `obj_state` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类对象状态（DICTTYPE）',
  `svg_init_data` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT 'SVG图标数据1',
  `svg_select_data` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT 'SVG图标数据2',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '通用分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_common_type
-- ----------------------------
INSERT INTO `xt_common_type` VALUES ('029e5caf0f064906adc62f601f56adf1', 'ca8a4eff1c374a88b7b7bae414139d4d', 'oa', 'OA', NULL, 'COMMYPECLASS_APP', NULL, NULL, '打开oa', 2, NULL, 'f5a939927053bb470173e6976070004a', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('08734c00b74a44fb929f9ba0fd3b480e', 'ccc6246f5dc44d06aa470ffa66df8dc6', '3.4', '专项评价（估）费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('094cf0c7d9434d4da28722874eea9362', '1f618fe851eb4f8981d923de6428606f', 'daka', '上班打卡', NULL, 'COMMYPECLASS_APP', NULL, NULL, 'http://file.blueorigintech.com', 1, NULL, 'f5a939927053bb470173e696918e0048', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('180903a35d6d480e8c8a5e0d9f27455d', '', 'miniprogram', '微信小程序', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('1f618fe851eb4f8981d923de6428606f', '', 'workflow', '工作流程', NULL, 'COMMYPECLASS_APP', NULL, NULL, '', 1, NULL, 'f5a939927053bb470173e17887a10046', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('25a034d8167a4c6ba2e052e06d824764', '65faa4f1a6414906bb8a09b80dd2eb27', '3.1.1', '建设单位（业主）管理费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('2c919829713d8b7101713d95487e0000', '', 'test', 'test002', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, '', 3, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('2c919829713d8b7101713d9597cb0001', '2c919829713d8b7101713d95487e0000', 'test2', 'test22', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, '4', 3, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('2c91982971523023017152a6b32c0000', '402881f25600e13b0156023ebea10015', '123', 'test自动回复', NULL, 'COMMYPECLASS_CONFIG', NULL, '40288193535929d2015359784df70006', NULL, NULL, '2020-04-07 11:19:49', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('2c9198326f7ede5b016f7ee18c1c0001', '', 'dataCompareTemp', '数据比对模板', NULL, 'COMMYPECLASS_TEMPLATE', NULL, NULL, '', 1, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('2c9340c1e0054a40bf79f61ff8e2006a', '402881f25600e13b0156023ebea10015', 'ww0ab729640fbaad0d', '锦路科技企业微信自动回复', NULL, 'COMMYPECLASS_CONFIG', NULL, '40288193535929d2015359784df70006', NULL, NULL, '2020-05-08 15:22:23', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('2f94a6819d4c47599674fcfbb988aa28', '402880eb53ca4ec60153ca5ca4590005', 'fxkj2017token', '方兴科技测试公众号', NULL, 'COMMYPECLASS_CONFIG', NULL, '40288193535929d2015359784df70006', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('402880e5707f247501707f2b754c0001', '', 'sd', 'ds', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('402880eb53ca4ec60153ca5ca4590005', '', 'config-wechat', '微信', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('4028818a703bd13f01703bd3ea3c0001', '', 'commonQR', '默认类型', NULL, 'commonQR', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('402881e96facfafe016fad0f5c080001', '', 'dataCompareTemp011122', '月', NULL, 'COMMYPECLASS_USERDEFINE', NULL, NULL, '', 1, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('402881f25600e13b0156023ebea10015', '402880eb53ca4ec60153ca94106d0015', 'autoReply', '微信公众号自动回复', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, '', NULL, '2016-07-19 16:21:21', '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('487bfe64cade469e85a7fc8c1d386bdc', 'ccc6246f5dc44d06aa470ffa66df8dc6', '3.2', '研究试验费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('4cb76850afec402e99feef0fc0ffb458', '65faa4f1a6414906bb8a09b80dd2eb27', '3.1.4', '设计文件审查费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('65faa4f1a6414906bb8a09b80dd2eb27', 'ccc6246f5dc44d06aa470ffa66df8dc6', '3.1', '建设项目管理费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('693827a06535421d8a677f516536f9a0', '', 'miniprogram_ewm', '小程序体验版的二维码', NULL, 'commonQR', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('6e06b53d2539425595196578e74e116d', '402880eb53ca4ec60153ca5ca4590005', 'qyweixin2020token', '锦路科技企业微信', NULL, 'COMMYPECLASS_CONFIG', NULL, '40288193535929d2015359784df70006', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('7aa2f7c8d17f40d6b4144012ccdbf030', '180903a35d6d480e8c8a5e0d9f27455d', 'fxkj_miniprogram', '锦路科技小程序', NULL, 'COMMYPECLASS_CONFIG', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('7d2d2818fe544e8e814c7777167502d5', '1f618fe851eb4f8981d923de6428606f', 'buka', '补卡申请', NULL, 'COMMYPECLASS_APP', NULL, NULL, 'http://file.blueorigintech.com', 1, NULL, 'f5a939927053bb470173e69711670049', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('83c80166f7424cad8fea840b34b198c3', '', 'defaultType', '默认分类', NULL, 'commonDataset', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('8de68485fbaf4ba9ba828e237de7e1e2', '65faa4f1a6414906bb8a09b80dd2eb27', '3.1.2', '建设项目信息费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('9bf1823ec31e4785b3897ab0940f8cef', 'comm_standard', '1', '1', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('a7b73811df51434fa7e2999ed6f8ec12', 'ccc6246f5dc44d06aa470ffa66df8dc6', '3.3', '建设项目前期工作费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('aeccb4101cc34693abad5ec6885c0515', 'ccc6246f5dc44d06aa470ffa66df8dc6', '3.5', '联合试运转费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('b8a8b3e4b4b347a08c4ae9e7cbe2b875', '402881f25600e13b0156023ebea10015', 'wxd6b5d58fd410d7fc', '方兴科技测试公众号自动回复', NULL, 'COMMYPECLASS_CONFIG', NULL, '40288193535929d2015359784df70006', NULL, NULL, '2020-04-30 08:47:32', NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('ca3bcd8c5dec4f609e7b3c983b37e2bd', 'comm_standard', '3', '3', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('ca8a4eff1c374a88b7b7bae414139d4d', '', 'other', '其他', NULL, 'COMMYPECLASS_APP', NULL, NULL, '', 1, NULL, 'f5a939927053bb470173e6956cce0047', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('ccc6246f5dc44d06aa470ffa66df8dc6', 'comm_standard', '4', '工程建设其他费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('comm_standard', '', 'comm_standard', '默认分类', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('e33cd51b57304f4b98e14e4b642ef76e', '65faa4f1a6414906bb8a09b80dd2eb27', '3.1.3', '工程监理费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('f12b27d5d34d4de6a34e646b8ace53a3', '9bf1823ec31e4785b3897ab0940f8cef', '2', '2', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);
INSERT INTO `xt_common_type` VALUES ('f67e38f9547c46a2a8377c840fc8c9d5', '65faa4f1a6414906bb8a09b80dd2eb27', '3.1.5', '竣工（交工）验收试验检测费', NULL, 'COMMYPECLASS_NEWS', NULL, NULL, '', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for xt_config
-- ----------------------------
DROP TABLE IF EXISTS `xt_config`;
CREATE TABLE `xt_config`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '中文名称',
  `val` varchar(1500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '配置值',
  `common_type_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用类型Id',
  `description` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '详细说明',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '配置编码',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统配置' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_config
-- ----------------------------
INSERT INTO `xt_config` VALUES ('002cc6728ebc41d1bcb46b251924f6ee', 'appId', 'wxdbc55143266e6950', '7aa2f7c8d17f40d6b4144012ccdbf030', '', '2020-04-28 10:38:01', 'admin', -1, 'appId1');
INSERT INTO `xt_config` VALUES ('09518005b69a49288d1f2cdbb51ded66', '进度完成自动计量', '1', '2c919829713d8b7101713d95487e0000', '', '2020-06-11 16:24:33', 'admin', -1, 'processScore11');
INSERT INTO `xt_config` VALUES ('15b716d0aaed404e88088bbc82c55697', 'a', '售前问题？', '2c9340c1e0054a40bf79f61ff8e2006a', '', '2020-05-09 15:36:49', 'admin', -1, 'reply_text6');
INSERT INTO `xt_config` VALUES ('1c37957da3e3440986b3e2e58efa2c0d', '分项质量评定完成自动计量', '1', '2c919829713d8b7101713d95487e0000', '', '2020-06-11 16:23:35', 'admin', -1, 'quatScore1');
INSERT INTO `xt_config` VALUES ('1fc57e98b2404ab3af6ce1556d3164a3', 'authUrlPattern', '/miniprogram/auth-getAttention.do', '7aa2f7c8d17f40d6b4144012ccdbf030', '', '2020-04-29 10:10:42', 'admin', -1, 'authUrlPattern1');
INSERT INTO `xt_config` VALUES ('30e1d4b41cff45fbbf8cfc8a52ea03d9', '123', '123', '402880e5707f247501707f2b754c0001', '', '2020-04-02 15:56:16', 'admin', -1, '0011');
INSERT INTO `xt_config` VALUES ('39df23865e554f648d30b31f358bdeaf', '需授权的地址', '/workflow/flow/dailyTask/*', '2f94a6819d4c47599674fcfbb988aa28', '', '2020-08-05 16:06:01', 'admin', -1, 'authUrlPattern2');
INSERT INTO `xt_config` VALUES ('421863f1ee1c44e89cf79b4225790f5b', '微信公众号访问令牌', '36_WBPCCmv-QkgUlrifoSyWm9SC-E3jZHTfwC-Hi4cYrkkDgo05kiXsmFQZK6Yop2ZXDMeyrPGMo7H9TjB3kCIdcEmVsOIeTzC28b3zmFQXRLewMqKweKtBIIQyhfw5Mvcq6OIi77MbuG4FwdTHVMThAFAIZG', '2f94a6819d4c47599674fcfbb988aa28', NULL, '2020-08-28 15:08:43', 'admin', NULL, 'accessToken');
INSERT INTO `xt_config` VALUES ('4e4fc2788f464d24a4d5b25aa45a93b6', '123', '123', '2c919829713d8b7101713d9597cb0001', '444', '2020-04-03 09:09:20', 'admin', -1, '0031');
INSERT INTO `xt_config` VALUES ('5adc4c8668394a45a0f908b62675ff09', '455', '678', '2c919829713d8b7101713d9597cb0001', '99', '2020-04-03 09:09:35', 'admin', -1, '1231');
INSERT INTO `xt_config` VALUES ('5e367f138ff843febd077b9100ebf141', '微信公众号凭证密钥', 'y4NswGVquJVAGHDLMfsYNbvE5f1digI2IQ1nekDZxbY', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-08 15:22:23', 'admin', NULL, 'appSecret');
INSERT INTO `xt_config` VALUES ('5f72f7fd44e440e894571e64a5ac0466', '每月自动计量的日期', '19', '2c919829713d8b7101713d95487e0000', '', '2020-06-11 16:25:28', 'admin', -1, 'score1');
INSERT INTO `xt_config` VALUES ('8568334d562746ed9db4a9666f80033b', 'secret', 'e94a27c4472729cbb6c074959f22f792', '7aa2f7c8d17f40d6b4144012ccdbf030', '', '2020-04-28 10:38:17', 'admin', -1, 'secret1');
INSERT INTO `xt_config` VALUES ('923079e029cb4755af1f0ddabf6de8e6', '微信公众号凭证', 'ww0ab729640fbaad0d', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-08 15:22:23', 'admin', NULL, 'appId');
INSERT INTO `xt_config` VALUES ('9b50a2ee86bb4479908fe539e7f05cad', 'b', '这是售后问题', 'b8a8b3e4b4b347a08c4ae9e7cbe2b875', '', '2020-04-30 14:14:35', 'admin', -1, 'reply_text4');
INSERT INTO `xt_config` VALUES ('a1f6a10176a8475f88f38a7e69176448', '需要授权的地址', '/wechat/xtGather/*', '2f94a6819d4c47599674fcfbb988aa28', '', '2020-08-28 14:32:51', 'admin', -1, 'authUrlPattern31');
INSERT INTO `xt_config` VALUES ('ad4386e3cefd477f9a4e9fb532ad5105', '微信公众号配置令牌', 'fxkj2017token', '2f94a6819d4c47599674fcfbb988aa28', NULL, '2020-04-30 08:47:32', 'admin', NULL, 'token');
INSERT INTO `xt_config` VALUES ('ae5f07f238e74ba198d5698104c8ee72', '微信公众号类型', 'WECHATTYPE_SERVICE', '2f94a6819d4c47599674fcfbb988aa28', NULL, '2020-04-30 08:47:32', 'admin', NULL, 'wechatType');
INSERT INTO `xt_config` VALUES ('bb3235fd40e44ea08cb9f5f2fb1944ae', '微信公众号访问令牌', 'HQvQ8pnaczvyXW5rgHTjRDgu4BdICmZ1IlVDraT_LD7pt90TTToCG0H2u_kyrTsjvlUZY4g1O_PRe3owc6Su6vIV1gO4wyZzaqdb-pP9lNhZ_0Jv71aYmb7Nxpkre-7c7CzrENkyEcbI5z3FYoQjJJJdIFi2Wt8a0CXMnbDJCpiod1FdHbR7DtseZgOpThpqzL6Q3CFTp-4c8rzGkHYUdQ', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-13 08:53:23', 'admin', NULL, 'accessToken');
INSERT INTO `xt_config` VALUES ('c440873e8e2d44aab407d83d84156569', '微信公众号原始编号', '1000002', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-08 15:22:23', 'admin', NULL, 'originalId');
INSERT INTO `xt_config` VALUES ('ca1c20d695774192a4a69e709094ab50', '微信公众号凭证', 'wxd6b5d58fd410d7fc', '2f94a6819d4c47599674fcfbb988aa28', NULL, '2020-04-30 08:47:32', 'admin', NULL, 'appId');
INSERT INTO `xt_config` VALUES ('cc91596b4480481cb79cde0a61c3c7f6', '微信公众号配置令牌', 'qyweixin2020token', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-08 15:22:23', 'admin', NULL, 'token');
INSERT INTO `xt_config` VALUES ('d6de60bb5a40459db6e5e4653f71ba74', 'a', '这是售前问题', 'b8a8b3e4b4b347a08c4ae9e7cbe2b875', '', '2020-04-30 14:14:17', 'admin', -1, 'reply_text3');
INSERT INTO `xt_config` VALUES ('d74de3c6bc8e436d8cf9c6f93c7b94ce', '004', '005', '2c919829713d8b7101713d9597cb0001', '006', '2020-04-17 09:41:25', 'admin', -1, '0032');
INSERT INTO `xt_config` VALUES ('d7a8e7a0829e4271afe6e17921fcbb86', '微信公众号类型', 'WECHATTYPE_QYWEIXIN', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-08 15:22:23', 'admin', NULL, 'wechatType');
INSERT INTO `xt_config` VALUES ('dcc2554d48304e988eb60d64db9590be', '微信公众号凭证密钥', 'd1b3c407d56f2f87b428bb841c155486', '2f94a6819d4c47599674fcfbb988aa28', NULL, '2020-04-30 08:47:32', 'admin', NULL, 'appSecret');
INSERT INTO `xt_config` VALUES ('efb8ac697eb0478097d556e893e9f760', 'c', '这是其他问题', 'b8a8b3e4b4b347a08c4ae9e7cbe2b875', '', '2020-04-30 14:14:45', 'admin', -1, 'reply_text5');
INSERT INTO `xt_config` VALUES ('fab171b1d17141d7866df1fa2effc9a3', '企业微信的EncodingAESKey', 'PiwSv3IpLqzJq43OBqpGQAdh89GUnhDqm3ds9OemwHU', '6e06b53d2539425595196578e74e116d', NULL, '2020-05-09 16:14:56', 'admin', NULL, 'encodingAESKey');
INSERT INTO `xt_config` VALUES ('fb35b495177f4efcbdbed4b6460fb620', '微信公众号原始编号', 'gh_0a1af2c91619', '2f94a6819d4c47599674fcfbb988aa28', NULL, '2020-04-30 08:47:32', 'admin', NULL, 'originalId');

-- ----------------------------
-- Table structure for xt_country
-- ----------------------------
DROP TABLE IF EXISTS `xt_country`;
CREATE TABLE `xt_country`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '国家编码',
  `all_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '国家全称',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '国家名称',
  `type` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '国家分类（DICT）',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `dnsname` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '国际域名缩写',
  `time_diff` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '时差',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '国家' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_country
-- ----------------------------
INSERT INTO `xt_country` VALUES ('1', '244', 'Angola', '安哥拉', 'COUNTRYTYPE_AFRICA', NULL, NULL, 1, 'AO', '-7');
INSERT INTO `xt_country` VALUES ('10', '247', 'Ascension', '阿森松', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 10, NULL, '-8');
INSERT INTO `xt_country` VALUES ('100', '352', 'Luxembourg', '卢森堡', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 99, 'LU', '-7');
INSERT INTO `xt_country` VALUES ('101', '853', 'Macao', '澳门', 'COUNTRYTYPE_ASIA', NULL, NULL, 100, 'MO', '0');
INSERT INTO `xt_country` VALUES ('102', '261', 'Madagascar', '马达加斯加', 'COUNTRYTYPE_AFRICA', NULL, NULL, 101, 'MG', '-5');
INSERT INTO `xt_country` VALUES ('103', '265', 'Malawi', '马拉维', 'COUNTRYTYPE_AFRICA', NULL, NULL, 102, 'MW', '-6');
INSERT INTO `xt_country` VALUES ('104', '60', 'Malaysia', '马来西亚', 'COUNTRYTYPE_ASIA', NULL, NULL, 103, 'MY', '-0.5');
INSERT INTO `xt_country` VALUES ('105', '960', 'Maldives', '马尔代夫', 'COUNTRYTYPE_ASIA', NULL, NULL, 104, 'MV', '-7');
INSERT INTO `xt_country` VALUES ('106', '223', 'Mali', '马里', 'COUNTRYTYPE_AFRICA', NULL, NULL, 105, 'ML', '-8');
INSERT INTO `xt_country` VALUES ('107', '356', 'Malta', '马耳他', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 106, 'MT', '-7');
INSERT INTO `xt_country` VALUES ('108', '1670', 'Mariana Is', '马里亚那群岛', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 107, NULL, '+1');
INSERT INTO `xt_country` VALUES ('109', '596', 'Martinique', '马提尼克', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 108, NULL, '-12');
INSERT INTO `xt_country` VALUES ('11', '61', 'Australia', '澳大利亚', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 11, 'AU', '+2');
INSERT INTO `xt_country` VALUES ('110', '230', 'Mauritius', '毛里求斯', 'COUNTRYTYPE_AFRICA', NULL, NULL, 109, 'MU', '-4');
INSERT INTO `xt_country` VALUES ('111', '52', 'Mexico', '墨西哥', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 110, 'MX', '-15');
INSERT INTO `xt_country` VALUES ('112', '373', 'Moldova Republic of', '摩尔多瓦', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 111, 'MD', '-5');
INSERT INTO `xt_country` VALUES ('113', '377', 'Monaco', '摩纳哥', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 112, 'MC', '-7');
INSERT INTO `xt_country` VALUES ('114', '976', 'Mongolia', '蒙古', 'COUNTRYTYPE_ASIA', NULL, NULL, 113, 'MN', '0');
INSERT INTO `xt_country` VALUES ('115', '1664', 'Montserrat Is', '蒙特塞拉特岛', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 114, 'MS', '-12');
INSERT INTO `xt_country` VALUES ('116', '212', 'Morocco', '摩洛哥', 'COUNTRYTYPE_AFRICA', NULL, NULL, 115, 'MA', '-6');
INSERT INTO `xt_country` VALUES ('117', '258', 'Mozambique', '莫桑比克', 'COUNTRYTYPE_AFRICA', NULL, NULL, 116, 'MZ', '-6');
INSERT INTO `xt_country` VALUES ('118', '264', 'Namibia', '纳米比亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 117, 'NA', '-7');
INSERT INTO `xt_country` VALUES ('119', '674', 'Nauru', '瑙鲁', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 118, 'NR', '+4');
INSERT INTO `xt_country` VALUES ('12', '43', 'Austria', '奥地利', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 12, 'AT', '-7');
INSERT INTO `xt_country` VALUES ('120', '977', 'Nepal', '尼泊尔', 'COUNTRYTYPE_ASIA', NULL, NULL, 119, 'NP', '-2.3');
INSERT INTO `xt_country` VALUES ('121', '599', 'Netheriands Antilles', '荷属安的列斯', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 120, NULL, '-12');
INSERT INTO `xt_country` VALUES ('122', '31', 'Netherlands', '荷兰', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 121, 'NL', '-7');
INSERT INTO `xt_country` VALUES ('123', '64', 'NewZealand', '新西兰', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 122, 'NZ', '+4');
INSERT INTO `xt_country` VALUES ('124', '505', 'Nicaragua', '尼加拉瓜', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 123, 'NI', '-14');
INSERT INTO `xt_country` VALUES ('125', '227', 'Niger', '尼日尔', 'COUNTRYTYPE_AFRICA', NULL, NULL, 124, 'NE', '-8');
INSERT INTO `xt_country` VALUES ('126', '234', 'Nigeria', '尼日利亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 125, 'NG', '-7');
INSERT INTO `xt_country` VALUES ('127', '850', 'North Korea', '朝鲜', 'COUNTRYTYPE_ASIA', NULL, NULL, 126, 'KP', '+1');
INSERT INTO `xt_country` VALUES ('128', '47', 'Norway', '挪威', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 127, 'NO', '-7');
INSERT INTO `xt_country` VALUES ('129', '968', 'Oman', '阿曼', 'COUNTRYTYPE_ASIA', NULL, NULL, 128, 'OM', '-4');
INSERT INTO `xt_country` VALUES ('13', '994', 'Azerbaijan', '阿塞拜疆', 'COUNTRYTYPE_ASIA', NULL, NULL, 13, 'AZ', '-5');
INSERT INTO `xt_country` VALUES ('130', '92', 'Pakistan', '巴基斯坦', 'COUNTRYTYPE_ASIA', NULL, NULL, 129, 'PK', '-2.3');
INSERT INTO `xt_country` VALUES ('131', '507', 'Panama', '巴拿马', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 130, 'PA', '-13');
INSERT INTO `xt_country` VALUES ('132', '675', 'Papua New Cuinea', '巴布亚新几内亚', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 131, 'PG', '+2');
INSERT INTO `xt_country` VALUES ('133', '595', 'Paraguay', '巴拉圭', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 132, 'PY', '-12');
INSERT INTO `xt_country` VALUES ('134', '51', 'Peru', '秘鲁', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 133, 'PE', '-13');
INSERT INTO `xt_country` VALUES ('135', '63', 'Philippines', '菲律宾', 'COUNTRYTYPE_ASIA', NULL, NULL, 134, 'PH', '0');
INSERT INTO `xt_country` VALUES ('136', '48', 'Poland', '波兰', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 135, 'PL', '-7');
INSERT INTO `xt_country` VALUES ('137', '689', 'French Polynesia', '法属玻利尼西亚', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 136, 'PF', '+3');
INSERT INTO `xt_country` VALUES ('138', '351', 'Portugal', '葡萄牙', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 137, 'PT', '-8');
INSERT INTO `xt_country` VALUES ('139', '1787', 'PuertoRico', '波多黎各', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 138, 'PR', '-12');
INSERT INTO `xt_country` VALUES ('14', '1242', 'Bahamas', '巴哈马', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 14, 'BS', '-13');
INSERT INTO `xt_country` VALUES ('140', '974', 'Qatar', '卡塔尔', 'COUNTRYTYPE_ASIA', NULL, NULL, 139, 'QA', '-5');
INSERT INTO `xt_country` VALUES ('141', '262', 'Reunion', '留尼旺', 'COUNTRYTYPE_AFRICA', NULL, NULL, 140, NULL, '-4');
INSERT INTO `xt_country` VALUES ('142', '40', 'Romania', '罗马尼亚', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 141, 'RO', '-6');
INSERT INTO `xt_country` VALUES ('143', '7', 'Russia', '俄罗斯', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 142, 'RU', '-5');
INSERT INTO `xt_country` VALUES ('144', '1758', 'Saint Lueia', '圣卢西亚', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 143, 'LC', '-12');
INSERT INTO `xt_country` VALUES ('145', '1784', 'Saint Vincent', '圣文森特岛', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 144, 'VC', '-12');
INSERT INTO `xt_country` VALUES ('146', '684', 'Samoa Eastern', '东萨摩亚(美)', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 145, NULL, '-19');
INSERT INTO `xt_country` VALUES ('147', '685', 'Samoa Western', '西萨摩亚', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 146, NULL, '-19');
INSERT INTO `xt_country` VALUES ('148', '378', 'San Marino', '圣马力诺', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 147, 'SM', '-7');
INSERT INTO `xt_country` VALUES ('149', '239', 'Sao Tome and Principe', '圣多美和普林西比', 'COUNTRYTYPE_AFRICA', NULL, NULL, 148, 'ST', '-8');
INSERT INTO `xt_country` VALUES ('15', '973', 'Bahrain', '巴林', 'COUNTRYTYPE_ASIA', NULL, NULL, 15, 'BH', '-5');
INSERT INTO `xt_country` VALUES ('150', '966', 'Saudi Arabia', '沙特阿拉伯', 'COUNTRYTYPE_ASIA', NULL, NULL, 149, 'SA', '-5');
INSERT INTO `xt_country` VALUES ('151', '221', 'Senegal', '塞内加尔', 'COUNTRYTYPE_AFRICA', NULL, NULL, 150, 'SN', '-8');
INSERT INTO `xt_country` VALUES ('152', '248', 'Seychelles', '塞舌尔', 'COUNTRYTYPE_AFRICA', NULL, NULL, 151, 'SC', '-4');
INSERT INTO `xt_country` VALUES ('153', '232', 'Sierra Leone', '塞拉利昂', 'COUNTRYTYPE_AFRICA', NULL, NULL, 152, 'SL', '-8');
INSERT INTO `xt_country` VALUES ('154', '65', 'Singapore', '新加坡', 'COUNTRYTYPE_ASIA', NULL, NULL, 153, 'SG', '+0.3');
INSERT INTO `xt_country` VALUES ('155', '421', 'Slovakia', '斯洛伐克', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 154, 'SK', '-7');
INSERT INTO `xt_country` VALUES ('156', '386', 'Slovenia', '斯洛文尼亚', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 155, 'SI', '-7');
INSERT INTO `xt_country` VALUES ('157', '677', 'Solomon Is', '所罗门群岛', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 156, 'SB', '+3');
INSERT INTO `xt_country` VALUES ('158', '252', 'Somali', '索马里', 'COUNTRYTYPE_AFRICA', NULL, NULL, 157, 'SO', '-5');
INSERT INTO `xt_country` VALUES ('159', '27', 'South Africa', '南非', 'COUNTRYTYPE_AFRICA', NULL, NULL, 158, 'ZA', '-6');
INSERT INTO `xt_country` VALUES ('16', '880', 'Bangladesh', '孟加拉国', 'COUNTRYTYPE_ASIA', NULL, NULL, 16, 'BD', '-2');
INSERT INTO `xt_country` VALUES ('160', '34', 'Spain', '西班牙', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 159, 'ES', '-8');
INSERT INTO `xt_country` VALUES ('161', '94', 'Sri Lanka', '斯里兰卡', 'COUNTRYTYPE_ASIA', NULL, NULL, 160, 'LK', '0');
INSERT INTO `xt_country` VALUES ('162', '1758', 'St Lucia', '圣卢西亚', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 161, 'LC', '-12');
INSERT INTO `xt_country` VALUES ('163', '1784', 'St Vincent', '圣文森特', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 162, 'VC', '-12');
INSERT INTO `xt_country` VALUES ('164', '249', 'Sudan', '苏丹', 'COUNTRYTYPE_AFRICA', NULL, NULL, 163, 'SD', '-6');
INSERT INTO `xt_country` VALUES ('165', '597', 'Suriname', '苏里南', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 164, 'SR', '-11.3');
INSERT INTO `xt_country` VALUES ('166', '268', 'Swaziland', '斯威士兰', 'COUNTRYTYPE_AFRICA', NULL, NULL, 165, 'SZ', '-6');
INSERT INTO `xt_country` VALUES ('167', '46', 'Sweden', '瑞典', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 166, 'SE', '-7');
INSERT INTO `xt_country` VALUES ('168', '41', 'Switzerland', '瑞士', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 167, 'CH', '-7');
INSERT INTO `xt_country` VALUES ('169', '963', 'Syria', '叙利亚', 'COUNTRYTYPE_ASIA', NULL, NULL, 168, 'SY', '-6');
INSERT INTO `xt_country` VALUES ('17', '1246', 'Barbados', '巴巴多斯', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 17, 'BB', '-12');
INSERT INTO `xt_country` VALUES ('170', '886', 'Taiwan', '台湾省', 'COUNTRYTYPE_ASIA', NULL, NULL, 169, 'TW', '0');
INSERT INTO `xt_country` VALUES ('171', '992', 'Tajikstan', '塔吉克斯坦', 'COUNTRYTYPE_ASIA', NULL, NULL, 170, 'TJ', '-5');
INSERT INTO `xt_country` VALUES ('172', '255', 'Tanzania', '坦桑尼亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 171, 'TZ', '-5');
INSERT INTO `xt_country` VALUES ('173', '66', 'Thailand', '泰国', 'COUNTRYTYPE_ASIA', NULL, NULL, 172, 'TH', '-1');
INSERT INTO `xt_country` VALUES ('174', '228', 'Togo', '多哥', 'COUNTRYTYPE_AFRICA', NULL, NULL, 173, 'TG', '-8');
INSERT INTO `xt_country` VALUES ('175', '676', 'Tonga', '汤加', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 174, 'TO', '+4');
INSERT INTO `xt_country` VALUES ('176', '1809', 'Trinidad and Tobago', '特立尼达和多巴哥', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 175, 'TT', '-12');
INSERT INTO `xt_country` VALUES ('177', '216', 'Tunisia', '突尼斯', 'COUNTRYTYPE_AFRICA', NULL, NULL, 176, 'TN', '-7');
INSERT INTO `xt_country` VALUES ('178', '90', 'Turkey', '土耳其', 'COUNTRYTYPE_ASIA', NULL, NULL, 177, 'TR', '-6');
INSERT INTO `xt_country` VALUES ('179', '993', 'Turkmenistan', '土库曼斯坦', 'COUNTRYTYPE_ASIA', NULL, NULL, 178, 'TM', '-5');
INSERT INTO `xt_country` VALUES ('18', '375', 'Belarus', '白俄罗斯', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 18, 'BY', '-6');
INSERT INTO `xt_country` VALUES ('180', '256', 'Uganda', '乌干达', 'COUNTRYTYPE_AFRICA', NULL, NULL, 179, 'UG', '-5');
INSERT INTO `xt_country` VALUES ('181', '380', 'Ukraine', '乌克兰', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 180, 'UA', '-5');
INSERT INTO `xt_country` VALUES ('182', '971', 'United Arab Emirates', '阿拉伯联合酋长国', 'COUNTRYTYPE_ASIA', NULL, NULL, 181, 'AE', '-4');
INSERT INTO `xt_country` VALUES ('183', '44', 'United Kiongdom', '英国', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 182, 'GB', '-8');
INSERT INTO `xt_country` VALUES ('184', '1', 'UnUnited States of America', '美国', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 183, 'US', '-13');
INSERT INTO `xt_country` VALUES ('185', '598', 'Uruguay', '乌拉圭', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 184, 'UY', '-10.3');
INSERT INTO `xt_country` VALUES ('186', '233', 'Uzbekistan', '乌兹别克斯坦', 'COUNTRYTYPE_ASIA', NULL, NULL, 185, 'UZ', '-5');
INSERT INTO `xt_country` VALUES ('187', '58', 'Venezuela', '委内瑞拉', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 186, 'VE', '-12.3');
INSERT INTO `xt_country` VALUES ('188', '84', 'Vietnam', '越南', 'COUNTRYTYPE_ASIA', NULL, NULL, 187, 'VN', '-1');
INSERT INTO `xt_country` VALUES ('189', '967', 'Yemen', '也门', 'COUNTRYTYPE_ASIA', NULL, NULL, 188, 'YE', '-5');
INSERT INTO `xt_country` VALUES ('19', '32', 'Belgium', '比利时', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 19, 'BE', '-7');
INSERT INTO `xt_country` VALUES ('190', '381', 'Yugoslavia', '南斯拉夫', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 189, 'YU', '-7');
INSERT INTO `xt_country` VALUES ('191', '27', 'South Africa', '南非', 'COUNTRYTYPE_AFRICA', NULL, NULL, 190, 'ZA', '+2');
INSERT INTO `xt_country` VALUES ('192', '263', 'Zimbabwe', '津巴布韦', 'COUNTRYTYPE_AFRICA', NULL, NULL, 191, 'ZW', '-6');
INSERT INTO `xt_country` VALUES ('193', '243', 'Zaire', '扎伊尔', 'COUNTRYTYPE_AFRICA', NULL, NULL, 192, 'ZR', '-7');
INSERT INTO `xt_country` VALUES ('2', '93', 'Afghanistan', '阿富汗', 'COUNTRYTYPE_ASIA', NULL, NULL, 2, 'AF', '0');
INSERT INTO `xt_country` VALUES ('20', '501', 'Belize', '伯利兹', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 20, 'BZ', '-14');
INSERT INTO `xt_country` VALUES ('21', '229', 'Benin', '贝宁', 'COUNTRYTYPE_AFRICA', NULL, NULL, 21, 'BJ', '-7');
INSERT INTO `xt_country` VALUES ('22', '1441', 'BermudaIs', '百慕大群岛', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 22, 'BM', '-12');
INSERT INTO `xt_country` VALUES ('23', '591', 'Bolivia', '玻利维亚', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 23, 'BO', '-12');
INSERT INTO `xt_country` VALUES ('24', '267', 'Botswana', '博茨瓦纳', 'COUNTRYTYPE_AFRICA', NULL, NULL, 24, 'BW', '-6');
INSERT INTO `xt_country` VALUES ('25', '55', 'Brazil', '巴西', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 25, 'BR', '-11');
INSERT INTO `xt_country` VALUES ('26', '673', 'Brunei', '文莱', 'COUNTRYTYPE_ASIA', NULL, NULL, 26, 'BN', '0');
INSERT INTO `xt_country` VALUES ('27', '359', 'Bulgaria', '保加利亚', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 27, 'BG', '-6');
INSERT INTO `xt_country` VALUES ('28', '226', 'Burkina-faso', '布基纳法索', 'COUNTRYTYPE_AFRICA', NULL, NULL, 28, 'BF', '-8');
INSERT INTO `xt_country` VALUES ('29', '95', 'Burma', '缅甸', 'COUNTRYTYPE_ASIA', NULL, NULL, 29, 'MM', '-1.3');
INSERT INTO `xt_country` VALUES ('3', '355', 'Albania', '阿尔巴尼亚', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 3, 'AL', '-7');
INSERT INTO `xt_country` VALUES ('30', '257', 'Burundi', '布隆迪', 'COUNTRYTYPE_AFRICA', NULL, NULL, 30, 'BI', '-6');
INSERT INTO `xt_country` VALUES ('31', '237', 'Cameroon', '喀麦隆', 'COUNTRYTYPE_AFRICA', NULL, NULL, 31, 'CM', '-7');
INSERT INTO `xt_country` VALUES ('32', '1', 'Canada', '加拿大', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 32, 'CA', '-13');
INSERT INTO `xt_country` VALUES ('33', '1345', 'Cayman Is', '开曼群岛', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 33, NULL, '-13');
INSERT INTO `xt_country` VALUES ('34', '236', 'Central African Republic', '中非共和国', 'COUNTRYTYPE_AFRICA', NULL, NULL, 34, 'CF', '-7');
INSERT INTO `xt_country` VALUES ('35', '235', 'Chad', '乍得', 'COUNTRYTYPE_AFRICA', NULL, NULL, 35, 'TD', '-7');
INSERT INTO `xt_country` VALUES ('36', '56', 'Chile', '智利', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 36, 'CL', '-13');
INSERT INTO `xt_country` VALUES ('37', '86', 'China', '中国', 'COUNTRYTYPE_CHINA', NULL, NULL, 37, 'CN', '0');
INSERT INTO `xt_country` VALUES ('38', '57', 'Colombia', '哥伦比亚', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 38, 'CO', '0');
INSERT INTO `xt_country` VALUES ('39', '242', 'Congo', '刚果', 'COUNTRYTYPE_AFRICA', NULL, NULL, 39, 'CG', '-7');
INSERT INTO `xt_country` VALUES ('4', '213', 'Algeria', '阿尔及利亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 4, 'DZ', '-8');
INSERT INTO `xt_country` VALUES ('40', '682', 'Cook Is', '库克群岛', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 40, 'CK', '-18.3');
INSERT INTO `xt_country` VALUES ('41', '506', 'Costa Rica', '哥斯达黎加', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 41, 'CR', '-14');
INSERT INTO `xt_country` VALUES ('42', '53', 'Cuba', '古巴', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 42, 'CU', '-13');
INSERT INTO `xt_country` VALUES ('43', '357', 'Cyprus', '塞浦路斯', 'COUNTRYTYPE_ASIA', NULL, NULL, 43, 'CY', '-6');
INSERT INTO `xt_country` VALUES ('44', '420', 'Czech Republic', '捷克', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 44, 'CZ', '-7');
INSERT INTO `xt_country` VALUES ('45', '45', 'Denmark', '丹麦', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 45, 'DK', '-7');
INSERT INTO `xt_country` VALUES ('46', '253', 'Djibouti', '吉布提', 'COUNTRYTYPE_AFRICA', NULL, NULL, 46, 'DJ', '-5');
INSERT INTO `xt_country` VALUES ('47', '1890', 'Dominica Rep', '多米尼加共和国', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 47, 'DO', '-13');
INSERT INTO `xt_country` VALUES ('48', '593', 'Ecuador', '厄瓜多尔', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 48, 'EC', '-13');
INSERT INTO `xt_country` VALUES ('49', '20', 'Egypt', '埃及', 'COUNTRYTYPE_AFRICA', NULL, NULL, 49, 'EG', '-6');
INSERT INTO `xt_country` VALUES ('5', '376', 'Andorra', '安道尔共和国', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 5, 'AD', '-8');
INSERT INTO `xt_country` VALUES ('50', '503', 'EISalvador', '萨尔瓦多', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 50, 'SV', '-14');
INSERT INTO `xt_country` VALUES ('51', '372', 'Estonia', '爱沙尼亚', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 51, 'EE', '-5');
INSERT INTO `xt_country` VALUES ('52', '251', 'Ethiopia', '埃塞俄比亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 52, 'ET', '-5');
INSERT INTO `xt_country` VALUES ('53', '679', 'Fiji', '斐济', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 53, 'FJ', '+4');
INSERT INTO `xt_country` VALUES ('54', '358', 'Finland', '芬兰', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 54, 'FI', '-6');
INSERT INTO `xt_country` VALUES ('55', '33', 'France', '法国', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 55, 'FR', '-8');
INSERT INTO `xt_country` VALUES ('56', '594', 'French Guiana', '法属圭亚那', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 56, 'GF', '-12');
INSERT INTO `xt_country` VALUES ('57', '241', 'Gabon', '加蓬', 'COUNTRYTYPE_AFRICA', NULL, NULL, 57, 'GA', '-7');
INSERT INTO `xt_country` VALUES ('58', '220', 'Gambia', '冈比亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 58, 'GM', '-8');
INSERT INTO `xt_country` VALUES ('59', '995', 'Georgia', '格鲁吉亚', 'COUNTRYTYPE_ASIA', NULL, NULL, 59, 'GE', '0');
INSERT INTO `xt_country` VALUES ('6', '1264', 'Anguilla', '安圭拉岛', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 6, 'AI', '-12');
INSERT INTO `xt_country` VALUES ('60', '49', 'Germany', '德国', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 60, 'DE', '-7');
INSERT INTO `xt_country` VALUES ('61', '233', 'Ghana', '加纳', 'COUNTRYTYPE_AFRICA', NULL, NULL, 61, 'GH', '-8');
INSERT INTO `xt_country` VALUES ('62', '350', 'Gibraltar', '直布罗陀', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 62, 'GI', '-8');
INSERT INTO `xt_country` VALUES ('63', '30', 'Greece', '希腊', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 63, 'GR', '-6');
INSERT INTO `xt_country` VALUES ('64', '1809', 'Grenada', '格林纳达', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 64, 'GD', '-14');
INSERT INTO `xt_country` VALUES ('65', '1671', 'Guam', '关岛', 'COUNTRYTYPE_OCEANIA', NULL, NULL, 65, 'GU', '+2');
INSERT INTO `xt_country` VALUES ('66', '502', 'Guatemala', '危地马拉', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 66, 'GT', '-14');
INSERT INTO `xt_country` VALUES ('67', '224', 'Guinea', '几内亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 67, 'GN', '-8');
INSERT INTO `xt_country` VALUES ('68', '592', 'Guyana', '圭亚那', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 68, 'GY', '-11');
INSERT INTO `xt_country` VALUES ('69', '509', 'Haiti', '海地', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 69, 'HT', '-13');
INSERT INTO `xt_country` VALUES ('7', '1268', 'Antigua and Barbuda', '安提瓜和巴布达', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 7, 'AG', '-12');
INSERT INTO `xt_country` VALUES ('70', '504', 'Honduras', '洪都拉斯', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 70, 'HN', '-14');
INSERT INTO `xt_country` VALUES ('71', '852', 'Hongkong', '香港', 'COUNTRYTYPE_ASIA', NULL, NULL, 71, 'HK', '0');
INSERT INTO `xt_country` VALUES ('72', '36', 'Hungary', '匈牙利', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 72, 'HU', '-7');
INSERT INTO `xt_country` VALUES ('73', '354', 'Iceland', '冰岛', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 73, 'IS', '-9');
INSERT INTO `xt_country` VALUES ('74', '91', 'India', '印度', 'COUNTRYTYPE_ASIA', NULL, NULL, 74, 'IN', '-2.3');
INSERT INTO `xt_country` VALUES ('75', '62', 'Indonesia', '印度尼西亚', 'COUNTRYTYPE_ASIA', NULL, NULL, 75, 'ID', '-0.3');
INSERT INTO `xt_country` VALUES ('76', '98', 'Iran', '伊朗', 'COUNTRYTYPE_ASIA', NULL, NULL, 76, 'IR', '-4.3');
INSERT INTO `xt_country` VALUES ('77', '964', 'Iraq', '伊拉克', 'COUNTRYTYPE_ASIA', NULL, NULL, 77, 'IQ', '-5');
INSERT INTO `xt_country` VALUES ('78', '353', 'Ireland', '爱尔兰', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 78, 'IE', '-4.3');
INSERT INTO `xt_country` VALUES ('79', '972', 'Israel', '以色列', 'COUNTRYTYPE_ASIA', NULL, NULL, 79, 'IL', '-6');
INSERT INTO `xt_country` VALUES ('8', '54', 'Argentina', '阿根廷', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 8, 'AR', '-11');
INSERT INTO `xt_country` VALUES ('80', '39', 'Italy', '意大利', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 80, 'IT', '-7');
INSERT INTO `xt_country` VALUES ('81', '225', 'IvoryCoast', '科特迪瓦', 'COUNTRYTYPE_AFRICA', NULL, NULL, 81, NULL, '-6');
INSERT INTO `xt_country` VALUES ('82', '1876', 'Jamaica', '牙买加', 'COUNTRYTYPE_NORTHAMERICA', NULL, NULL, 82, 'JM', '-12');
INSERT INTO `xt_country` VALUES ('83', '81', 'Japan', '日本', 'COUNTRYTYPE_ASIA', NULL, NULL, 83, 'JP', '+1');
INSERT INTO `xt_country` VALUES ('84', '962', 'Jordan', '约旦', 'COUNTRYTYPE_ASIA', NULL, NULL, 84, 'JO', '-6');
INSERT INTO `xt_country` VALUES ('85', '855', 'Kampuchea', '柬埔寨', 'COUNTRYTYPE_ASIA', NULL, NULL, 85, 'KH', '-1');
INSERT INTO `xt_country` VALUES ('86', '260', 'Zambia', '赞比亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 193, 'ZM', '-6');
INSERT INTO `xt_country` VALUES ('87', '327', 'Kazakstan', '哈萨克斯坦', 'COUNTRYTYPE_ASIA', NULL, NULL, 86, 'KZ', '-5');
INSERT INTO `xt_country` VALUES ('88', '88', 'Zhugyu', '不丹', 'COUNTRYTYPE_ASIA', NULL, NULL, 87, 'KE', '-5');
INSERT INTO `xt_country` VALUES ('89', '82', 'Korea', '韩国', 'COUNTRYTYPE_ASIA', NULL, NULL, 88, 'KR', '+1');
INSERT INTO `xt_country` VALUES ('9', '374', 'Armenia', '亚美尼亚', 'COUNTRYTYPE_ASIA', NULL, NULL, 9, 'AM', '-6');
INSERT INTO `xt_country` VALUES ('90', '965', 'Kuwait', '科威特', 'COUNTRYTYPE_ASIA', NULL, NULL, 89, 'KW', '-5');
INSERT INTO `xt_country` VALUES ('91', '331', 'Kyrgyzstan', '吉尔吉斯坦', 'COUNTRYTYPE_SOUTHAMERICA', NULL, NULL, 90, 'KG', '-5');
INSERT INTO `xt_country` VALUES ('92', '856', 'Laos', '老挝', 'COUNTRYTYPE_ASIA', NULL, NULL, 91, 'LA', '-1');
INSERT INTO `xt_country` VALUES ('93', '371', 'Latvia', '拉脱维亚', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 92, 'LV', '-5');
INSERT INTO `xt_country` VALUES ('94', '961', 'Lebanon', '黎巴嫩', 'COUNTRYTYPE_ASIA', NULL, NULL, 93, 'LB', '-6');
INSERT INTO `xt_country` VALUES ('95', '266', 'Lesotho', '莱索托', 'COUNTRYTYPE_AFRICA', NULL, NULL, 94, 'LS', '-6');
INSERT INTO `xt_country` VALUES ('96', '231', 'Liberia', '利比里亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 95, 'LR', '-8');
INSERT INTO `xt_country` VALUES ('97', '218', 'Libya', '利比亚', 'COUNTRYTYPE_AFRICA', NULL, NULL, 96, 'LY', '-6');
INSERT INTO `xt_country` VALUES ('98', '423', 'Liechtenstein', '列支敦士登', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 97, 'LI', '-7');
INSERT INTO `xt_country` VALUES ('99', '370', 'Lithuania', '立陶宛', 'COUNTRYTYPE_EUROPEAN', NULL, NULL, 98, 'LT', '-5');

-- ----------------------------
-- Table structure for xt_device_online
-- ----------------------------
DROP TABLE IF EXISTS `xt_device_online`;
CREATE TABLE `xt_device_online`  (
  `id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `device_sign` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '终端标识',
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户ID',
  `token` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'token',
  `login_time` datetime(0) DEFAULT NULL COMMENT '登录时间',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '终端在线' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_device_online
-- ----------------------------
INSERT INTO `xt_device_online` VALUES ('07bfb3bbad944f50a944c4024702a1c6', NULL, '40288193535929d2015359784df70006', '07bfb3bbad944f50a944c4024702a1c6', '2020-10-12 14:37:00', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('0dfdbb7b62424e5d87b78ef219e54bd1', NULL, '40288193535929d2015359784df70006', '0dfdbb7b62424e5d87b78ef219e54bd1', '2020-09-01 16:53:54', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('0ea5baa3ecaa4de3ab71d843d10c63b6', NULL, '40288193535929d2015359784df70006', '0ea5baa3ecaa4de3ab71d843d10c63b6', '2020-10-12 14:03:30', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('220335ba370740bdb9c5af8a53733fd4', NULL, '40288193535929d2015359784df70006', '220335ba370740bdb9c5af8a53733fd4', '2020-09-17 16:01:05', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('23e5f21245be4323bab36b8d8a722fa4', NULL, '40288193535929d2015359784df70006', '23e5f21245be4323bab36b8d8a722fa4', '2020-10-12 11:01:04', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('24fb8d29f4634c5eb4a0c388d5805b3b', NULL, '40288193535929d2015359784df70006', '24fb8d29f4634c5eb4a0c388d5805b3b', '2020-09-01 17:18:35', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('3ad22651b3684151bb74206e2e215981', NULL, '40288193535929d2015359784df70006', '3ad22651b3684151bb74206e2e215981', '2020-09-21 17:06:52', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('3bee2a96de524851a0e85b21735e5b9d', NULL, '40288193535929d2015359784df70006', '3bee2a96de524851a0e85b21735e5b9d', '2020-10-12 16:19:24', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('4826234a41aa430daa6ef6db95822efb', NULL, '40288193535929d2015359784df70006', '4826234a41aa430daa6ef6db95822efb', '2020-10-12 09:26:04', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('5d516eab1a5b4a2d80c0cdc61b96f1b7', NULL, '40288193535929d2015359784df70006', '5d516eab1a5b4a2d80c0cdc61b96f1b7', '2020-10-12 08:29:08', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('621119987ef548cc8d08227f026ea4c6', NULL, '40288193535929d2015359784df70006', '621119987ef548cc8d08227f026ea4c6', '2020-10-12 09:12:16', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('914acd18d7674572867e134c01f24102', NULL, '40288193535929d2015359784df70006', '914acd18d7674572867e134c01f24102', '2020-10-12 14:51:02', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('9de31fa017f04db590f1287338d7486c', NULL, '40288193535929d2015359784df70006', '9de31fa017f04db590f1287338d7486c', '2020-09-01 17:01:32', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('9e561384ca164dabadd41238c19c97aa', NULL, '40288193535929d2015359784df70006', '9e561384ca164dabadd41238c19c97aa', '2020-09-01 17:19:05', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('a10d6064a6584f99abde6725649475eb', NULL, '40288193535929d2015359784df70006', 'a10d6064a6584f99abde6725649475eb', '2020-09-01 16:56:14', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('a97e51120a4f488ebd233a00928d431e', NULL, '40288193535929d2015359784df70006', 'a97e51120a4f488ebd233a00928d431e', '2020-09-01 17:16:19', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('abc8c3ffd6724c62a40e8a0c4f5f03be', NULL, '40288193535929d2015359784df70006', 'abc8c3ffd6724c62a40e8a0c4f5f03be', '2020-10-12 15:25:32', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('b5624b4d98c04318a69183c9123ccd9b', NULL, '40288193535929d2015359784df70006', 'b5624b4d98c04318a69183c9123ccd9b', '2020-09-21 17:06:59', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('b9822dc92dec4c4aa1b598d4cca6c159', NULL, '40288193535929d2015359784df70006', 'b9822dc92dec4c4aa1b598d4cca6c159', '2020-10-12 11:08:07', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('bc35f3036c2c4fa4b23e9403fabd256f', NULL, '40288193535929d2015359784df70006', 'bc35f3036c2c4fa4b23e9403fabd256f', '2020-10-12 15:52:35', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('c0bab999705b4615bb768604daf49d58', NULL, '40288193535929d2015359784df70006', 'c0bab999705b4615bb768604daf49d58', '2020-10-12 11:07:23', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('c9541e3d926347559a7f376262c2159d', NULL, '40288193535929d2015359784df70006', 'c9541e3d926347559a7f376262c2159d', '2020-10-12 11:09:37', NULL, NULL, NULL);
INSERT INTO `xt_device_online` VALUES ('dd00c75ca2f444aaa66351d976858c28', NULL, '40288193535929d2015359784df70006', 'dd00c75ca2f444aaa66351d976858c28', '2020-09-17 16:04:09', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for xt_dict
-- ----------------------------
DROP TABLE IF EXISTS `xt_dict`;
CREATE TABLE `xt_dict`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `dict_type_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '大分类标识ID',
  `small_mark` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '小分类标识',
  `code` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典名称',
  `vals` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '对应值',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `system_mark` int(11) DEFAULT NULL COMMENT '是否系统自带',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `sort_order` int(11) DEFAULT NULL COMMENT '排序号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_dict_dict_type_id_xt_dict_t`(`dict_type_id`) USING BTREE,
  CONSTRAINT `xt_dict_ibfk_1` FOREIGN KEY (`dict_type_id`) REFERENCES `xt_dict_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_dict_ibfk_2` FOREIGN KEY (`dict_type_id`) REFERENCES `xt_dict_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典子项' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_dict
-- ----------------------------
INSERT INTO `xt_dict` VALUES ('22_MAIL_MSG', '22', 'MAIL_MSG', 'MAIL_MSG', '站内信', '1', '2', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('22_PLATFOM_MSG', '22', 'PLATFOM_MSG', 'PLATFOM_MSG', '平台消息', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('22_TRANSACTION_MSG', '22', 'TRANSACTION_MSG', 'TRANSACTION_MSG', '交易消息', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('APPTYPE_ANDROID', 'APPTYPE', 'ANDROID', 'an-droid', '安卓', '', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('APPTYPE_IOS', 'APPTYPE', 'IOS', 'ios', '苹果', '', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('ASSIGNMENT_HANDLER_POSITION', 'ASSIGNMENT_HANDLER', 'POSITION', 'ASSIGNMENT_POSITION', '岗位处理类', 'com.mgicode.workflow.assignmenthandler.PositionAssign', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_REPLY_NEWS', 'AUTOREPLYBUZTYPE', 'REPLY_NEWS', 'reply_news', '自动回复图文', '', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_REPLY_TEXT', 'AUTOREPLYBUZTYPE', 'REPLY_TEXT', 'reply_text', '自动回复文本', '', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SCENCESUBPARENT', 'AUTOREPLYBUZTYPE', 'SCENCESUBPARENT', 'scenceSubParent', '二维码关注推送父级', '', '', 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SCENCE_SUB_NEWS', 'AUTOREPLYBUZTYPE', 'SCENCE_SUB_NEWS', 'scence_sub_news', '二维码关注回复图文', '', '', 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SCENCE_SUB_TEXT', 'AUTOREPLYBUZTYPE', 'SCENCE_SUB_TEXT', 'scence_sub_text', '二维码关注回复文本', '', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SUBSCRIBED_NEWS', 'AUTOREPLYBUZTYPE', 'SUBSCRIBED_NEWS', 'subscribed_news', '二维码已关注推送图文', '', '', 0, NULL, 9);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SUBSCRIBED_TEXT', 'AUTOREPLYBUZTYPE', 'SUBSCRIBED_TEXT', 'subscribed_text', '二维码已关注推送文本', '', '', 0, NULL, 8);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SUB_NEWS', 'AUTOREPLYBUZTYPE', 'SUB_NEWS', 'sub_news', '关注回复图文', '', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_SUB_TEXT', 'AUTOREPLYBUZTYPE', 'SUB_TEXT', 'sub_text', '关注回复文本', '', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('AUTOREPLYBUZTYPE_TEM_MSG_TEM', 'AUTOREPLYBUZTYPE', 'TEM_MSG_TEM', 'tem_msg_tem', '模板消息', '', '', 0, NULL, 10);
INSERT INTO `xt_dict` VALUES ('BIZ_OP_TYPE_INNER', 'BIZ_OP_TYPE', 'INNER', 'inner', '内部表', '1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('BIZ_OP_TYPE_METHOD', 'BIZ_OP_TYPE', 'METHOD', 'method', '内部方法', '3', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('BIZ_OP_TYPE_OUTER', 'BIZ_OP_TYPE', 'OUTER', 'outer', '外部表或接口', '2', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('BUSINESS_NONE', 'BUSINESS', 'NONE', 'NONE', '无', '', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('CHAIN_APP_STATE_DISABLE', 'CHAIN_APP_STATE', 'DISABLE', 'DISABLE', '禁用', '2', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CHAIN_APP_STATE_ENABLE', 'CHAIN_APP_STATE', 'ENABLE', 'ENABLE', '启用', '·1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('CHAIN_ETH', 'CHAIN', 'ETH', 'eth', '以太坊', 'eth', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('CHAIN_FABRIC', 'CHAIN', 'FABRIC', 'fabric', 'fabric', 'fabric', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('CHAIN_JINGTUM', 'CHAIN', 'JINGTUM', 'jingtum', '井通', 'jingtum', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('CHAIN_MOAC', 'CHAIN', 'MOAC', 'moac', '墨客', 'moac', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CHAIN_NODE_STATE_DISABLE', 'CHAIN_NODE_STATE', 'DISABLE', 'DISABLE', '禁用', '0', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CHAIN_NODE_STATE_ENABLE', 'CHAIN_NODE_STATE', 'ENABLE', 'ENABLE', '启用', '1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_ADDITIVES', 'COMMYPECLASS', 'ADDITIVES', 'ADDITIVES', '添加剂类型', '', '', 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_APP', 'COMMYPECLASS', 'APP', 'APP', '应用', '', '', 0, NULL, 8);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_CONFIG', 'COMMYPECLASS', 'CONFIG', 'CONFIG', '系统配置', NULL, '和xt_config表关联', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_NEWS', 'COMMYPECLASS', 'NEWS', 'NEWS', '新闻类型', '', '', 0, NULL, 9);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_PAGETEMPLATE', 'COMMYPECLASS', 'PAGETEMPLATE', 'pageTemplate', '页面模板', NULL, NULL, 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_TEMPLATE', 'COMMYPECLASS', 'TEMPLAT', 'TEMPLATE', '下载模板类型', NULL, NULL, 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_USERDEFINE', 'COMMYPECLASS', 'USERDEFINE', 'USERDEFINE', '用户自定义分类', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('COMMYPECLASS_USERGROUP', 'COMMYPECLASS', 'USERGROUP', 'USERGROUP', '用户组', NULL, NULL, 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('COMM_STATE_MANUL', 'COMM_STATE', 'MANUL', 'manul', '人工触发', 'manul', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('COMM_STATE_START', 'COMM_STATE', 'START', 'start', '定时启动中', 'start', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('COMM_STATE_STOP', 'COMM_STATE', 'STOP', 'stop', '定时停止', 'stop', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CONNTYPE_APILOGIN', 'CONNTYPE', 'APILOGIN', 'apiLogin', 'API登录', '', '', 0, NULL, 19);
INSERT INTO `xt_dict` VALUES ('CONNTYPE_DBMONGDB', 'CONNTYPE', 'DBMONGDB', 'mongdb', 'mongdb', '', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('CONNTYPE_DBMYSQL', 'CONNTYPE', 'DBMYSQL', 'mysql', 'mysql', 'com.mysql.jdbc.Driver', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('CONNTYPE_DBORACLE', 'CONNTYPE', 'DBORACLE', 'oracle', 'oracle', '\"oracle.jdbc.driver.OracleDriver', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CONNTYPE_DBSQLSERVER', 'CONNTYPE', 'DBSQLSERVER', 'sqlServer', 'sqlServer', 'com.microsoft.sqlserver.jdbc.SQLServerDriver', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('CONNTYPE_FOLDREMOTE', 'CONNTYPE', 'FOLDREMOTE', 'foldremote', '远程文件夹', '', '', 0, NULL, 17);
INSERT INTO `xt_dict` VALUES ('COUNTRYTYPE_ANOTHERCOUNTRY', 'COUNTRYTYPE', 'ANOTHERCOUNTRY', 'ANOTHERCOUNTRY', '其它', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('COUNTRYTYPE_CHINA', 'COUNTRYTYPE', 'CHINA', 'China', '中国大陆', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('COUNTRYTYPE_HKTAIAO', 'COUNTRYTYPE', 'HKTAIAO', 'HKTAIAO', '港澳台', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('COUNTRYTYPE_SOUTHEASTASIA', 'COUNTRYTYPE', 'SOUTHEASTASIA', 'SOUTHEASTASIA', '东南亚', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('CURRENCY_$', 'CURRENCY', '$', 'USD', '美元', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CURRENCY_A$', 'CURRENCY', 'A$', 'AUD', '澳元', NULL, NULL, 0, NULL, 12);
INSERT INTO `xt_dict` VALUES ('CURRENCY_B', 'CURRENCY', 'B', 'THB', '泰铢', NULL, NULL, 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('CURRENCY_C$', 'CURRENCY', 'C$', 'CAD', '加元', NULL, NULL, 0, NULL, 11);
INSERT INTO `xt_dict` VALUES ('CURRENCY_F', 'CURRENCY', 'F', 'CHF', '瑞士法郎', NULL, NULL, 0, NULL, 9);
INSERT INTO `xt_dict` VALUES ('CURRENCY_₩', 'CURRENCY', '₩', 'KRW', '韩元', NULL, NULL, 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('CURRENCY_₫', 'CURRENCY', '₫', 'VND', '越南盾', NULL, NULL, 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('CURRENCY_€', 'CURRENCY', '€', 'EUR', '欧元', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('CURRENCY_₹', 'CURRENCY', '₹', 'INR', '卢比', NULL, NULL, 0, NULL, 10);
INSERT INTO `xt_dict` VALUES ('CURRENCY_円', 'CURRENCY', '円', 'JPY', '日元', NULL, NULL, 0, NULL, 8);
INSERT INTO `xt_dict` VALUES ('CURRENCY_￡', 'CURRENCY', '￡', 'GBP', '英镑', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('CURRENCY_￥', 'CURRENCY', '￥', 'CNY', '人民币', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('DICT_DATA_CLASSNAME', 'DICT_DATA', 'CLASSNAME', 'className', '业务服务名', 'xtDictService', NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('DICT_DATA_KEYNAME', 'DICT_DATA', 'KEYNAME', 'keyName', 'ID字段名', 'id', NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('DICT_DATA_METHODNAME', 'DICT_DATA', 'METHODNAME', 'methodName', '方法名', 'getDictsByTypeCode', NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('DICT_DATA_PARAM', 'DICT_DATA', 'PARAM', 'param', '参数', NULL, '如1，2，3，以，分隔', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('DICT_DATA_SELECTSET', 'DICT_DATA', 'SELECTSET', 'selectset', '下拉设值', NULL, NULL, 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('DICT_DATA_VALUENAME', 'DICT_DATA', 'VALUENAME', 'valueName', '名称字段名', 'name', NULL, 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('DYNC_DICT_CLASSNAME', 'DYNC_DICT', 'CLASSNAME', 'className', '业务服务名', 'xtDictDyncService', NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('DYNC_DICT_KEYNAME', 'DYNC_DICT', 'KEYNAME', 'keyName', 'ID字段名', 'id', NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('DYNC_DICT_METHODNAME', 'DYNC_DICT', 'METHODNAME', 'methodName', '方法名', 'getDictDyncs', NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('DYNC_DICT_PARAM', 'DYNC_DICT', 'PARAM', 'param', '参数', '#dicttypeid,*objtype,#objid,#userid', NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('DYNC_DICT_SELECTSET', 'DYNC_DICT', 'SELECTSET', 'selectset', '下拉设值', NULL, NULL, 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('DYNC_DICT_VALUENAME', 'DYNC_DICT', 'VALUENAME', 'valueName', '名称字段名', 'name', NULL, 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_DATE', 'FIELD_TYPE', 'DATE', 'date', '日期', '6', '', 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_FLOAT', 'FIELD_TYPE', 'FLOAT', 'Float', '浮点型', '4', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_INTEGER', 'FIELD_TYPE', 'INTEGER', 'integer', '整型', '3', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_LONG', 'FIELD_TYPE', 'LONG', 'long', '长整型', '5', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_TEXT', 'FIELD_TYPE', 'TEXT', 'TEXT', '文本', '2', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_TIMESTRAMP', 'FIELD_TYPE', 'TIMESTRAMP', 'timestramp', '时间戳', '7', '', 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('FIELD_TYPE_VARCHAR', 'FIELD_TYPE', 'VARCHAR', 'varchar', '字符串', '1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('INSTITUTIONS_GAOSU', 'INSTITUTIONS', 'GAOSU', 'gaosu', '江西省高速集团', 'admin', '', 0, NULL, NULL);
INSERT INTO `xt_dict` VALUES ('INSTITUTIONS_LANYUAN', 'INSTITUTIONS', 'LANYUAN', 'lanyuan', '江西蓝源', 'admin', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('MAP_BIZ_TYPE_BIZ_TRACE', 'MAP_BIZ_TYPE', 'BIZ_TRACE', 'BIZ_TRACE', '业务轨迹', '5', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('MAP_BIZ_TYPE_NODES_APPS', 'MAP_BIZ_TYPE', 'NODES_APPS', 'NODES_APPS', '应用-区块链节点', '1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('MAP_BIZ_TYPE_TIME_BIZ', 'MAP_BIZ_TYPE', 'TIME_BIZ', 'TIME_BIZ', '业务点及实时上链', '3', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('MAP_BIZ_TYPE_TIME_BIZ_TRACE', 'MAP_BIZ_TYPE', 'TIME_BIZ_TRACE', 'TIME_BIZ_TRACE', '业务轨迹及实时上链', '4', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('MAP_BIZ_TYPE_TIME_DATA', 'MAP_BIZ_TYPE', 'TIME_DATA', 'TIME_DATA', '实时上链', '2', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('NATIONAL_ACHANGZU', 'NATIONAL', 'ACHANGZU', 'ACHANGZU', '阿昌族', NULL, NULL, 0, NULL, 34);
INSERT INTO `xt_dict` VALUES ('NATIONAL_BAIZU', 'NATIONAL', 'BAIZU', 'BAIZU', '白族', NULL, NULL, 0, NULL, 13);
INSERT INTO `xt_dict` VALUES ('NATIONAL_BAOANZU', 'NATIONAL', 'BAOANZU', 'BAOANZU', '保安族', NULL, NULL, 0, NULL, 42);
INSERT INTO `xt_dict` VALUES ('NATIONAL_BULANGZU', 'NATIONAL', 'BULANGZU', 'BULANGZU', '布朗族', NULL, NULL, 0, NULL, 29);
INSERT INTO `xt_dict` VALUES ('NATIONAL_BUYIZU', 'NATIONAL', 'BUYIZU', 'BUYIZU', '布依族', NULL, NULL, 0, NULL, 8);
INSERT INTO `xt_dict` VALUES ('NATIONAL_CHAOXIANZU', 'NATIONAL', 'CHAOXIANZU', 'CHAOXIANZU', '朝鲜族', NULL, NULL, 0, NULL, 9);
INSERT INTO `xt_dict` VALUES ('NATIONAL_DAIZU', 'NATIONAL', 'DAIZU', 'DAIZU', '傣族', NULL, NULL, 0, NULL, 17);
INSERT INTO `xt_dict` VALUES ('NATIONAL_DAWOERZU', 'NATIONAL', 'DAWOERZU', 'DAWOERZU', '达斡尔族', NULL, NULL, 0, NULL, 53);
INSERT INTO `xt_dict` VALUES ('NATIONAL_DEANGZU', 'NATIONAL', 'DEANGZU', 'DEANGZU', '德昂族', NULL, NULL, 0, NULL, 41);
INSERT INTO `xt_dict` VALUES ('NATIONAL_DOGNXIANGZU', 'NATIONAL', 'DOGNXIANGZU', 'DOGNXIANGZU', '东乡族', NULL, NULL, 0, NULL, 23);
INSERT INTO `xt_dict` VALUES ('NATIONAL_DULONGZU', 'NATIONAL', 'DULONGZU', 'DULONGZU', '独龙族', NULL, NULL, 0, NULL, 46);
INSERT INTO `xt_dict` VALUES ('NATIONAL_ELUNCHUNZU', 'NATIONAL', 'ELUNCHUNZU', 'ELUNCHUNZU', '鄂伦春族', NULL, NULL, 0, NULL, 47);
INSERT INTO `xt_dict` VALUES ('NATIONAL_ELUOSIZU', 'NATIONAL', 'ELUOSIZU', 'ELUOSIZU', '俄罗斯族', NULL, NULL, 0, NULL, 39);
INSERT INTO `xt_dict` VALUES ('NATIONAL_EWENKEZU', 'NATIONAL', 'EWENKEZU', 'EWENKEZU', '鄂温克族', NULL, NULL, 0, NULL, 40);
INSERT INTO `xt_dict` VALUES ('NATIONAL_GAOSHANZU', 'NATIONAL', 'GAOSHANZU', 'GAOSHANZU', '高山族', NULL, NULL, 0, NULL, 20);
INSERT INTO `xt_dict` VALUES ('NATIONAL_GELAOZU', 'NATIONAL', 'GELAOZU', 'GELAOZU', '仡佬族', NULL, NULL, 0, NULL, 32);
INSERT INTO `xt_dict` VALUES ('NATIONAL_HANIZU', 'NATIONAL', 'HANIZU', 'HANIZU', '哈尼族', NULL, NULL, 0, NULL, 15);
INSERT INTO `xt_dict` VALUES ('NATIONAL_HANZU', 'NATIONAL', 'HANZU', 'HANZU', '汉族', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('NATIONAL_HASAKEZU', 'NATIONAL', 'HASAKEZU', 'HASAKEZU', '哈萨克族', NULL, NULL, 0, NULL, 16);
INSERT INTO `xt_dict` VALUES ('NATIONAL_HEZHEZU', 'NATIONAL', 'HEZHEZU', 'HEZHEZU', '赫哲族', NULL, NULL, 0, NULL, 48);
INSERT INTO `xt_dict` VALUES ('NATIONAL_HUIZU', 'NATIONAL', 'HUIZU', 'HUIZU', '回族', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('NATIONAL_JINGPOZU', 'NATIONAL', 'JINGPOZU', 'JINGPOZU', '景颇族', NULL, NULL, 0, NULL, 25);
INSERT INTO `xt_dict` VALUES ('NATIONAL_JINGZU', 'NATIONAL', 'JINGZU', 'JINGZU', '京族', NULL, NULL, 0, NULL, 44);
INSERT INTO `xt_dict` VALUES ('NATIONAL_JINUOZU', 'NATIONAL', 'JINUOZU', 'JINUOZU', '基诺族', NULL, NULL, 0, NULL, 51);
INSERT INTO `xt_dict` VALUES ('NATIONAL_KEERKEZIZU', 'NATIONAL', 'KEERKEZIZU', 'KEERKEZIZU', '柯尔克孜族', NULL, NULL, 0, NULL, 26);
INSERT INTO `xt_dict` VALUES ('NATIONAL_LAHUZU', 'NATIONAL', 'LAHUZU', 'LAHUZU', '拉祜族', NULL, NULL, 0, NULL, 21);
INSERT INTO `xt_dict` VALUES ('NATIONAL_LISUZU', 'NATIONAL', 'LISUZU', 'LISUZU', '傈僳族', NULL, NULL, 0, NULL, 52);
INSERT INTO `xt_dict` VALUES ('NATIONAL_LIZU', 'NATIONAL', 'LIZU', 'LIZU', '黎族', NULL, NULL, 0, NULL, 18);
INSERT INTO `xt_dict` VALUES ('NATIONAL_LUOBAZU', 'NATIONAL', 'LUOBAZU', 'LUOBAZU', '珞巴族', NULL, NULL, 0, NULL, 50);
INSERT INTO `xt_dict` VALUES ('NATIONAL_MANZU', 'NATIONAL', 'MANZU', 'MANZU', '满族', NULL, NULL, 0, NULL, 10);
INSERT INTO `xt_dict` VALUES ('NATIONAL_MAONANZU', 'NATIONAL', 'MAONANZU', 'MAONANZU', '毛南族', NULL, NULL, 0, NULL, 31);
INSERT INTO `xt_dict` VALUES ('NATIONAL_MENBAZU', 'NATIONAL', 'MENBAZU', 'MENBAZU', '门巴族', NULL, NULL, 0, NULL, 49);
INSERT INTO `xt_dict` VALUES ('NATIONAL_MENGGUZU', 'NATIONAL', 'MENGGUZU', 'MENGGUZU', '蒙古族', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('NATIONAL_MIAOZU', 'NATIONAL', 'MIAOZU', 'MIAOZU', '苗族', NULL, NULL, 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('NATIONAL_MULAOZU', 'NATIONAL', 'MULAOZU', 'MULAOZU', '仫佬族', NULL, NULL, 0, NULL, 54);
INSERT INTO `xt_dict` VALUES ('NATIONAL_NAXIZU', 'NATIONAL', 'NAXIZU', 'NAXIZU', '纳西族', NULL, NULL, 0, NULL, 24);
INSERT INTO `xt_dict` VALUES ('NATIONAL_NUZU', 'NATIONAL', 'NUZU', 'NUZU', '怒族', NULL, NULL, 0, NULL, 37);
INSERT INTO `xt_dict` VALUES ('NATIONAL_PUMIZU', 'NATIONAL', 'PUMIZU', 'PUMIZU', '普米族', NULL, NULL, 0, NULL, 35);
INSERT INTO `xt_dict` VALUES ('NATIONAL_QIANGZU', 'NATIONAL', 'QIANGZU', 'QIANGZU', '羌族', NULL, NULL, 0, NULL, 28);
INSERT INTO `xt_dict` VALUES ('NATIONAL_SALAZU', 'NATIONAL', 'SALAZU', 'SALAZU', '撒拉族', NULL, NULL, 0, NULL, 30);
INSERT INTO `xt_dict` VALUES ('NATIONAL_SHEZU', 'NATIONAL', 'SHEZU', 'SHEZU', '畲族', NULL, NULL, 0, NULL, 56);
INSERT INTO `xt_dict` VALUES ('NATIONAL_SHUIZU', 'NATIONAL', 'SHUIZU', 'SHUIZU', '水族', NULL, NULL, 0, NULL, 22);
INSERT INTO `xt_dict` VALUES ('NATIONAL_TAJIKEZU', 'NATIONAL', 'TAJIKEZU', 'TAJIKEZU', '塔吉克族', NULL, NULL, 0, NULL, 36);
INSERT INTO `xt_dict` VALUES ('NATIONAL_TATAERZU', 'NATIONAL', 'TATAERZU', 'TATAERZU', '塔塔尔族', NULL, NULL, 0, NULL, 45);
INSERT INTO `xt_dict` VALUES ('NATIONAL_TONGZU', 'NATIONAL', 'TONGZU', 'TONGZU', '侗族', NULL, NULL, 0, NULL, 11);
INSERT INTO `xt_dict` VALUES ('NATIONAL_TUJIAZU', 'NATIONAL', 'TUJIAZU', 'TUJIAZU', '土家族', NULL, NULL, 0, NULL, 14);
INSERT INTO `xt_dict` VALUES ('NATIONAL_TUZU', 'NATIONAL', 'TUZU', 'TUZU', '土族', NULL, NULL, 0, NULL, 27);
INSERT INTO `xt_dict` VALUES ('NATIONAL_WAZU', 'NATIONAL', 'WAZU', 'WAZU', '佤族', NULL, NULL, 0, NULL, 19);
INSERT INTO `xt_dict` VALUES ('NATIONAL_WEIWUERZU', 'NATIONAL', 'WEIWUERZU', 'WEIWUERZU', '维吾尔族', NULL, NULL, 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('NATIONAL_WUZIBIEKEZU', 'NATIONAL', 'WUZIBIEKEZU', 'WUZIBIEKEZU', '乌孜别克族', NULL, NULL, 0, NULL, 38);
INSERT INTO `xt_dict` VALUES ('NATIONAL_XIBOZU', 'NATIONAL', 'XIBOZU', 'XIBOZU', '锡伯族', NULL, NULL, 0, NULL, 33);
INSERT INTO `xt_dict` VALUES ('NATIONAL_YAOZU', 'NATIONAL', 'YAOZU', 'YAOZU', '瑶族', NULL, NULL, 0, NULL, 12);
INSERT INTO `xt_dict` VALUES ('NATIONAL_YIZU', 'NATIONAL', 'YIZU', 'YIZU', '彝族', NULL, NULL, 0, NULL, 55);
INSERT INTO `xt_dict` VALUES ('NATIONAL_YUGUZU', 'NATIONAL', 'YUGUZU', 'YUGUZU', '裕固族', NULL, NULL, 0, NULL, 43);
INSERT INTO `xt_dict` VALUES ('NATIONAL_ZANGZU', 'NATIONAL', 'ZANGZU', 'ZANGZU', '藏族', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('NATIONAL_ZHUANGZU', 'NATIONAL', 'ZHUANGZU', 'ZHUANGZU', '壮族', NULL, NULL, 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('ORGANIZATION_EXPERT', 'ORGANIZATION', 'EXPERT', 'Expert', '外部专家', '', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('ORGANIZATION_MYSELF', 'ORGANIZATION', 'MYSELF', 'MYSELF', '本部', '', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('POSITIONLIB_CTO', 'POSITIONLIB', 'CTO', 'CTO', '技术主管', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('POSITIONLIB_JZ', 'POSITIONLIB', 'JZ', 'JZ', '兼职岗位', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('POSITIONLIB_LEADER', 'POSITIONLIB', 'LEADER', 'LEADER', '管理层', '', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('POSITIONLIB_PM', 'POSITIONLIB', 'PM', 'PM', '项目经理', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('POSITIONLIB_ZC', 'POSITIONLIB', 'ZC', 'ZC', '正常岗位', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('PULLTYPE_CRON', 'PULLTYPE', 'CRON', 'cron', 'CRON', 'cron', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('PULLTYPE_MANUL', 'PULLTYPE', 'MANUL', 'manul', '手动', 'manul', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('REGISTRATION_PC', 'REGISTRATION', 'PC', 'PC', 'PC注册', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('REGISTRATION_TELEPHONE', 'REGISTRATION', 'TELEPHONE', 'TELEPHONE', '手机注册', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('REGISTRATION_WECHAT', 'REGISTRATION', 'WECHAT', 'WECHAT', '微信注册', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('RESADDRTYPE_ADNUB', 'RESADDRTYPE', 'ADNUB', 'ADNUB', '管理后台', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('RESADDRTYPE_APPMC', 'RESADDRTYPE', 'APPMC', 'APPMC', 'APP商家中心', NULL, NULL, 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('RESADDRTYPE_APPUC', 'RESADDRTYPE', 'APPUC', 'APPUC', 'APP个人中心', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('RESADDRTYPE_FRONTMC', 'RESADDRTYPE', 'FRONTMC', 'FRONTMC', '商家中心', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('RESADDRTYPE_FRONTUC', 'RESADDRTYPE', 'FRONTUC', 'FRONTUC', '前台个人中心', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('SENDSTATE_AVAILABLE', 'SENDSTATE', 'AVAILABLE', 'AVAILABLE', '有效的', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('SENDSTATE_UNAVAILABLE', 'SENDSTATE', 'UNAVAILABLE', 'UNAVAILABLE', '无效的', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('SENDTYPE_EMAIL', 'SENDTYPE', 'EMAIL', 'EMAIL', '邮件', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('SENDTYPE_PHOE', 'SENDTYPE', 'PHOE', 'PHOE', '短信', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('SENDTYPE_WECHAT', 'SENDTYPE', 'WECHAT', 'WECHAT', '微信', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('SEX_MAN', 'SEX', 'MAN', 'MAN', '男', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('SEX_WUMAN', 'SEX', 'WUMAN', 'WUMAN', '女', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('SOURCE_DATA', 'SOURCE', 'DATA', 'data', '数据', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('SOURCE_WJJ', 'SOURCE', 'WJJ', 'WJJ', '目录', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('SOURCE_XIQX', 'SOURCE', 'XIQX', 'XIQX', '组件', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('SOURCE_YM', 'SOURCE', 'YM', 'YM', '页面', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('SYSENCRYPT_MD5DEFAULT', 'SYSENCRYPT', 'MD5DEFAULT', 'MD5DEFAULT', '系统默认MD5', 'com.kuiren.uums.encrypt.Md5EncryptWay', NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('TASKSTATE_CHECKFINISH', 'TASKSTATE', 'CHECKFINISH', 'checkfinish', '核查完成', '', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('TASKSTATE_DISPATCH', 'TASKSTATE', 'DISPATCH', 'dispatch', '任务下发', '', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('TASKSTATE_EXCUTE', 'TASKSTATE', 'EXCUTE', 'excute', '专家核查', '', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('TASKSTATE_FINISH', 'TASKSTATE', 'FINISH', 'finish', '任务完成', '', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('TEMPLATEFORMAT_CVS', 'TEMPLATEFORMAT', 'CVS', 'cvs', 'cvs文件', '3', NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('TEMPLATEFORMAT_EXCEL', 'TEMPLATEFORMAT', 'EXCEL', 'excel2003', 'excel2003', '1', 'excel2003格式文件类型', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('TEMPLATEFORMAT_PDF', 'TEMPLATEFORMAT', 'PDF', 'pdf', 'pdf文件', '5', NULL, 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('TEMPLATEFORMAT_TXT', 'TEMPLATEFORMAT', 'TXT', 'txt', 'txt文件', '4', NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('TRACE_ICON_TYPE_CHAINNODE', 'TRACE_ICON_TYPE', 'CHAINNODE', 'CHAINNODE', '区块链节点', '', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('TRACE_ICON_TYPE_CIRCLE', 'TRACE_ICON_TYPE', 'CIRCLE', 'CIRCLE', 'CIRCLE', 'CIRCLE', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('TRACE_ICON_TYPE_PIN', 'TRACE_ICON_TYPE', 'PIN', 'PIN', 'PIN', 'PIN', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('TRACE_ICON_TYPE_SQUARE', 'TRACE_ICON_TYPE', 'SQUARE', 'SQUARE', 'SQUARE', 'SQUARE', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('TRACE_MAP_FACTORY_ARGIS', 'TRACE_MAP_FACTORY', 'ARGIS', 'argis', 'argis', 'argis', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('TRACE_MAP_FACTORY_BAIDU', 'TRACE_MAP_FACTORY', 'BAIDU', 'baidu', '百度', 'baidu', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('TRACE_MAP_FACTORY_GAODE', 'TRACE_MAP_FACTORY', 'GAODE', 'gaode', '高德', 'gaode', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('TRACE_MAP_TYPE_2D', 'TRACE_MAP_TYPE', '2D', '2d', '2D轮廓', '2d', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('TRACE_MAP_TYPE_2DMAP', 'TRACE_MAP_TYPE', '2DMAP', '2DMAP', '2D地图', '2dmap', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('TRACE_MAP_TYPE_3D', 'TRACE_MAP_TYPE', '3D', '3D', '3D轮廓', '3d', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('USERSTATE_NORMAL', 'USERSTATE', 'NORMAL', 'NORMAL', '正常', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('USERSTATE_TITLES', 'USERSTATE', 'TITLES', 'TITLES', '封号', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('VARY_TYPE_CELL_WRAP', 'VARY_TYPE', 'CELL_WRAP', 'cell_wrap', '单元格换行', '3', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('VARY_TYPE_NO', 'VARY_TYPE', 'NO', 'no', '无变长', '1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('VARY_TYPE_ROW_REPEAT', 'VARY_TYPE', 'ROW_REPEAT', 'row_repeat', '行重复', '2', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('WECHATMENUBUZTYPE_CUSTOMIZED', 'WECHATMENUBUZTYPE', 'CUSTOMIZED', 'customized', '自定义', '', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('WECHATMENUBUZTYPE_REDIRECT_MINI', 'WECHATMENUBUZTYPE', 'REDIRECT_MINI', 'redirect_miniprogram', '跳转小程序', 'http://mp.weixin.qq.com', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('WECHATMENUBUZTYPE_REDIRECT_PAGE', 'WECHATMENUBUZTYPE', 'REDIRECT_PAGE', 'redirect_page', '跳转页面', '', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('WECHATMENUBUZTYPE_REPLY_QRCODE', 'WECHATMENUBUZTYPE', 'REPLY_QRCODE', 'reply_qrcode', '回复二维码', 'wechatMenuReplyQRCode.reply', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('WECHATMENUBUZTYPE_REPLY_TEXT', 'WECHATMENUBUZTYPE', 'REPLY_TEXT', 'reply_text', '回复文本', 'wechatMenuReplyText.reply', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('WECHATTYPE_QYWEIXIN', 'WECHATTYPE', 'QYWEIXIN', 'QYWEIXIN', '企业微信', '', '企业微信类型', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('WECHATTYPE_SERVICE', 'WECHATTYPE', 'SERVICE', 'SERVICE', '服务号', '', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('WECHATTYPE_SUBSCRIBE', 'WECHATTYPE', 'SUBSCRIBE', 'SUBSCRIBE', '订阅号', '', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('ZDLX_CHECKBOX', 'ZDLX', 'CHECKBOX', 'CHECKBOX', '复选', NULL, NULL, 0, NULL, 9);
INSERT INTO `xt_dict` VALUES ('ZDLX_DATE', 'ZDLX', 'DATE', 'DATE', '日期', NULL, NULL, 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('ZDLX_FWXC', 'ZDLX', 'FWXC', 'scopeSelect', '范围选择', NULL, NULL, 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('ZDLX_METHOD_SELECT', 'ZDLX', 'METHOD_SELECT', 'METHOD_SELECT', '下拉方法选择', NULL, NULL, 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('ZDLX_NUMBER', 'ZDLX', 'NUMBER', 'NUMBER', '数值', NULL, NULL, 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('ZDLX_RADIO', 'ZDLX', 'RADIO', 'RADIO', '单选', NULL, NULL, 0, NULL, 8);
INSERT INTO `xt_dict` VALUES ('ZDLX_SELECT', 'ZDLX', 'SELECT', 'SELECT', '下拉选择', NULL, NULL, 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('ZDLX_TABLE_SELECT', 'ZDLX', 'TABLE_SELECT', 'TABLE_SELECT', '下拉表选择', NULL, NULL, 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('ZDLX_VARCHAR', 'ZDLX', 'VARCHAR', 'VARCHAR', '字符串', NULL, NULL, 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_CHECKBOX', 'ZONE_TYPE', 'CHECKBOX', 'checkbox', '复选', '6', '', 0, NULL, 6);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_DROPDOWN', 'ZONE_TYPE', 'DROPDOWN', 'dropdown', '下拉', '4', '', 0, NULL, 4);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_INT', 'ZONE_TYPE', 'INT', 'int', '数字', '2', '', 0, NULL, 2);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_PIC', 'ZONE_TYPE', 'PIC', 'pic', '普通图片', '7', '', 0, NULL, 7);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_RADIO', 'ZONE_TYPE', 'RADIO', 'radio', '单选', '5', '', 0, NULL, 5);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_RICHTEXT', 'ZONE_TYPE', 'RICHTEXT', 'richtext', '富文本', '3', '', 0, NULL, 3);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_SIGN', 'ZONE_TYPE', 'SIGN', 'sign', '签名', '8', '', 0, NULL, 8);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_TEXT', 'ZONE_TYPE', 'TEXT', 'text', '文本框', '1', '', 0, NULL, 1);
INSERT INTO `xt_dict` VALUES ('ZONE_TYPE_URL', 'ZONE_TYPE', 'URL', 'URL', 'URL', '9', '', 0, NULL, 9);

-- ----------------------------
-- Table structure for xt_dict_category
-- ----------------------------
DROP TABLE IF EXISTS `xt_dict_category`;
CREATE TABLE `xt_dict_category`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类名称',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `system_mark` int(11) DEFAULT NULL COMMENT '是否系统自带',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_dict_category
-- ----------------------------
INSERT INTO `xt_dict_category` VALUES ('4028801c5353a5e8015353ad011c0001', 'dee', '字典', '字典', NULL, NULL);
INSERT INTO `xt_dict_category` VALUES ('4028801c5387a1150153883a89520004', 'COMM_TYPE', '通用类型字典', NULL, NULL, NULL);
INSERT INTO `xt_dict_category` VALUES ('402880e6700483ae0170048b43510001', 'trace_map', '轨迹图类型', '', '2020-02-02 14:16:41', NULL);
INSERT INTO `xt_dict_category` VALUES ('402880e953a60d1e0153a60ffd7e0002', 'UUMS', '用户中心字典', NULL, NULL, NULL);
INSERT INTO `xt_dict_category` VALUES ('402880e953b1572d0153b2294f4c0003', 'ZDLX_METHOD_SELECT', '通用类型方法数据下拉', NULL, NULL, NULL);
INSERT INTO `xt_dict_category` VALUES ('4028818a703c956601703cab50ff0001', 'wechatManger', '微信管理', '', '2020-02-13 11:50:25', NULL);
INSERT INTO `xt_dict_category` VALUES ('402881e56eedc61c016eedcc26fc0001', 'chainConfig', '区块链配置', '', '2019-12-10 11:13:29', NULL);
INSERT INTO `xt_dict_category` VALUES ('402881e96fabd7fe016fac009b9f0002', 'BIZ', '区块业务表单', '', '2020-01-16 09:38:39', NULL);
INSERT INTO `xt_dict_category` VALUES ('402886295a1249e2015a124be3370002', 'appupdate', '应用更新管理', '', '2017-02-06 15:20:47', NULL);

-- ----------------------------
-- Table structure for xt_dict_dync
-- ----------------------------
DROP TABLE IF EXISTS `xt_dict_dync`;
CREATE TABLE `xt_dict_dync`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `code` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `dict_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典ID',
  `vals` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '值',
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户ID',
  `obj_type` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '对象分类(DICT)',
  `obj_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '关联对象ID',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `obj_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '关联对象名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '动态字典子项' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `xt_dict_type`;
CREATE TABLE `xt_dict_type`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典类型名称',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `system_mark` int(11) DEFAULT NULL COMMENT '是否系统自带',
  `category_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典分类Id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_dict_type_category_id_xt_di`(`category_id`) USING BTREE,
  CONSTRAINT `xt_dict_type_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `xt_dict_category` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_dict_type_ibfk_2` FOREIGN KEY (`category_id`) REFERENCES `xt_dict_category` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_dict_type
-- ----------------------------
INSERT INTO `xt_dict_type` VALUES ('22', '消息类型(DICT)', '消息管理的消息类型(DICT)，有平台消息，交易消息，站内信三种类型', NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('APPTYPE', '应用类型', '', '2016-12-06 14:49:15', NULL, '402886295a1249e2015a124be3370002');
INSERT INTO `xt_dict_type` VALUES ('ASSIGNMENT_HANDLER', '工作流参与者处理类', '', '2020-08-05 11:08:56', NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('AUTOREPLYBUZTYPE', '微信自动回复业务类型', '', '2016-12-02 11:07:40', NULL, '4028818a703c956601703cab50ff0001');
INSERT INTO `xt_dict_type` VALUES ('BIZ_OP_TYPE', '数据源操作类型', '', '2020-01-16 09:41:21', NULL, '402881e96fabd7fe016fac009b9f0002');
INSERT INTO `xt_dict_type` VALUES ('BUSINESS', '机构业务类型', '机构业务类型', NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('CHAIN', '区块链', '', '2019-12-10 11:14:29', NULL, '402881e56eedc61c016eedcc26fc0001');
INSERT INTO `xt_dict_type` VALUES ('CHAIN_APP_STATE', '应用状态', '', '2020-02-02 20:17:56', NULL, '402880e6700483ae0170048b43510001');
INSERT INTO `xt_dict_type` VALUES ('CHAIN_NODE_STATE', '区块链节点状态', '', '2020-02-02 14:17:21', NULL, '402880e6700483ae0170048b43510001');
INSERT INTO `xt_dict_type` VALUES ('COMMYPECLASS', '通用分类类型', '通用分类主要是用表的区分', NULL, NULL, '4028801c5387a1150153883a89520004');
INSERT INTO `xt_dict_type` VALUES ('COMM_STATE', '拉状态', '', '2019-12-17 23:46:51', NULL, '402881e56eedc61c016eedcc26fc0001');
INSERT INTO `xt_dict_type` VALUES ('CONNTYPE', '数据源连接类型', '', '2019-12-11 08:44:04', NULL, '402881e56eedc61c016eedcc26fc0001');
INSERT INTO `xt_dict_type` VALUES ('COUNTRYTYPE', '国家分类', NULL, NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('CURRENCY', '货币类型', NULL, NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('DICT_DATA', '字典数据', NULL, NULL, NULL, '402880e953b1572d0153b2294f4c0003');
INSERT INTO `xt_dict_type` VALUES ('DYNC_DICT', '动态用户字典', '给扩展属性使用', NULL, NULL, '402880e953b1572d0153b2294f4c0003');
INSERT INTO `xt_dict_type` VALUES ('FIELD_TYPE', '数据库字段类型', '', '2020-01-16 21:16:58', NULL, '402881e96fabd7fe016fac009b9f0002');
INSERT INTO `xt_dict_type` VALUES ('INSTITUTIONS', '多机构类型', '多机构类型', NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('MAP_BIZ_TYPE', '业务类型', '', '2020-02-08 09:49:48', NULL, '402880e6700483ae0170048b43510001');
INSERT INTO `xt_dict_type` VALUES ('NATIONAL', '民族', NULL, NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('ORGANIZATION', '机构组织类型', '机构组织类型', NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('POSITIONLIB', '岗位库', NULL, NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('PULLTYPE', '拉数据', '', '2019-12-17 17:56:50', NULL, '402881e56eedc61c016eedcc26fc0001');
INSERT INTO `xt_dict_type` VALUES ('REGISTRATION', '注册方式', '用户的注册方式有4种，pc页面(PC_Registration)，移动终端(Model_Registration)，微信注册(wei_Registration)，app注册(App_Registration)', NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('RESADDRTYPE', '资源所在分类', NULL, NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('SENDSTATE', '发送状态', NULL, NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('SENDTYPE', '发送方式', NULL, NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('SEX', '性别', NULL, NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('SOURCE', '资源类型', '资源类型', NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('SYSENCRYPT', '系统加密方式', '系统中的用户的密码加密方式', NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('TASKSTATE', '任务状态', '', '2016-11-13 09:20:11', NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('TEMPLATEFORMAT', '下载模板格式', '模板文件格式分类', NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('TEMPLATESTATE', '页面模板状态', NULL, NULL, NULL, '402880e953a60d1e0153a60ffd7e0002');
INSERT INTO `xt_dict_type` VALUES ('TRACE_ICON_TYPE', '端点图标', '', '2020-02-06 15:16:48', NULL, '402880e6700483ae0170048b43510001');
INSERT INTO `xt_dict_type` VALUES ('TRACE_MAP_FACTORY', '地图厂家', '', '2020-02-03 09:19:12', NULL, '402880e6700483ae0170048b43510001');
INSERT INTO `xt_dict_type` VALUES ('TRACE_MAP_TYPE', '地图类型', '', '2020-02-03 08:43:19', NULL, '402880e6700483ae0170048b43510001');
INSERT INTO `xt_dict_type` VALUES ('USERSTATE', '用户状态', NULL, NULL, NULL, '4028801c5353a5e8015353ad011c0001');
INSERT INTO `xt_dict_type` VALUES ('VARY_TYPE', '变长类型', '', '2020-01-16 21:23:41', NULL, '402881e96fabd7fe016fac009b9f0002');
INSERT INTO `xt_dict_type` VALUES ('WECHATMENUBUZTYPE', '微信菜单业务类型', '', '2016-11-25 11:04:32', NULL, '4028818a703c956601703cab50ff0001');
INSERT INTO `xt_dict_type` VALUES ('WECHATTYPE', '微信公众号类型', '', '2016-08-10 09:10:23', NULL, '4028818a703c956601703cab50ff0001');
INSERT INTO `xt_dict_type` VALUES ('ZDLX', '字段类型', NULL, NULL, NULL, '4028801c5387a1150153883a89520004');
INSERT INTO `xt_dict_type` VALUES ('ZDLX_METHOD_SELECT', '方法数据下拉', NULL, NULL, NULL, '4028801c5387a1150153883a89520004');
INSERT INTO `xt_dict_type` VALUES ('ZDLX_TABLE_SELECT', '表数据下拉', NULL, NULL, NULL, '4028801c5387a1150153883a89520004');
INSERT INTO `xt_dict_type` VALUES ('ZONE_TYPE', '单元格区块类型', '', '2020-01-16 21:02:19', NULL, '402881e96fabd7fe016fac009b9f0002');

-- ----------------------------
-- Table structure for xt_export_template
-- ----------------------------
DROP TABLE IF EXISTS `xt_export_template`;
CREATE TABLE `xt_export_template`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '模板编码',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '模板名称',
  `common_type_id` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用类型ID',
  `type` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '类型(DICT)',
  `path` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '模板存放路径',
  `remarks` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '导出模板' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_export_template
-- ----------------------------
INSERT INTO `xt_export_template` VALUES ('0b7de3984b13434782f57de8d36496df', NULL, NULL, NULL, NULL, '/upload/2004161748053693585.xlsx', NULL, '2020-04-16 17:48:05', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('1c1415375261444fb3e1f754ef015762', NULL, NULL, NULL, NULL, '/upload/2004170917132902274.xlsx', NULL, '2020-04-17 09:17:13', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('205e188bfd404e0b80a1b64b9c8f274c', NULL, NULL, NULL, NULL, '/upload/2004161746256921604.xlsx', NULL, '2020-04-16 17:46:26', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('2c9198326f7f636e016f7f64241d0001', 'checkExport01', 'checkExport01', '2c9198326f7ede5b016f7ee18c1c0001', 'TEMPLATEFORMAT_EXCEL', '/upload/200717092738875902.jpg', '测试一下', '2020-07-17 09:32:34', '', 9);
INSERT INTO `xt_export_template` VALUES ('384ae7ae59044f4b8506a5adcbcae585', NULL, NULL, NULL, NULL, '/upload/2004170848561842400.xlsx', NULL, '2020-04-17 08:48:56', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('48b16eebfbc349599f77cfb7621dcab7', NULL, NULL, NULL, NULL, '/upload/2004170954084071133.xlsx', NULL, '2020-04-17 09:54:08', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('515b545bcdb345179b8b19feb6d9709f', NULL, NULL, NULL, NULL, '/upload/2004161741494096328.xlsx', NULL, '2020-04-16 17:41:49', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('5c8628fbe818451a9b39b9149b3e5108', NULL, NULL, NULL, NULL, '/upload/2004170940520514184.xlsx', NULL, '2020-04-17 09:40:52', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('75716454809146539628617baffebaf1', NULL, NULL, NULL, NULL, '/upload/2004170920362167907.xlsx', NULL, '2020-04-17 09:20:36', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('8b5dcb352aa748369d5fdf00d238dba7', NULL, NULL, NULL, NULL, NULL, NULL, '2020-04-17 09:57:37', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('8c2d59d27cf8480f8c7224f3aa53cdca', NULL, NULL, NULL, NULL, NULL, NULL, '2020-04-17 09:57:15', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('9350c61b265f495fb57b82acd94ad3d4', NULL, NULL, NULL, NULL, '/upload/2004161736125897098.xlsx', NULL, '2020-04-16 17:36:32', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('968cba5b0ad7484f94f5da5e74cbfe5f', NULL, NULL, NULL, NULL, '/upload/2004171005452341985.xlsx', NULL, '2020-04-17 10:05:45', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('9b0c23edcf0e40adb87dd24b89be3aee', NULL, NULL, NULL, NULL, NULL, NULL, '2020-04-17 10:02:00', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('aefcbbcd5d274f4fa6fdb1ae7e02e7bc', NULL, NULL, NULL, NULL, '/upload/200416174322410401.xlsx', NULL, '2020-04-16 17:43:22', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('b6174ca35fff4c9299b81d70fb5235f5', NULL, NULL, NULL, NULL, '/upload/2004170915243487158.xlsx', NULL, '2020-04-17 09:15:24', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('cf2ffdf2959542d98d777ea3a895a71e', NULL, NULL, NULL, NULL, '/upload/2004161742350332819.xlsx', NULL, '2020-04-16 17:42:35', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('db6a6893e0eb4614b8689c4b83b86fb3', 'user_excel', '用户列表excel模版', '2c9198326f7ede5b016f7ee18c1c0001', 'TEMPLATEFORMAT_EXCEL', '/upload/20041710520452838.xlsx', '用户列表excel模版1', '2020-04-17 10:52:10', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('dfdcc3cff1e74d8ea93c98fb114d124e', NULL, NULL, NULL, NULL, NULL, NULL, '2020-04-17 09:57:44', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('e764000316ea41928f5af2d851903366', '5555', '555', '2c9198326f7ede5b016f7ee18c1c0001', 'TEMPLATEFORMAT_TXT', '/upload/2003241022521324273.txt', '6666', '2020-03-24 10:22:52', NULL, NULL);
INSERT INTO `xt_export_template` VALUES ('ee09ae6672db4f7baca1aebec6387a51', NULL, NULL, NULL, NULL, '/upload/2004170943520253954.xlsx', NULL, '2020-04-17 09:43:52', NULL, NULL);

-- ----------------------------
-- Table structure for xt_ext_config
-- ----------------------------
DROP TABLE IF EXISTS `xt_ext_config`;
CREATE TABLE `xt_ext_config`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `common_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用分类ID',
  `ext_config_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展配置类型ID',
  `code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展配置编码',
  `attr_code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展属性代码',
  `attr_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展属性名称',
  `attr_len` int(11) DEFAULT NULL COMMENT '扩展属性长度',
  `field_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字段类型(DICT)',
  `reg_exp` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '验证正则表达式',
  `forbided` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '是否禁止(DICT)',
  `read_only` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '是否只读(DICT)',
  `needed` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '是否必须',
  `status` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '状态(DICT)',
  `dict_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字典类型ID',
  `default_value` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '默认值',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_ext_config_common_type_id_x`(`common_type_id`) USING BTREE,
  INDEX `xt_ext_config_ext_config_type_`(`ext_config_type_id`) USING BTREE,
  CONSTRAINT `xt_ext_config_ibfk_1` FOREIGN KEY (`common_type_id`) REFERENCES `xt_common_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_ext_config_ibfk_2` FOREIGN KEY (`ext_config_type_id`) REFERENCES `xt_ext_config_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_ext_config_ibfk_3` FOREIGN KEY (`common_type_id`) REFERENCES `xt_common_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_ext_config_ibfk_4` FOREIGN KEY (`ext_config_type_id`) REFERENCES `xt_ext_config_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '扩展配置' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_ext_config_drop
-- ----------------------------
DROP TABLE IF EXISTS `xt_ext_config_drop`;
CREATE TABLE `xt_ext_config_drop`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `ext_config_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展配置Id',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `defaultvalue` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '值',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_ext_config_drop_ext_config_`(`ext_config_id`) USING BTREE,
  CONSTRAINT `xt_ext_config_drop_ibfk_1` FOREIGN KEY (`ext_config_id`) REFERENCES `xt_ext_config` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_ext_config_drop_ibfk_2` FOREIGN KEY (`ext_config_id`) REFERENCES `xt_ext_config` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '扩展配置下拉项' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_ext_config_type
-- ----------------------------
DROP TABLE IF EXISTS `xt_ext_config_type`;
CREATE TABLE `xt_ext_config_type`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `common_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用分类ID',
  `code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_ext_config_type_common_type`(`common_type_id`) USING BTREE,
  CONSTRAINT `xt_ext_config_type_ibfk_1` FOREIGN KEY (`common_type_id`) REFERENCES `xt_common_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_ext_config_type_ibfk_2` FOREIGN KEY (`common_type_id`) REFERENCES `xt_common_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '扩展配置类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_ext_property
-- ----------------------------
DROP TABLE IF EXISTS `xt_ext_property`;
CREATE TABLE `xt_ext_property`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `ex_attr_code` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展属性代码',
  `ex_attr_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展属性名称',
  `ex_attr_value` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展属性值',
  `attr_len` int(11) DEFAULT NULL COMMENT '扩展属性长度',
  `common_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用分类ID',
  `common_type_clz` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用分类类型(DICT)',
  `ext_obj_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩属对象id',
  `field_type` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '字段类型(DICT)',
  `needed` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '是否必须',
  `reg_exp` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '验证正则表达式',
  `sorted_order` int(11) DEFAULT NULL COMMENT '排序',
  `ext_attr_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展配置id',
  `read_only` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '是否只读(DICT)',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '扩展属性' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_forbid_res
-- ----------------------------
DROP TABLE IF EXISTS `xt_forbid_res`;
CREATE TABLE `xt_forbid_res`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编号',
  `resources_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源id',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_forbid_res_resources_id_xt_`(`resources_id`) USING BTREE,
  INDEX `xt_forbid_res_user_id_xt_user_`(`user_id`) USING BTREE,
  CONSTRAINT `xt_forbid_res_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `xt_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_forbid_res_ibfk_2` FOREIGN KEY (`resources_id`) REFERENCES `xt_resources` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_forbid_res_ibfk_3` FOREIGN KEY (`resources_id`) REFERENCES `xt_resources` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_forbid_res_ibfk_4` FOREIGN KEY (`user_id`) REFERENCES `xt_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '禁止资源' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_forbid_res
-- ----------------------------
INSERT INTO `xt_forbid_res` VALUES ('b290416ff31f492ca64a681794031e90', 'MembersList', '4028818a702e3b8601702e5349140001', '2020-04-03 09:53:37', NULL);

-- ----------------------------
-- Table structure for xt_gather
-- ----------------------------
DROP TABLE IF EXISTS `xt_gather`;
CREATE TABLE `xt_gather`  (
  `ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '采集任务名称',
  `MEMO` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '任务备注',
  `TASK_COUNT` int(11) DEFAULT NULL COMMENT '任务分发的数量',
  `DEAL_COUNT` int(11) DEFAULT NULL COMMENT '已处理数量',
  `TEMPLATE_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '模版id',
  `CREATE_DATE_TIME` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `CREATOR` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `MODIFIER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT ' 修改人',
  `MODIFY_DATE_TIME` datetime(0) DEFAULT NULL COMMENT ' 修改时间',
  `DEL_FLAG` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '逻辑删除 0正常 1删除',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_gather
-- ----------------------------
INSERT INTO `xt_gather` VALUES ('a412380b95354a61ae50e6fe48fe4815', '员工基本信息表', '员工基本信息表采集任务', 2, 3, 'aa2e189ca76440ab9a6d7c9ea1c4bcb2', '2020-07-07 16:22:27', 'admin', 'admin', '2020-08-27 11:36:29', '0');

-- ----------------------------
-- Table structure for xt_gather_info
-- ----------------------------
DROP TABLE IF EXISTS `xt_gather_info`;
CREATE TABLE `xt_gather_info`  (
  `ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `USER_ID` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  `STATE` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '处理状态 0 未处理 1 已处理',
  `GATHER_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '采集任务id',
  `CREATE_DATE_TIME` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `CREATOR` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `MODIFIER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT ' 修改人',
  `MODIFY_DATE_TIME` datetime(0) DEFAULT NULL COMMENT ' 修改时间',
  `DEL_FLAG` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '逻辑删除 0正常 1删除',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_gather_info
-- ----------------------------
INSERT INTO `xt_gather_info` VALUES ('03208ff4d2574cf2af4913d09e667c4b', 'a22edfca51c341a8adf708fabc90af36', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-08-26 14:17:54', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('0c03cff4813c49bc9d95f42ed5b377b9', 'a22edfca51c341a8adf708fabc90af36', '1', 'a412380b95354a61ae50e6fe48fe4815', '2020-08-27 11:36:29', 'admin', NULL, NULL, '0');
INSERT INTO `xt_gather_info` VALUES ('1829da29e6834bc990243d2a3e8fe31f', '10025053', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:34:15', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('297cb18f3e52410fbba31daf3a5ec7a9', '10024992', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:34:15', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('2a002ca3cc2c45448219d73959feb2eb', '10053636', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:22:27', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('2ead381c7bcd4b3a8b6d6cc43efb186f', '10025053', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-08 09:40:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('2f8423552c644d12a394da571f0a8518', '10053635', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-09 08:46:18', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('3659f53097e7480ab32228e8414f20ed', '10053635', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 17:42:38', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('3aa7028f0e56446fa37175ddb48f39b4', '10025088', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 17:42:38', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('3d4b571d05db439686ef6494d01c2edc', '10053636', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 17:42:38', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('44c7751b7afc49b495f84318c8172a1a', '10053635', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-08 09:40:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('512511129a93490786af0d63bc429c53', '40288193535929d2015359784df70006', '1', 'a412380b95354a61ae50e6fe48fe4815', '2020-08-26 14:17:54', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('6177190d32d348aaa958acbb6a17e850', '10025053', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-09 08:46:18', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('64a4fb690283488eb6fe32b78ccf4e22', '10025088', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-09 08:46:18', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('6561612225e342939d9b57ab521d3ded', 'a22edfca51c341a8adf708fabc90af36', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-08-27 11:29:55', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('66390d1094d44bbf8c954f858dfce4db', '10053635', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:22:27', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('69155aaf99764cefb1b31debd4e72b3d', '10024992', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-08 09:40:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('74bc77a00be647a593c20c37b1dc5945', '10025088', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-08 09:40:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('7a006b10bd7048b581a2c5a123b676e4', '40288193535929d2015359784df70006', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-08-27 11:29:55', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('7e965e8bcd664344976042d2110164b7', '10025053', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 17:42:38', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('8c7cadce44b540b68295ffc55bf408cd', '10024992', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-09 08:46:18', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('907b4e6fabf24b60949df70678a0dbd7', '40288193535929d2015359784df70006', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-08-27 11:36:29', 'admin', NULL, NULL, '0');
INSERT INTO `xt_gather_info` VALUES ('936366ee788049dcb81986e5c0ac61c2', 'a22edfca51c341a8adf708fabc90af36', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-09 08:46:18', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('ab187d854dac4fcdad5cca4a58084a96', '10053635', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:34:15', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('c0f2680f794243b7963659cc7a467e9b', '10053636', '1', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-08 09:40:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('c1ae77d4277d4af6908ae540b20a787e', '10053636', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-09 08:46:18', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('c9392a86abd44137852d751b72d93ae4', 'a22edfca51c341a8adf708fabc90af36', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-08 09:40:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('da7b22a5b40d4470bb52a2fb9e597f6e', '10053636', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:34:15', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('dde1cf2100c3431c9cb068552ce239a1', '10025088', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 16:34:15', 'admin', NULL, NULL, '1');
INSERT INTO `xt_gather_info` VALUES ('f0680d4345334efb9bcdfd9ee994d8d6', '10024992', '0', 'a412380b95354a61ae50e6fe48fe4815', '2020-07-07 17:42:38', 'admin', NULL, NULL, '1');

-- ----------------------------
-- Table structure for xt_group
-- ----------------------------
DROP TABLE IF EXISTS `xt_group`;
CREATE TABLE `xt_group`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `descrption` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '描述',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `common_type_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用类型Id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户组' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_group
-- ----------------------------
INSERT INTO `xt_group` VALUES ('402880ea70382c5d0170382cb4190001', 'www', 'www', '2020-02-12 00:00:00', NULL, '40288128542d15f701542d50f3c50002');
INSERT INTO `xt_group` VALUES ('f323fd3d44dc4b309600cdf58a873a8f', '111', '222', '2020-04-02 16:21:33', NULL, '40288128542d15f701542d50f3c50002');

-- ----------------------------
-- Table structure for xt_group_user
-- ----------------------------
DROP TABLE IF EXISTS `xt_group_user`;
CREATE TABLE `xt_group_user`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  `user_group_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户组Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_group_user_user_id_xt_user_`(`user_id`) USING BTREE,
  INDEX `xt_group_user_user_group_id_xt`(`user_group_id`) USING BTREE,
  CONSTRAINT `xt_group_user_ibfk_1` FOREIGN KEY (`user_group_id`) REFERENCES `xt_group` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_group_user_ibfk_2` FOREIGN KEY (`user_group_id`) REFERENCES `xt_group` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_group_user_ibfk_3` FOREIGN KEY (`user_id`) REFERENCES `xt_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户组-用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_login_record
-- ----------------------------
DROP TABLE IF EXISTS `xt_login_record`;
CREATE TABLE `xt_login_record`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `contents` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '内容',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  `ip` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '登录IP',
  `address` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '登录地点',
  `login_time` datetime(0) DEFAULT NULL COMMENT '登录时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_login_record_user_id_xt_use`(`user_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户登录记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_login_record
-- ----------------------------
INSERT INTO `xt_login_record` VALUES ('01e1784d02a64615a623affa25b4abc3', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 15:25:32');
INSERT INTO `xt_login_record` VALUES ('03a691d7e1044a1cbe24ae098fa89dc7', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-01 16:53:54');
INSERT INTO `xt_login_record` VALUES ('10cbe1532cc34e4c823144bc86a86589', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 14:03:30');
INSERT INTO `xt_login_record` VALUES ('138971fda71041468ce6e6d795925446', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 16:19:24');
INSERT INTO `xt_login_record` VALUES ('14bdb0aa78244dd8943308fbafa335b3', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 14:51:02');
INSERT INTO `xt_login_record` VALUES ('2da25f4241d24223880fb3ba89f040a6', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 09:26:04');
INSERT INTO `xt_login_record` VALUES ('3c49559b1f154baeabbb8b594e6b838d', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 09:12:17');
INSERT INTO `xt_login_record` VALUES ('4bf27aaac746421389f288908b9bdc07', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-17 16:01:05');
INSERT INTO `xt_login_record` VALUES ('4c6490f475104a7896954d8aa8975388', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 15:52:35');
INSERT INTO `xt_login_record` VALUES ('51886f1d76224a20a4b59153e3c6ab23', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-01 17:16:19');
INSERT INTO `xt_login_record` VALUES ('51cd1fe2ff19453794c51e247e8679c5', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 14:37:00');
INSERT INTO `xt_login_record` VALUES ('6053c659b504440a932c3d2552c36553', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 11:07:23');
INSERT INTO `xt_login_record` VALUES ('69cb3f6f4f304f028788b621ecac895b', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 11:08:07');
INSERT INTO `xt_login_record` VALUES ('7f46060c28ea46a0a67b6492a64f99b5', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 11:09:37');
INSERT INTO `xt_login_record` VALUES ('87fdf1be93634a9ea90860d38f957c7b', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-01 16:56:14');
INSERT INTO `xt_login_record` VALUES ('9f7ec05f1e9640bab03aa3988133f1a4', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-21 17:06:52');
INSERT INTO `xt_login_record` VALUES ('a1887829f5a049a5a2a772ef3912302b', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-01 17:19:05');
INSERT INTO `xt_login_record` VALUES ('b56a891a226a48a0a77a37e74c976203', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 08:29:08');
INSERT INTO `xt_login_record` VALUES ('d184f116fea942568c62019122a741af', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-01 17:18:35');
INSERT INTO `xt_login_record` VALUES ('d6f8370064c342b2abfe2b827117597f', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-01 17:01:32');
INSERT INTO `xt_login_record` VALUES ('dea10d2116d44329b9a502a6057906d5', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-10-12 11:01:04');
INSERT INTO `xt_login_record` VALUES ('deee44d4d5874371892191f1e57d06df', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-21 17:06:59');
INSERT INTO `xt_login_record` VALUES ('f18608621b814050818cae3b0e03d014', '登陆成功', '40288193535929d2015359784df70006', '0:0:0:0:0:0:0:1', NULL, '2020-09-17 16:04:09');

-- ----------------------------
-- Table structure for xt_num_flownum
-- ----------------------------
DROP TABLE IF EXISTS `xt_num_flownum`;
CREATE TABLE `xt_num_flownum`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `sys_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '业务类型标识',
  `rule_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编号规则CODE',
  `at_year` varchar(4) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '年度（不用）',
  `at_month` varchar(2) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '月份（不用）',
  `flow_num` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '自增数',
  `update_time` datetime(0) DEFAULT NULL COMMENT '更新时间',
  `update_user` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '更新人员',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `creator` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '编号自增流水号' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_num_flownum
-- ----------------------------
INSERT INTO `xt_num_flownum` VALUES ('01c5376228164e088aa9ea7263c37db1', '6e06b53d2539425595196578e74e116donlyExpr202005134', 'onlyExpr', NULL, NULL, '000008', '2020-05-13 09:59:47', NULL, '2020-05-13 08:51:08', NULL);
INSERT INTO `xt_num_flownum` VALUES ('0ddcf9f55104424981825a8568f24779', 'authUrlPattern3onlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-08-28 14:32:51', NULL);
INSERT INTO `xt_num_flownum` VALUES ('0e8df5d0aecc4a28bd9630e7cf5d257c', '6e06b53d2539425595196578e74e116donlyExpr202005129', 'onlyExpr', NULL, NULL, '000001', NULL, NULL, '2020-05-08 15:25:34', NULL);
INSERT INTO `xt_num_flownum` VALUES ('110aa1a66ead4bf6a0ea64a9950d257a', 'scoreonlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-06-11 16:25:28', NULL);
INSERT INTO `xt_num_flownum` VALUES ('2c91981d7139df8d017139e400d80000', '001onlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-04-02 15:56:16', NULL);
INSERT INTO `xt_num_flownum` VALUES ('2c919829713d8b7101713d95cd540002', '003onlyExpr', 'onlyExpr', NULL, NULL, '2', '2020-04-17 09:41:25', NULL, '2020-04-03 09:09:20', NULL);
INSERT INTO `xt_num_flownum` VALUES ('2c919829713d8b7101713d960a600003', '123onlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-04-03 09:09:35', NULL);
INSERT INTO `xt_num_flownum` VALUES ('2c919829715230230171534863ca0002', '2c91982971523023017152a6b3340001onlyExpr20200498', 'onlyExpr', NULL, NULL, '000004', '2020-04-07 14:34:46', NULL, '2020-04-07 14:16:25', NULL);
INSERT INTO `xt_num_flownum` VALUES ('4028818a703cbf9401703cc1c7590001', '4028818a703c20e901703c602625008donlyExpr20200244', 'onlyExpr', NULL, NULL, '000003', '2020-02-13 19:01:02', NULL, '2020-02-13 12:14:57', NULL);
INSERT INTO `xt_num_flownum` VALUES ('4028818a703cbf9401703cc53b5e0003', 'reply_textonlyExpr', 'onlyExpr', NULL, NULL, '6', '2020-05-09 15:36:49', NULL, '2020-02-13 12:18:44', NULL);
INSERT INTO `xt_num_flownum` VALUES ('4028818a704191c40170419365f40001', '4028818a703c20e901703c602625008donlyExpr20200245', 'onlyExpr', NULL, NULL, '000002', '2020-02-14 11:44:43', NULL, '2020-02-14 10:42:24', NULL);
INSERT INTO `xt_num_flownum` VALUES ('402886295a357316015a3573c3ae0002', 'TNewsonlyExpr', 'onlyExpr', NULL, NULL, '34', '2017-04-04 10:13:26', NULL, '2017-02-13 11:11:03', NULL);
INSERT INTO `xt_num_flownum` VALUES ('4a3ecc3ab733417591a6124f6bb32232', '2f94a6819d4c47599674fcfbb988aa28onlyExpr202008218', 'onlyExpr', NULL, NULL, '000001', NULL, NULL, '2020-08-05 14:26:37', NULL);
INSERT INTO `xt_num_flownum` VALUES ('4d97ffe6753d4b14bebf05242f156f05', 'processScore1onlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-06-11 16:24:33', NULL);
INSERT INTO `xt_num_flownum` VALUES ('7cbaa8aae4434a29a55f81e2c6c291d7', 'secretonlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-04-28 10:38:17', NULL);
INSERT INTO `xt_num_flownum` VALUES ('8bfd4e9f22ba4a7987b3843d814aa7b0', 'wxd6b5d58fd410d7fconlyExpr', 'onlyExpr', NULL, NULL, '16', '2020-05-06 09:02:47', NULL, '2020-04-30 15:53:15', NULL);
INSERT INTO `xt_num_flownum` VALUES ('8e04de28843e4dcd8f6cebfd97c6988e', '6e06b53d2539425595196578e74e116donlyExpr202005133', 'onlyExpr', NULL, NULL, '000007', '2020-05-12 15:45:16', NULL, '2020-05-12 09:56:11', NULL);
INSERT INTO `xt_num_flownum` VALUES ('b1743296ab5646d0a48c4ab0dbfcac6e', 'wechatTypeonlyExpr', 'onlyExpr', NULL, NULL, '3', '2020-04-20 10:37:17', NULL, '2020-04-20 10:36:26', NULL);
INSERT INTO `xt_num_flownum` VALUES ('c00b2d99155b4bcfb821e1d2f5145a8c', '2f94a6819d4c47599674fcfbb988aa28onlyExpr202005134', 'onlyExpr', NULL, NULL, '000002', '2020-05-13 10:19:42', NULL, '2020-05-13 09:58:54', NULL);
INSERT INTO `xt_num_flownum` VALUES ('c2df9396b0c5447d85f60d88fd296cb0', 'authUrlPatternonlyExpr', 'onlyExpr', NULL, NULL, '2', '2020-08-05 16:06:01', NULL, '2020-04-29 10:10:42', NULL);
INSERT INTO `xt_num_flownum` VALUES ('c6232c151f5f4245b3ea396dd9cac28e', 'quatScoreonlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-06-11 16:23:35', NULL);
INSERT INTO `xt_num_flownum` VALUES ('ca64d2ada1fc479588501012a623e9e0', '2f94a6819d4c47599674fcfbb988aa28onlyExpr202004121', 'onlyExpr', NULL, NULL, '000015', '2020-04-30 15:52:54', NULL, '2020-04-30 08:48:56', NULL);
INSERT INTO `xt_num_flownum` VALUES ('e0839ad011df4808959584f003b96cb6', '2f94a6819d4c47599674fcfbb988aa28onlyExpr202008239', 'onlyExpr', NULL, NULL, '000001', NULL, NULL, '2020-08-26 15:30:16', NULL);
INSERT INTO `xt_num_flownum` VALUES ('f503fd43429f4ff692cb40f79ba718dc', 'appIdonlyExpr', 'onlyExpr', NULL, NULL, '1', NULL, NULL, '2020-04-28 10:38:01', NULL);

-- ----------------------------
-- Table structure for xt_num_rule
-- ----------------------------
DROP TABLE IF EXISTS `xt_num_rule`;
CREATE TABLE `xt_num_rule`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编号规则代码',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编号规则名称',
  `sys_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在系统名称(不用）',
  `sys_code` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在系统编码',
  `rule` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编号规则',
  `make_time` datetime(0) DEFAULT NULL COMMENT '规则制制时间',
  `make_user` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '规则制定人员',
  `description` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '规则说明',
  `rule_len` int(11) DEFAULT NULL COMMENT '编号长度',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `creator` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人员',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '编号规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_num_segment
-- ----------------------------
DROP TABLE IF EXISTS `xt_num_segment`;
CREATE TABLE `xt_num_segment`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'ID',
  `seg_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '段代号',
  `seg_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '段名称',
  `seg_limits` int(11) DEFAULT NULL COMMENT '公有/私有',
  `system_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '系统简称',
  `system_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '系统名称',
  `seg_clz_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '实现类名称全称',
  `seg_url` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '实现类所在路径',
  `seg_content` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '实现类内容',
  `sup_format` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '支持格式',
  `sup_format_desc` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '支持格式描述',
  `seg_len` int(11) DEFAULT NULL COMMENT '长度',
  `creator` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建者',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `description` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '编号规则段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_operate_log
-- ----------------------------
DROP TABLE IF EXISTS `xt_operate_log`;
CREATE TABLE `xt_operate_log`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `CONTENTS` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_USER` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SORTED_NUM` int(11) DEFAULT NULL,
  `START_TIME` datetime(0) DEFAULT NULL,
  `TYPE` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `USER_ID` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `USER_NAME` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_private_dict
-- ----------------------------
DROP TABLE IF EXISTS `xt_private_dict`;
CREATE TABLE `xt_private_dict`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `CHINESE_NAME` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CODE` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `CREATE_USER` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `ENGLISH_NAME` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `INT_VALS` int(11) DEFAULT NULL,
  `LOGICAL_DELETED` int(11) DEFAULT NULL,
  `OBJ_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `RET_INTA` int(11) DEFAULT NULL,
  `RET_INTB` int(11) DEFAULT NULL,
  `RET_INTB3` int(11) DEFAULT NULL,
  `RET_VARA` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `RETVARB` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `RETVARBC` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SORTED_NUM` int(11) DEFAULT NULL,
  `STR_VALS` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_private_type
-- ----------------------------
DROP TABLE IF EXISTS `xt_private_type`;
CREATE TABLE `xt_private_type`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `CODE` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CODE2` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `ICONS` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `LOGICAL_DELETED` int(11) DEFAULT NULL,
  `OBJ_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `PID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `REMARK` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SORTED_ORDER` int(11) DEFAULT NULL,
  `STATUS` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `TYPENAME` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `USER_ID` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_qrcodes
-- ----------------------------
DROP TABLE IF EXISTS `xt_qrcodes`;
CREATE TABLE `xt_qrcodes`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `system_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所属系统Id',
  `commom_type_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '通用类型id(CTYPE)',
  `pic_attach_id` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '底图(ATTID)',
  `pic_len` float DEFAULT NULL COMMENT '底图长',
  `pic_width` float DEFAULT NULL COMMENT '底图宽',
  `qrcode_content` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '二维码内容模板',
  `back_width` float DEFAULT NULL COMMENT '二维码底宽高',
  `qrcode_width` float DEFAULT NULL COMMENT '二维码宽高',
  `display_conents` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '显示文字',
  `display_pics` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '显示图片',
  `service_method` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '服务名及方法（DICT)',
  `create_user` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序',
  `remark` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `jump_way` int(11) DEFAULT NULL COMMENT '跳转方式',
  `qr_posx` float DEFAULT NULL COMMENT '二维码x坐标',
  `qr_posy` float DEFAULT NULL COMMENT '二维码y坐标',
  `param` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '预留参数服务名及方法',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '通用二维码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_qrcodes
-- ----------------------------
INSERT INTO `xt_qrcodes` VALUES ('852cd3f56394404fbe29fa4e145f08d0', 'fxkj_ewm', '方兴科技小程序的二维码', NULL, '693827a06535421d8a677f516536f9a0', 'f5a939927053bb470171ca12b1ca0019', 200, 200, '', 200, 200, '', '<imgs method=><img href=\'\' xy=\'2000,2000\' size=\'2000,2000\' rotate=\'\'method=\'\'></img> </imgs>', '', NULL, NULL, NULL, '', NULL, 200, 200, NULL);

-- ----------------------------
-- Table structure for xt_qrcodes_record
-- ----------------------------
DROP TABLE IF EXISTS `xt_qrcodes_record`;
CREATE TABLE `xt_qrcodes_record`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `CREATE_USER` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `IP` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_ADDR` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_DEVICE` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_PHONE` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_TIME` datetime(0) DEFAULT NULL,
  `QRCODE_CONTENT` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `QRCODE_IMGS` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `SORTED_NUM` int(11) DEFAULT NULL,
  `TOKEN` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `USER_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `QRCODE_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '二维码生成记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_region
-- ----------------------------
DROP TABLE IF EXISTS `xt_region`;
CREATE TABLE `xt_region`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '区划id',
  `name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `short_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '简称',
  `all_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '全称',
  `at_level` int(11) DEFAULT NULL COMMENT '等级',
  `code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '编码',
  `parent_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '上级区划Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `country_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在国家Id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_region_country_id_xt_countr`(`country_id`) USING BTREE,
  INDEX `FKFBD48197A89CFC7B`(`country_id`) USING BTREE,
  CONSTRAINT `xt_region_ibfk_1` FOREIGN KEY (`country_id`) REFERENCES `xt_country` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_region_ibfk_2` FOREIGN KEY (`country_id`) REFERENCES `xt_country` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '行政区划' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_region
-- ----------------------------
INSERT INTO `xt_region` VALUES ('11', '北京市', '北京市', '北京市', 1, '11', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1101', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '1101', '11', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110101', '东城区', '东城区', '东城区', 3, '110101', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110102', '西城区', '西城区', '西城区', 3, '110102', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110103', '崇文区', '崇文区', '崇文区', 3, '110103', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110104', '宣武区', '宣武区', '宣武区', 3, '110104', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110105', '朝阳区', '朝阳区', '朝阳区', 3, '110105', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110106', '丰台区', '丰台区', '丰台区', 3, '110106', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110107', '石景山区', '石景山区', '石景山区', 3, '110107', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110108', '海淀区', '海淀区', '海淀区', 3, '110108', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110109', '门头沟区', '门头沟区', '门头沟区', 3, '110109', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110111', '房山区', '房山区', '房山区', 3, '110111', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110112', '通州区', '通州区', '通州区', 3, '110112', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110113', '顺义区', '顺义区', '顺义区', 3, '110113', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110114', '昌平区', '昌平区', '昌平区', 3, '110114', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110115', '大兴区', '大兴区', '大兴区', 3, '110115', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110116', '怀柔区', '怀柔区', '怀柔区', 3, '110116', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110117', '平谷区', '平谷区', '平谷区', 3, '110117', '1101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1102', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '1102', '11', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110228', '密云县', '密云县', '密云县', 3, '110228', '1102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('110229', '延庆县', '延庆县', '延庆县', 3, '110229', '1102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('12', '天津市', '天津市', '天津市', 1, '12', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1201', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '1201', '12', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120101', '和平区', '和平区', '和平区', 3, '120101', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120102', '河东区', '河东区', '河东区', 3, '120102', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120103', '河西区', '河西区', '河西区', 3, '120103', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120104', '南开区', '南开区', '南开区', 3, '120104', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120105', '河北区', '河北区', '河北区', 3, '120105', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120106', '红桥区', '红桥区', '红桥区', 3, '120106', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120107', '塘沽区', '塘沽区', '塘沽区', 3, '120107', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120108', '汉沽区', '汉沽区', '汉沽区', 3, '120108', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120109', '大港区', '大港区', '大港区', 3, '120109', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120110', '东丽区', '东丽区', '东丽区', 3, '120110', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120111', '西青区', '西青区', '西青区', 3, '120111', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120112', '津南区', '津南区', '津南区', 3, '120112', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120113', '北辰区', '北辰区', '北辰区', 3, '120113', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120114', '武清区', '武清区', '武清区', 3, '120114', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120115', '宝坻区', '宝坻区', '宝坻区', 3, '120115', '1201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1202', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '1202', '12', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120221', '宁河县', '宁河县', '宁河县', 3, '120221', '1202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120223', '静海县', '静海县', '静海县', 3, '120223', '1202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('120225', '蓟县', '蓟县', '蓟县', 3, '120225', '1202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('13', '河北省', '河北省', '河北省', 1, '13', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1301', '石家庄市', '石家庄市', '石家庄市', 2, '1301', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130102', '长安区', '长安区', '长安区', 3, '130102', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130103', '桥东区', '桥东区', '桥东区', 3, '130103', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130104', '桥西区', '桥西区', '桥西区', 3, '130104', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130105', '新华区', '新华区', '新华区', 3, '130105', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130106', '开发区', '开发区', '开发区', 3, '130106', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130107', '井陉矿区', '井陉矿区', '井陉矿区', 3, '130107', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130108', '裕华区', '裕华区', '裕华区', 3, '130108', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130121', '井陉县', '井陉县', '井陉县', 3, '130121', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130123', '正定县', '正定县', '正定县', 3, '130123', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130124', '栾城县', '栾城县', '栾城县', 3, '130124', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130125', '行唐县', '行唐县', '行唐县', 3, '130125', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130126', '灵寿县', '灵寿县', '灵寿县', 3, '130126', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130127', '高邑县', '高邑县', '高邑县', 3, '130127', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130128', '深泽县', '深泽县', '深泽县', 3, '130128', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130129', '赞皇县', '赞皇县', '赞皇县', 3, '130129', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130130', '无极县', '无极县', '无极县', 3, '130130', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130131', '平山县', '平山县', '平山县', 3, '130131', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130132', '元氏县', '元氏县', '元氏县', 3, '130132', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130133', '赵县', '赵县', '赵县', 3, '130133', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130181', '辛集市', '辛集市', '辛集市', 3, '130181', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130182', '藁城市', '藁城市', '藁城市', 3, '130182', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130183', '晋州市', '晋州市', '晋州市', 3, '130183', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130184', '新乐市', '新乐市', '新乐市', 3, '130184', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130185', '鹿泉市', '鹿泉市', '鹿泉市', 3, '130185', '1301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1302', '唐山市', '唐山市', '唐山市', 2, '1302', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130202', '路南区', '路南区', '路南区', 3, '130202', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130203', '路北区', '路北区', '路北区', 3, '130203', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130204', '古冶区', '古冶区', '古冶区', 3, '130204', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130205', '开平区', '开平区', '开平区', 3, '130205', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130207', '丰南区', '丰南区', '丰南区', 3, '130207', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130208', '丰润区', '丰润区', '丰润区', 3, '130208', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130223', '滦县', '滦县', '滦县', 3, '130223', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130224', '滦南县', '滦南县', '滦南县', 3, '130224', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130225', '乐亭县', '乐亭县', '乐亭县', 3, '130225', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130227', '迁西县', '迁西县', '迁西县', 3, '130227', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130229', '玉田县', '玉田县', '玉田县', 3, '130229', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130230', '唐海县', '唐海县', '唐海县', 3, '130230', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130281', '遵化市', '遵化市', '遵化市', 3, '130281', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130283', '迁安市', '迁安市', '迁安市', 3, '130283', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130291', '芦台经济技术开发区', '芦台经济技术开发区', '芦台经济技术开发区', 3, '130291', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130292', '汉沽管理区', '汉沽管理区', '汉沽管理区', 3, '130292', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130293', '高新技术开发区', '高新技术开发区', '高新技术开发区', 3, '130293', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130294', '南堡开发区', '南堡开发区', '南堡开发区', 3, '130294', '1302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1303', '秦皇岛市', '秦皇岛市', '秦皇岛市', 2, '1303', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130302', '海港区', '海港区', '海港区', 3, '130302', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130303', '山海关区', '山海关区', '山海关区', 3, '130303', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130304', '北戴河区', '北戴河区', '北戴河区', 3, '130304', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130321', '青龙满族自治县', '青龙满族自治县', '青龙满族自治县', 3, '130321', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130322', '昌黎县', '昌黎县', '昌黎县', 3, '130322', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130323', '抚宁县', '抚宁县', '抚宁县', 3, '130323', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130324', '卢龙县', '卢龙县', '卢龙县', 3, '130324', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130325', '秦皇岛市开发区', '秦皇岛市开发区', '秦皇岛市开发区', 3, '130325', '1303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1304', '邯郸市', '邯郸市', '邯郸市', 2, '1304', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130402', '邯山区', '邯山区', '邯山区', 3, '130402', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130403', '丛台区', '丛台区', '丛台区', 3, '130403', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130404', '复兴区', '复兴区', '复兴区', 3, '130404', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130406', '峰峰矿区', '峰峰矿区', '峰峰矿区', 3, '130406', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130421', '邯郸县', '邯郸县', '邯郸县', 3, '130421', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130423', '临漳县', '临漳县', '临漳县', 3, '130423', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130424', '成安县', '成安县', '成安县', 3, '130424', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130425', '大名县', '大名县', '大名县', 3, '130425', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130426', '涉县', '涉县', '涉县', 3, '130426', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130427', '磁县', '磁县', '磁县', 3, '130427', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130428', '肥乡县', '肥乡县', '肥乡县', 3, '130428', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130429', '永年县', '永年县', '永年县', 3, '130429', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130430', '邱县', '邱县', '邱县', 3, '130430', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130431', '鸡泽县', '鸡泽县', '鸡泽县', 3, '130431', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130432', '广平县', '广平县', '广平县', 3, '130432', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130433', '馆陶县', '馆陶县', '馆陶县', 3, '130433', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130434', '魏县', '魏县', '魏县', 3, '130434', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130435', '曲周县', '曲周县', '曲周县', 3, '130435', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130481', '武安市', '武安市', '武安市', 3, '130481', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130482', '马头生态工业城', '马头生态工业城', '马头生态工业城', 3, '130482', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130483', '高开区', '高开区', '高开区', 3, '130483', '1304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1305', '邢台市', '邢台市', '邢台市', 2, '1305', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130502', '桥东区', '桥东区', '桥东区', 3, '130502', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130503', '桥西区', '桥西区', '桥西区', 3, '130503', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130504', '高开区', '高开区', '高开区', 3, '130504', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130505', '大曹庄管理区', '大曹庄管理区', '大曹庄管理区', 3, '130505', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130521', '邢台县', '邢台县', '邢台县', 3, '130521', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130522', '临城县', '临城县', '临城县', 3, '130522', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130523', '内丘县', '内丘县', '内丘县', 3, '130523', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130524', '柏乡县', '柏乡县', '柏乡县', 3, '130524', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130525', '隆尧县', '隆尧县', '隆尧县', 3, '130525', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130526', '任县', '任县', '任县', 3, '130526', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130527', '南和县', '南和县', '南和县', 3, '130527', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130528', '宁晋县', '宁晋县', '宁晋县', 3, '130528', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130529', '巨鹿县', '巨鹿县', '巨鹿县', 3, '130529', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130530', '新河县', '新河县', '新河县', 3, '130530', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130531', '广宗县', '广宗县', '广宗县', 3, '130531', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130532', '平乡县', '平乡县', '平乡县', 3, '130532', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130533', '威县', '威县', '威县', 3, '130533', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130534', '清河县', '清河县', '清河县', 3, '130534', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130535', '临西县', '临西县', '临西县', 3, '130535', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130581', '南宫市', '南宫市', '南宫市', 3, '130581', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130582', '沙河市', '沙河市', '沙河市', 3, '130582', '1305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1306', '保定市', '保定市', '保定市', 2, '1306', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130602', '新市区', '新市区', '新市区', 3, '130602', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130603', '北市区', '北市区', '北市区', 3, '130603', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130604', '南市区', '南市区', '南市区', 3, '130604', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130621', '满城县', '满城县', '满城县', 3, '130621', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130622', '清苑县', '清苑县', '清苑县', 3, '130622', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130623', '涞水县', '涞水县', '涞水县', 3, '130623', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130624', '阜平县', '阜平县', '阜平县', 3, '130624', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130625', '徐水县民政局', '徐水县民政局', '徐水县民政局', 3, '130625', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130626', '定兴县', '定兴县', '定兴县', 3, '130626', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130627', '唐县', '唐县', '唐县', 3, '130627', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130628', '高阳县', '高阳县', '高阳县', 3, '130628', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130629', '容城县', '容城县', '容城县', 3, '130629', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130630', '涞源县', '涞源县', '涞源县', 3, '130630', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130631', '望都县', '望都县', '望都县', 3, '130631', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130632', '安新县', '安新县', '安新县', 3, '130632', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130633', '易县', '易县', '易县', 3, '130633', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130634', '曲阳县', '曲阳县', '曲阳县', 3, '130634', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130635', '蠡县', '蠡县', '蠡县', 3, '130635', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130636', '顺平县', '顺平县', '顺平县', 3, '130636', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130637', '博野县', '博野县', '博野县', 3, '130637', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130638', '雄县', '雄县', '雄县', 3, '130638', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130681', '涿州市', '涿州市', '涿州市', 3, '130681', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130682', '定州市汇总', '定州市汇总', '定州市汇总', 3, '130682', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130683', '安国市', '安国市', '安国市', 3, '130683', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130684', '高碑店市', '高碑店市', '高碑店市', 3, '130684', '1306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1307', '张家口市', '张家口市', '张家口市', 2, '1307', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130702', '桥东区', '桥东区', '桥东区', 3, '130702', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130703', '桥西区', '桥西区', '桥西区', 3, '130703', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130705', '宣化区', '宣化区', '宣化区', 3, '130705', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130706', '下花园区', '下花园区', '下花园区', 3, '130706', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130721', '宣化县', '宣化县', '宣化县', 3, '130721', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130722', '张北县', '张北县', '张北县', 3, '130722', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130723', '康保县', '康保县', '康保县', 3, '130723', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130724', '沽源县', '沽源县', '沽源县', 3, '130724', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130725', '尚义县', '尚义县', '尚义县', 3, '130725', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130726', '蔚县', '蔚县', '蔚县', 3, '130726', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130727', '阳原县', '阳原县', '阳原县', 3, '130727', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130728', '怀安县', '怀安县', '怀安县', 3, '130728', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130729', '万全县', '万全县', '万全县', 3, '130729', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130730', '怀来县', '怀来县', '怀来县', 3, '130730', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130731', '涿鹿县', '涿鹿县', '涿鹿县', 3, '130731', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130732', '赤城县', '赤城县', '赤城县', 3, '130732', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130733', '崇礼县', '崇礼县', '崇礼县', 3, '130733', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130734', '察北管理区', '察北管理区', '察北管理区', 3, '130734', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130735', '塞北管理区', '塞北管理区', '塞北管理区', 3, '130735', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130736', '高新区', '高新区', '高新区', 3, '130736', '1307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1308', '承德市', '承德市', '承德市', 2, '1308', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130802', '双桥区', '双桥区', '双桥区', 3, '130802', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130803', '双滦区', '双滦区', '双滦区', 3, '130803', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130804', '鹰手营子矿区', '鹰手营子矿区', '鹰手营子矿区', 3, '130804', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130821', '承德县', '承德县', '承德县', 3, '130821', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130822', '兴仑', '兴仑', '兴仑', 3, '130822', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130823', '平泉县', '平泉县', '平泉县', 3, '130823', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130824', '滦平县', '滦平县', '滦平县', 3, '130824', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130825', '隆化县', '隆化县', '隆化县', 3, '130825', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130826', '丰宁满族自治县', '丰宁满族自治县', '丰宁满族自治县', 3, '130826', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130827', '宽城满族自治县', '宽城满族自治县', '宽城满族自治县', 3, '130827', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130828', '围场满族蒙古族自治县', '围场满族蒙古族自治县', '围场满族蒙古族自治县', 3, '130828', '1308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1309', '沧州市', '沧州市', '沧州市', 2, '1309', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130902', '新华区', '新华区', '新华区', 3, '130902', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130903', '运河区', '运河区', '运河区', 3, '130903', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130921', '沧县', '沧县', '沧县', 3, '130921', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130922', '青县', '青县', '青县', 3, '130922', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130923', '东光县', '东光县', '东光县', 3, '130923', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130924', '海兴县', '海兴县', '海兴县', 3, '130924', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130925', '盐山县', '盐山县', '盐山县', 3, '130925', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130926', '肃宁县', '肃宁县', '肃宁县', 3, '130926', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130927', '南皮县', '南皮县', '南皮县', 3, '130927', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130928', '吴桥县', '吴桥县', '吴桥县', 3, '130928', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130929', '献县', '献县', '献县', 3, '130929', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130930', '孟村回族自治县', '孟村回族自治县', '孟村回族自治县', 3, '130930', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130981', '泊头市', '泊头市', '泊头市', 3, '130981', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130982', '任丘市', '任丘市', '任丘市', 3, '130982', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130983', '黄骅市', '黄骅市', '黄骅市', 3, '130983', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130984', '河间市', '河间市', '河间市', 3, '130984', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130985', '中捷农场', '中捷农场', '中捷农场', 3, '130985', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('130986', '南大岗农场', '南大岗农场', '南大岗农场', 3, '130986', '1309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1310', '廊坊市', '廊坊市', '廊坊市', 2, '1310', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131002', '安次区', '安次区', '安次区', 3, '131002', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131003', '广阳区', '广阳区', '广阳区', 3, '131003', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131022', '固安县', '固安县', '固安县', 3, '131022', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131023', '永清县', '永清县', '永清县', 3, '131023', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131024', '香河县', '香河县', '香河县', 3, '131024', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131025', '大城县', '大城县', '大城县', 3, '131025', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131026', '文安县', '文安县', '文安县', 3, '131026', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131028', '大厂回族自治县', '大厂回族自治县', '大厂回族自治县', 3, '131028', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131081', '霸州市', '霸州市', '霸州市', 3, '131081', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131082', '三河市', '三河市', '三河市', 3, '131082', '1310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1311', '衡水市', '衡水市', '衡水市', 2, '1311', '13', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131102', '桃城区', '桃城区', '桃城区', 3, '131102', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131103', '高新区', '高新区', '高新区', 3, '131103', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131121', '枣强县', '枣强县', '枣强县', 3, '131121', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131122', '武邑县', '武邑县', '武邑县', 3, '131122', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131123', '武强县', '武强县', '武强县', 3, '131123', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131124', '饶阳县', '饶阳县', '饶阳县', 3, '131124', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131125', '安平县', '安平县', '安平县', 3, '131125', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131126', '故城县', '故城县', '故城县', 3, '131126', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131127', '景县', '景县', '景县', 3, '131127', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131128', '阜城县', '阜城县', '阜城县', 3, '131128', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131181', '冀州市', '冀州市', '冀州市', 3, '131181', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('131182', '深州市', '深州市', '深州市', 3, '131182', '1311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('14', '山西省', '山西省', '山西省', 1, '14', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1401', '太原市', '太原市', '太原市', 2, '1401', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140101', '市辖区', '市辖区', '市辖区', 3, '140101', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140105', '小店区', '小店区', '小店区', 3, '140105', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140106', '迎泽区', '迎泽区', '迎泽区', 3, '140106', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140107', '杏花岭区', '杏花岭区', '杏花岭区', 3, '140107', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140108', '尖草坪区', '尖草坪区', '尖草坪区', 3, '140108', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140109', '万柏林区', '万柏林区', '万柏林区', 3, '140109', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140110', '晋源区', '晋源区', '晋源区', 3, '140110', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140121', '清徐县', '清徐县', '清徐县', 3, '140121', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140122', '阳曲县', '阳曲县', '阳曲县', 3, '140122', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140123', '娄烦县', '娄烦县', '娄烦县', 3, '140123', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140181', '古交市', '古交市', '古交市', 3, '140181', '1401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1402', '大同市', '大同市', '大同市', 2, '1402', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140201', '市辖区', '市辖区', '市辖区', 3, '140201', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140202', '城区', '城区', '城区', 3, '140202', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140203', '矿区', '矿区', '矿区', 3, '140203', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140211', '南郊区', '南郊区', '南郊区', 3, '140211', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140212', '新荣区', '新荣区', '新荣区', 3, '140212', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140221', '阳高县', '阳高县', '阳高县', 3, '140221', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140222', '天镇县', '天镇县', '天镇县', 3, '140222', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140223', '广灵县', '广灵县', '广灵县', 3, '140223', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140224', '灵丘县', '灵丘县', '灵丘县', 3, '140224', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140225', '浑源县', '浑源县', '浑源县', 3, '140225', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140226', '左云县', '左云县', '左云县', 3, '140226', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140227', '大同县', '大同县', '大同县', 3, '140227', '1402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1403', '阳泉市', '阳泉市', '阳泉市', 2, '1403', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140301', '市辖区', '市辖区', '市辖区', 3, '140301', '1403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140302', '城区', '城区', '城区', 3, '140302', '1403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140303', '矿区', '矿区', '矿区', 3, '140303', '1403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140311', '郊区', '郊区', '郊区', 3, '140311', '1403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140321', '平定县', '平定县', '平定县', 3, '140321', '1403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140322', '盂县', '盂县', '盂县', 3, '140322', '1403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1404', '长治市', '长治市', '长治市', 2, '1404', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140401', '市辖区', '市辖区', '市辖区', 3, '140401', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140402', '城区', '城区', '城区', 3, '140402', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140411', '郊区', '郊区', '郊区', 3, '140411', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140421', '长治县', '长治县', '长治县', 3, '140421', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140423', '襄垣县', '襄垣县', '襄垣县', 3, '140423', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140424', '屯留县', '屯留县', '屯留县', 3, '140424', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140425', '平顺县', '平顺县', '平顺县', 3, '140425', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140426', '黎城县', '黎城县', '黎城县', 3, '140426', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140427', '壶关县', '壶关县', '壶关县', 3, '140427', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140428', '长子县', '长子县', '长子县', 3, '140428', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140429', '武乡县', '武乡县', '武乡县', 3, '140429', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140430', '沁县', '沁县', '沁县', 3, '140430', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140431', '沁源县', '沁源县', '沁源县', 3, '140431', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140481', '潞城市', '潞城市', '潞城市', 3, '140481', '1404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1405', '晋城市', '晋城市', '晋城市', 2, '1405', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140501', '市辖区', '市辖区', '市辖区', 3, '140501', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140502', '城区', '城区', '城区', 3, '140502', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140521', '沁水县', '沁水县', '沁水县', 3, '140521', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140522', '阳城县', '阳城县', '阳城县', 3, '140522', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140524', '陵川县', '陵川县', '陵川县', 3, '140524', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140525', '泽州县', '泽州县', '泽州县', 3, '140525', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140581', '高平市', '高平市', '高平市', 3, '140581', '1405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1406', '朔州市', '朔州市', '朔州市', 2, '1406', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140601', '市辖区', '市辖区', '市辖区', 3, '140601', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140602', '朔城区', '朔城区', '朔城区', 3, '140602', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140603', '平鲁区', '平鲁区', '平鲁区', 3, '140603', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140621', '山阴县', '山阴县', '山阴县', 3, '140621', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140622', '应县', '应县', '应县', 3, '140622', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140623', '右玉县', '右玉县', '右玉县', 3, '140623', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140624', '怀仁县', '怀仁县', '怀仁县', 3, '140624', '1406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1407', '晋中市', '晋中市', '晋中市', 2, '1407', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140701', '市辖区', '市辖区', '市辖区', 3, '140701', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140702', '榆次区', '榆次区', '榆次区', 3, '140702', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140721', '榆社县', '榆社县', '榆社县', 3, '140721', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140722', '左权县', '左权县', '左权县', 3, '140722', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140723', '和顺县', '和顺县', '和顺县', 3, '140723', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140724', '昔阳县', '昔阳县', '昔阳县', 3, '140724', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140725', '寿阳县', '寿阳县', '寿阳县', 3, '140725', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140726', '太谷县', '太谷县', '太谷县', 3, '140726', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140727', '祁县', '祁县', '祁县', 3, '140727', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140728', '平遥县', '平遥县', '平遥县', 3, '140728', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140729', '灵石县', '灵石县', '灵石县', 3, '140729', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140781', '介休市', '介休市', '介休市', 3, '140781', '1407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1408', '运城市', '运城市', '运城市', 2, '1408', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140801', '市辖区', '市辖区', '市辖区', 3, '140801', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140802', '盐湖区', '盐湖区', '盐湖区', 3, '140802', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140821', '临猗县', '临猗县', '临猗县', 3, '140821', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140822', '万荣县', '万荣县', '万荣县', 3, '140822', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140823', '闻喜县', '闻喜县', '闻喜县', 3, '140823', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140824', '稷山县', '稷山县', '稷山县', 3, '140824', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140825', '新绛县', '新绛县', '新绛县', 3, '140825', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140826', '绛县', '绛县', '绛县', 3, '140826', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140827', '垣曲县', '垣曲县', '垣曲县', 3, '140827', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140828', '夏县', '夏县', '夏县', 3, '140828', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140829', '平陆县', '平陆县', '平陆县', 3, '140829', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140830', '芮城县', '芮城县', '芮城县', 3, '140830', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140881', '永济市', '永济市', '永济市', 3, '140881', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140882', '河津市', '河津市', '河津市', 3, '140882', '1408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1409', '忻州市', '忻州市', '忻州市', 2, '1409', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140901', '市辖区', '市辖区', '市辖区', 3, '140901', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140902', '忻府区', '忻府区', '忻府区', 3, '140902', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140921', '定襄县', '定襄县', '定襄县', 3, '140921', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140922', '五台县', '五台县', '五台县', 3, '140922', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140923', '代县', '代县', '代县', 3, '140923', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140924', '繁峙县', '繁峙县', '繁峙县', 3, '140924', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140925', '宁武县', '宁武县', '宁武县', 3, '140925', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140926', '静乐县', '静乐县', '静乐县', 3, '140926', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140927', '神池县', '神池县', '神池县', 3, '140927', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140928', '五寨县', '五寨县', '五寨县', 3, '140928', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140929', '岢岚县', '岢岚县', '岢岚县', 3, '140929', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140930', '河曲县', '河曲县', '河曲县', 3, '140930', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140931', '保德县', '保德县', '保德县', 3, '140931', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140932', '偏关县', '偏关县', '偏关县', 3, '140932', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('140981', '原平市', '原平市', '原平市', 3, '140981', '1409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1410', '临汾市', '临汾市', '临汾市', 2, '1410', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141001', '市辖区', '市辖区', '市辖区', 3, '141001', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141002', '尧都区', '尧都区', '尧都区', 3, '141002', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141021', '曲沃县', '曲沃县', '曲沃县', 3, '141021', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141022', '翼城县', '翼城县', '翼城县', 3, '141022', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141023', '襄汾县', '襄汾县', '襄汾县', 3, '141023', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141024', '洪洞县', '洪洞县', '洪洞县', 3, '141024', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141025', '古县', '古县', '古县', 3, '141025', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141026', '安泽县', '安泽县', '安泽县', 3, '141026', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141027', '浮山县', '浮山县', '浮山县', 3, '141027', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141028', '吉县', '吉县', '吉县', 3, '141028', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141029', '乡宁县', '乡宁县', '乡宁县', 3, '141029', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141030', '大宁县', '大宁县', '大宁县', 3, '141030', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141031', '隰县', '隰县', '隰县', 3, '141031', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141032', '永和县', '永和县', '永和县', 3, '141032', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141033', '蒲县', '蒲县', '蒲县', 3, '141033', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141034', '汾西县', '汾西县', '汾西县', 3, '141034', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141081', '侯马市', '侯马市', '侯马市', 3, '141081', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141082', '霍州市', '霍州市', '霍州市', 3, '141082', '1410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1411', '吕梁市', '吕梁市', '吕梁市', 2, '1411', '14', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141101', '市辖区', '市辖区', '市辖区', 3, '141101', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141102', '离石区', '离石区', '离石区', 3, '141102', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141121', '文水县', '文水县', '文水县', 3, '141121', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141122', '交城县', '交城县', '交城县', 3, '141122', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141123', '兴县', '兴县', '兴县', 3, '141123', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141124', '临县', '临县', '临县', 3, '141124', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141125', '柳林县', '柳林县', '柳林县', 3, '141125', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141126', '石楼县', '石楼县', '石楼县', 3, '141126', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141127', '岚县', '岚县', '岚县', 3, '141127', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141128', '方山县', '方山县', '方山县', 3, '141128', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141129', '中阳县', '中阳县', '中阳县', 3, '141129', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141130', '交口县', '交口县', '交口县', 3, '141130', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141181', '孝义市', '孝义市', '孝义市', 3, '141181', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('141182', '汾阳市', '汾阳市', '汾阳市', 3, '141182', '1411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('15', '内蒙古自治区', '内蒙古自治区', '内蒙古自治区', 1, '15', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1501', '呼和浩特市', '呼和浩特市', '呼和浩特市', 2, '1501', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150101', '市辖区', '市辖区', '市辖区', 3, '150101', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150102', '新城区', '新城区', '新城区', 3, '150102', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150103', '回民区', '回民区', '回民区', 3, '150103', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150104', '玉泉区', '玉泉区', '玉泉区', 3, '150104', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150105', '赛罕区', '赛罕区', '赛罕区', 3, '150105', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150121', '土默特左旗', '土默特左旗', '土默特左旗', 3, '150121', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150122', '托克托县', '托克托县', '托克托县', 3, '150122', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150123', '和林格尔县', '和林格尔县', '和林格尔县', 3, '150123', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150124', '清水河县', '清水河县', '清水河县', 3, '150124', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150125', '武川县', '武川县', '武川县', 3, '150125', '1501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1502', '包头市', '包头市', '包头市', 2, '1502', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150201', '市辖区', '市辖区', '市辖区', 3, '150201', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150202', '东河区', '东河区', '东河区', 3, '150202', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150203', '昆都仑区', '昆都仑区', '昆都仑区', 3, '150203', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150204', '青山区', '青山区', '青山区', 3, '150204', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150205', '石拐区', '石拐区', '石拐区', 3, '150205', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150206', '白云矿区', '白云矿区', '白云矿区', 3, '150206', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150207', '九原区', '九原区', '九原区', 3, '150207', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150221', '土默特右旗', '土默特右旗', '土默特右旗', 3, '150221', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150222', '固阳县', '固阳县', '固阳县', 3, '150222', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150223', '达尔罕茂明安联合旗', '达尔罕茂明安联合旗', '达尔罕茂明安联合旗', 3, '150223', '1502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1503', '乌海市', '乌海市', '乌海市', 2, '1503', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150301', '市辖区', '市辖区', '市辖区', 3, '150301', '1503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150302', '海勃湾区', '海勃湾区', '海勃湾区', 3, '150302', '1503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150303', '海南区', '海南区', '海南区', 3, '150303', '1503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150304', '乌达区', '乌达区', '乌达区', 3, '150304', '1503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1504', '赤峰市', '赤峰市', '赤峰市', 2, '1504', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150401', '市辖区', '市辖区', '市辖区', 3, '150401', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150402', '红山区', '红山区', '红山区', 3, '150402', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150403', '元宝山区', '元宝山区', '元宝山区', 3, '150403', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150404', '松山区', '松山区', '松山区', 3, '150404', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150421', '阿鲁科尔沁旗', '阿鲁科尔沁旗', '阿鲁科尔沁旗', 3, '150421', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150422', '巴林左旗', '巴林左旗', '巴林左旗', 3, '150422', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150423', '巴林右旗', '巴林右旗', '巴林右旗', 3, '150423', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150424', '林西县', '林西县', '林西县', 3, '150424', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150425', '克什克腾旗', '克什克腾旗', '克什克腾旗', 3, '150425', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150426', '翁牛特旗', '翁牛特旗', '翁牛特旗', 3, '150426', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150428', '喀喇沁旗', '喀喇沁旗', '喀喇沁旗', 3, '150428', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150429', '宁城县', '宁城县', '宁城县', 3, '150429', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150430', '敖汉旗', '敖汉旗', '敖汉旗', 3, '150430', '1504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1505', '通辽市', '通辽市', '通辽市', 2, '1505', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150501', '市辖区', '市辖区', '市辖区', 3, '150501', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150502', '科尔沁区', '科尔沁区', '科尔沁区', 3, '150502', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150521', '科尔沁左翼中旗', '科尔沁左翼中旗', '科尔沁左翼中旗', 3, '150521', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150522', '科尔沁左翼后旗', '科尔沁左翼后旗', '科尔沁左翼后旗', 3, '150522', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150523', '开鲁县', '开鲁县', '开鲁县', 3, '150523', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150524', '库伦旗', '库伦旗', '库伦旗', 3, '150524', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150525', '奈曼旗', '奈曼旗', '奈曼旗', 3, '150525', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150526', '扎鲁特旗', '扎鲁特旗', '扎鲁特旗', 3, '150526', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150581', '霍林郭勒市', '霍林郭勒市', '霍林郭勒市', 3, '150581', '1505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1506', '鄂尔多斯市', '鄂尔多斯市', '鄂尔多斯市', 2, '1506', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150601', '市辖区', '市辖区', '市辖区', 3, '150601', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150602', '东胜区', '东胜区', '东胜区', 3, '150602', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150621', '达拉特旗', '达拉特旗', '达拉特旗', 3, '150621', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150622', '准格尔旗', '准格尔旗', '准格尔旗', 3, '150622', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150623', '鄂托克前旗', '鄂托克前旗', '鄂托克前旗', 3, '150623', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150624', '鄂托克旗', '鄂托克旗', '鄂托克旗', 3, '150624', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150625', '杭锦旗', '杭锦旗', '杭锦旗', 3, '150625', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150626', '乌审旗', '乌审旗', '乌审旗', 3, '150626', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150627', '伊金霍洛旗', '伊金霍洛旗', '伊金霍洛旗', 3, '150627', '1506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1507', '呼伦贝尔市', '呼伦贝尔市', '呼伦贝尔市', 2, '1507', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150701', '市辖区', '市辖区', '市辖区', 3, '150701', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150702', '海拉尔区', '海拉尔区', '海拉尔区', 3, '150702', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150721', '阿荣旗', '阿荣旗', '阿荣旗', 3, '150721', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150722', '莫力达瓦达斡尔族自治旗', '莫力达瓦达斡尔族自治旗', '莫力达瓦达斡尔族自治旗', 3, '150722', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150723', '鄂伦春自治旗', '鄂伦春自治旗', '鄂伦春自治旗', 3, '150723', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150724', '鄂温克族自治旗', '鄂温克族自治旗', '鄂温克族自治旗', 3, '150724', '1507', NULL, '123', '86');
INSERT INTO `xt_region` VALUES ('150725', '陈巴尔虎旗', '陈巴尔虎旗', '陈巴尔虎旗', 3, '150725', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150726', '新巴尔虎左旗', '新巴尔虎左旗', '新巴尔虎左旗', 3, '150726', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150727', '新巴尔虎右旗', '新巴尔虎右旗', '新巴尔虎右旗', 3, '150727', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150781', '满洲里市', '满洲里市', '满洲里市', 3, '150781', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150782', '牙克石市', '牙克石市', '牙克石市', 3, '150782', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150783', '扎兰屯市', '扎兰屯市', '扎兰屯市', 3, '150783', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150784', '额尔古纳市', '额尔古纳市', '额尔古纳市', 3, '150784', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150785', '根河市', '根河市', '根河市', 3, '150785', '1507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1508', '巴彦淖尔市', '巴彦淖尔市', '巴彦淖尔市', 2, '1508', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150801', '市辖区', '市辖区', '市辖区', 3, '150801', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150802', '临河区', '临河区', '临河区', 3, '150802', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150821', '五原县', '五原县', '五原县', 3, '150821', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150822', '磴口县', '磴口县', '磴口县', 3, '150822', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150823', '乌拉特前旗', '乌拉特前旗', '乌拉特前旗', 3, '150823', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150824', '乌拉特中旗', '乌拉特中旗', '乌拉特中旗', 3, '150824', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150825', '乌拉特后旗', '乌拉特后旗', '乌拉特后旗', 3, '150825', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150826', '杭锦后旗', '杭锦后旗', '杭锦后旗', 3, '150826', '1508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1509', '乌兰察布市', '乌兰察布市', '乌兰察布市', 2, '1509', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150901', '市辖区', '市辖区', '市辖区', 3, '150901', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150902', '集宁区', '集宁区', '集宁区', 3, '150902', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150921', '卓资县', '卓资县', '卓资县', 3, '150921', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150922', '化德县', '化德县', '化德县', 3, '150922', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150923', '商都县', '商都县', '商都县', 3, '150923', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150924', '兴和县', '兴和县', '兴和县', 3, '150924', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150925', '凉城县', '凉城县', '凉城县', 3, '150925', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150926', '察哈尔右翼前旗', '察哈尔右翼前旗', '察哈尔右翼前旗', 3, '150926', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150927', '察哈尔右翼中旗', '察哈尔右翼中旗', '察哈尔右翼中旗', 3, '150927', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150928', '察哈尔右翼后旗', '察哈尔右翼后旗', '察哈尔右翼后旗', 3, '150928', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150929', '四子王旗', '四子王旗', '四子王旗', 3, '150929', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('150981', '丰镇市', '丰镇市', '丰镇市', 3, '150981', '1509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1522', '兴安盟', '兴安盟', '兴安盟', 2, '1522', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152201', '乌兰浩特市', '乌兰浩特市', '乌兰浩特市', 3, '152201', '1522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152202', '阿尔山市', '阿尔山市', '阿尔山市', 3, '152202', '1522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152221', '科尔沁右翼前旗', '科尔沁右翼前旗', '科尔沁右翼前旗', 3, '152221', '1522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152222', '科尔沁右翼中旗', '科尔沁右翼中旗', '科尔沁右翼中旗', 3, '152222', '1522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152223', '扎赉特旗', '扎赉特旗', '扎赉特旗', 3, '152223', '1522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152224', '突泉县', '突泉县', '突泉县', 3, '152224', '1522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1525', '锡林郭勒盟', '锡林郭勒盟', '锡林郭勒盟', 2, '1525', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152501', '二连浩特市', '二连浩特市', '二连浩特市', 3, '152501', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152502', '锡林浩特市', '锡林浩特市', '锡林浩特市', 3, '152502', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152522', '阿巴嘎旗', '阿巴嘎旗', '阿巴嘎旗', 3, '152522', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152523', '苏尼特左旗', '苏尼特左旗', '苏尼特左旗', 3, '152523', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152524', '苏尼特右旗', '苏尼特右旗', '苏尼特右旗', 3, '152524', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152525', '东乌珠穆沁旗', '东乌珠穆沁旗', '东乌珠穆沁旗', 3, '152525', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152526', '西乌珠穆沁旗', '西乌珠穆沁旗', '西乌珠穆沁旗', 3, '152526', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152527', '太仆寺旗', '太仆寺旗', '太仆寺旗', 3, '152527', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152528', '镶黄旗', '镶黄旗', '镶黄旗', 3, '152528', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152529', '正镶白旗', '正镶白旗', '正镶白旗', 3, '152529', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152530', '正蓝旗', '正蓝旗', '正蓝旗', 3, '152530', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152531', '多伦县', '多伦县', '多伦县', 3, '152531', '1525', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('1529', '阿拉善盟', '阿拉善盟', '阿拉善盟', 2, '1529', '15', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152921', '阿拉善左旗', '阿拉善左旗', '阿拉善左旗', 3, '152921', '1529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152922', '阿拉善右旗', '阿拉善右旗', '阿拉善右旗', 3, '152922', '1529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('152923', '额济纳旗', '额济纳旗', '额济纳旗', 3, '152923', '1529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('21', '辽宁省', '辽宁省', '辽宁省', 1, '21', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2101', '沈阳市', '沈阳市', '沈阳市', 2, '2101', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210102', '和平区', '和平区', '和平区', 3, '210102', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210103', '沈河区', '沈河区', '沈河区', 3, '210103', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210104', '大东区', '大东区', '大东区', 3, '210104', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210105', '皇姑区', '皇姑区', '皇姑区', 3, '210105', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210106', '铁西区', '铁西区', '铁西区', 3, '210106', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210111', '苏家屯区', '苏家屯区', '苏家屯区', 3, '210111', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210112', '东陵区', '东陵区', '东陵区', 3, '210112', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210113', '新城子区', '新城子区', '新城子区', 3, '210113', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210114', '于洪区', '于洪区', '于洪区', 3, '210114', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210115', '棋盘山开发区', '棋盘山开发区', '棋盘山开发区', 3, '210115', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210116', '蒲河新城', '蒲河新城', '蒲河新城', 3, '210116', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210117', '浑南新区', '浑南新区', '浑南新区', 3, '210117', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210122', '辽中县', '辽中县', '辽中县', 3, '210122', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210123', '康平县', '康平县', '康平县', 3, '210123', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210124', '法库县', '法库县', '法库县', 3, '210124', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210181', '新民市', '新民市', '新民市', 3, '210181', '2101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2102', '大连市', '大连市', '大连市', 2, '2102', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210202', '中山区', '中山区', '中山区', 3, '210202', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210203', '西岗区', '西岗区', '西岗区', 3, '210203', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210204', '沙河口区', '沙河口区', '沙河口区', 3, '210204', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210211', '甘井子区', '甘井子区', '甘井子区', 3, '210211', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210212', '旅顺口区', '旅顺口区', '旅顺口区', 3, '210212', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210213', '金州区', '金州区', '金州区', 3, '210213', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210214', '开发区', '开发区', '开发区', 3, '210214', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210215', '大连金石滩国家旅游度假区', '大连金石滩国家旅游度假区', '大连金石滩国家旅游度假区', 3, '210215', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210224', '长海县', '长海县', '长海县', 3, '210224', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210281', '瓦房店市', '瓦房店市', '瓦房店市', 3, '210281', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210282', '普兰店市', '普兰店市', '普兰店市', 3, '210282', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210283', '庄河市', '庄河市', '庄河市', 3, '210283', '2102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2103', '鞍山市', '鞍山市', '鞍山市', 2, '2103', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210302', '铁东区', '铁东区', '铁东区', 3, '210302', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210303', '铁西区', '铁西区', '铁西区', 3, '210303', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210304', '立山区', '立山区', '立山区', 3, '210304', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210311', '千山区', '千山区', '千山区', 3, '210311', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210321', '台安县', '台安县', '台安县', 3, '210321', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210323', '岫岩满族自治县', '岫岩满族自治县', '岫岩满族自治县', 3, '210323', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210381', '海城市', '海城市', '海城市', 3, '210381', '2103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2104', '抚顺市', '抚顺市', '抚顺市', 2, '2104', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210402', '新抚区', '新抚区', '新抚区', 3, '210402', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210403', '东洲区', '东洲区', '东洲区', 3, '210403', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210404', '望花区', '望花区', '望花区', 3, '210404', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210411', '顺城区', '顺城区', '顺城区', 3, '210411', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210421', '抚顺县', '抚顺县', '抚顺县', 3, '210421', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210422', '新宾满族自治县', '新宾满族自治县', '新宾满族自治县', 3, '210422', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210423', '清原满族自治县', '清原满族自治县', '清原满族自治县', 3, '210423', '2104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2105', '本溪市', '本溪市', '本溪市', 2, '2105', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210502', '平山区', '平山区', '平山区', 3, '210502', '2105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210503', '溪湖区', '溪湖区', '溪湖区', 3, '210503', '2105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210504', '明山区', '明山区', '明山区', 3, '210504', '2105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210505', '南芬区', '南芬区', '南芬区', 3, '210505', '2105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210521', '本溪满族自治县', '本溪满族自治县', '本溪满族自治县', 3, '210521', '2105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210522', '桓仁满族自治县', '桓仁满族自治县', '桓仁满族自治县', 3, '210522', '2105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2106', '丹东市', '丹东市', '丹东市', 2, '2106', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210602', '元宝区', '元宝区', '元宝区', 3, '210602', '2106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210603', '振兴区', '振兴区', '振兴区', 3, '210603', '2106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210604', '振安区', '振安区', '振安区', 3, '210604', '2106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210624', '宽甸满族自治县', '宽甸满族自治县', '宽甸满族自治县', 3, '210624', '2106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210681', '东港市', '东港市', '东港市', 3, '210681', '2106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210682', '凤城市', '凤城市', '凤城市', 3, '210682', '2106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2107', '锦州市', '锦州市', '锦州市', 2, '2107', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210702', '古塔区', '古塔区', '古塔区', 3, '210702', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210703', '凌河区', '凌河区', '凌河区', 3, '210703', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210711', '太和区', '太和区', '太和区', 3, '210711', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210726', '黑山县', '黑山县', '黑山县', 3, '210726', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210727', '义县', '义县', '义县', 3, '210727', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210781', '凌海市', '凌海市', '凌海市', 3, '210781', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210782', '北镇市', '北镇市', '北镇市', 3, '210782', '2107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2108', '营口市', '营口市', '营口市', 2, '2108', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210802', '站前区', '站前区', '站前区', 3, '210802', '2108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210803', '西市区', '西市区', '西市区', 3, '210803', '2108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210804', '鲅鱼圈区', '鲅鱼圈区', '鲅鱼圈区', 3, '210804', '2108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210811', '营口市老边区民政局', '营口市老边区民政局', '营口市老边区民政局', 3, '210811', '2108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210881', '盖州市', '盖州市', '盖州市', 3, '210881', '2108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210882', '大石桥市', '大石桥市', '大石桥市', 3, '210882', '2108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2109', '阜新市', '阜新市', '阜新市', 2, '2109', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210902', '海州区', '海州区', '海州区', 3, '210902', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210903', '新邱区', '新邱区', '新邱区', 3, '210903', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210904', '太平区', '太平区', '太平区', 3, '210904', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210905', '清河门区', '清河门区', '清河门区', 3, '210905', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210911', '细河区', '细河区', '细河区', 3, '210911', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210921', '阜新蒙古族自治县', '阜新蒙古族自治县', '阜新蒙古族自治县', 3, '210921', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('210922', '彰武县', '彰武县', '彰武县', 3, '210922', '2109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2110', '辽阳市', '辽阳市', '辽阳市', 2, '2110', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211002', '白塔区', '白塔区', '白塔区', 3, '211002', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211003', '文圣区', '文圣区', '文圣区', 3, '211003', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211004', '宏伟区', '宏伟区', '宏伟区', 3, '211004', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211005', '弓长岭区', '弓长岭区', '弓长岭区', 3, '211005', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211011', '太子河区', '太子河区', '太子河区', 3, '211011', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211021', '辽阳县', '辽阳县', '辽阳县', 3, '211021', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211081', '灯塔市', '灯塔市', '灯塔市', 3, '211081', '2110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2111', '盘锦市', '盘锦市', '盘锦市', 2, '2111', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211102', '双台子区', '双台子区', '双台子区', 3, '211102', '2111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211103', '兴隆台区', '兴隆台区', '兴隆台区', 3, '211103', '2111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211121', '大洼县', '大洼县', '大洼县', 3, '211121', '2111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211122', '盘山县', '盘山县', '盘山县', 3, '211122', '2111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2112', '铁岭市', '铁岭市', '铁岭市', 2, '2112', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211202', '银州区', '银州区', '银州区', 3, '211202', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211204', '清河区', '清河区', '清河区', 3, '211204', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211221', '铁岭县', '铁岭县', '铁岭县', 3, '211221', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211223', '西丰县', '西丰县', '西丰县', 3, '211223', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211224', '昌图县', '昌图县', '昌图县', 3, '211224', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211281', '调兵山市', '调兵山市', '调兵山市', 3, '211281', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211282', '开原市', '开原市', '开原市', 3, '211282', '2112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2113', '朝阳市', '朝阳市', '朝阳市', 2, '2113', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211302', '双塔区', '双塔区', '双塔区', 3, '211302', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211303', '龙城区', '龙城区', '龙城区', 3, '211303', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211321', '朝阳县', '朝阳县', '朝阳县', 3, '211321', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211322', '建平县', '建平县', '建平县', 3, '211322', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211324', '喀喇沁左翼蒙古族自治县', '喀喇沁左翼蒙古族自治县', '喀喇沁左翼蒙古族自治县', 3, '211324', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211381', '北票市', '北票市', '北票市', 3, '211381', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211382', '凌源市', '凌源市', '凌源市', 3, '211382', '2113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2114', '葫芦岛市', '葫芦岛市', '葫芦岛市', 2, '2114', '21', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211402', '连山区', '连山区', '连山区', 3, '211402', '2114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211403', '龙港区', '龙港区', '龙港区', 3, '211403', '2114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211404', '南票区', '南票区', '南票区', 3, '211404', '2114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211421', '绥中县', '绥中县', '绥中县', 3, '211421', '2114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211422', '建昌县', '建昌县', '建昌县', 3, '211422', '2114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('211481', '兴城市', '兴城市', '兴城市', 3, '211481', '2114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('22', '吉林省', '吉林省', '吉林省', 1, '22', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2201', '长春市', '长春市', '长春市', 2, '2201', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220102', '南关区', '南关区', '南关区', 3, '220102', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220103', '宽城区', '宽城区', '宽城区', 3, '220103', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220104', '朝阳区', '朝阳区', '朝阳区', 3, '220104', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220105', '二道区', '二道区', '二道区', 3, '220105', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220106', '绿园区', '绿园区', '绿园区', 3, '220106', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220107', '经济技术开发区', '经济技术开发区', '经济技术开发区', 3, '220107', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220108', '净月旅游开发区', '净月旅游开发区', '净月旅游开发区', 3, '220108', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220109', '高新技术开发区', '高新技术开发区', '高新技术开发区', 3, '220109', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220112', '双阳区', '双阳区', '双阳区', 3, '220112', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220122', '农安县', '农安县', '农安县', 3, '220122', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220181', '九台市', '九台市', '九台市', 3, '220181', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220182', '榆树市', '榆树市', '榆树市', 3, '220182', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220183', '德惠市', '德惠市', '德惠市', 3, '220183', '2201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2202', '吉林市', '吉林市', '吉林市', 2, '2202', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220202', '昌邑区', '昌邑区', '昌邑区', 3, '220202', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220203', '龙潭区', '龙潭区', '龙潭区', 3, '220203', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220204', '船营区', '船营区', '船营区', 3, '220204', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220205', '经济技术开发区', '经济技术开发区', '经济技术开发区', 3, '220205', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220206', '高新技术开发区', '高新技术开发区', '高新技术开发区', 3, '220206', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220211', '丰满区', '丰满区', '丰满区', 3, '220211', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220221', '永吉县', '永吉县', '永吉县', 3, '220221', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220281', '蛟河市', '蛟河市', '蛟河市', 3, '220281', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220282', '桦甸市', '桦甸市', '桦甸市', 3, '220282', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220283', '舒兰市', '舒兰市', '舒兰市', 3, '220283', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220284', '磐石市', '磐石市', '磐石市', 3, '220284', '2202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2203', '四平市', '四平市', '四平市', 2, '2203', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220302', '铁西区', '铁西区', '铁西区', 3, '220302', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220303', '铁东区', '铁东区', '铁东区', 3, '220303', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220304', '辽河农垦管理区', '辽河农垦管理区', '辽河农垦管理区', 3, '220304', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220322', '梨树县', '梨树县', '梨树县', 3, '220322', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220323', '伊通满族自治县', '伊通满族自治县', '伊通满族自治县', 3, '220323', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220381', '公主岭市', '公主岭市', '公主岭市', 3, '220381', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220382', '双辽市', '双辽市', '双辽市', 3, '220382', '2203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2204', '辽源市', '辽源市', '辽源市', 2, '2204', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220402', '龙山区', '龙山区', '龙山区', 3, '220402', '2204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220403', '西安区', '西安区', '西安区', 3, '220403', '2204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220421', '东丰县', '东丰县', '东丰县', 3, '220421', '2204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220422', '东辽县', '东辽县', '东辽县', 3, '220422', '2204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2205', '通化市', '通化市', '通化市', 2, '2205', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220502', '东昌区', '东昌区', '东昌区', 3, '220502', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220503', '二道江区', '二道江区', '二道江区', 3, '220503', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220521', '通化县', '通化县', '通化县', 3, '220521', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220523', '辉南县', '辉南县', '辉南县', 3, '220523', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220524', '柳河县', '柳河县', '柳河县', 3, '220524', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220581', '梅河口市', '梅河口市', '梅河口市', 3, '220581', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220582', '集安市', '集安市', '集安市', 3, '220582', '2205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2206', '白山市', '白山市', '白山市', 2, '2206', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220602', '八道江区', '八道江区', '八道江区', 3, '220602', '2206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220621', '抚松县', '抚松县', '抚松县', 3, '220621', '2206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220622', '靖宇县', '靖宇县', '靖宇县', 3, '220622', '2206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220623', '长白朝鲜族自治县', '长白朝鲜族自治县', '长白朝鲜族自治县', 3, '220623', '2206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220625', '江源县', '江源县', '江源县', 3, '220625', '2206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220681', '临江市', '临江市', '临江市', 3, '220681', '2206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2207', '松原市', '松原市', '松原市', 2, '2207', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220702', '宁江区', '宁江区', '宁江区', 3, '220702', '2207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220721', '前郭尔罗斯蒙古族自治县', '前郭尔罗斯蒙古族自治县', '前郭尔罗斯蒙古族自治县', 3, '220721', '2207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220722', '长岭县', '长岭县', '长岭县', 3, '220722', '2207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220723', '乾安县', '乾安县', '乾安县', 3, '220723', '2207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220724', '扶余县', '扶余县', '扶余县', 3, '220724', '2207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2208', '白城市', '白城市', '白城市', 2, '2208', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220802', '洮北区', '洮北区', '洮北区', 3, '220802', '2208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220821', '镇赉县', '镇赉县', '镇赉县', 3, '220821', '2208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220822', '通榆县', '通榆县', '通榆县', 3, '220822', '2208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220881', '洮南市', '洮南市', '洮南市', 3, '220881', '2208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('220882', '大安市', '大安市', '大安市', 3, '220882', '2208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2224', '延边朝鲜族自治州', '延边朝鲜族自治州', '延边朝鲜族自治州', 2, '2224', '22', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222401', '延吉市', '延吉市', '延吉市', 3, '222401', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222402', '图们市', '图们市', '图们市', 3, '222402', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222403', '敦化市', '敦化市', '敦化市', 3, '222403', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222404', '珲春市', '珲春市', '珲春市', 3, '222404', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222405', '龙井市', '龙井市', '龙井市', 3, '222405', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222406', '和龙市', '和龙市', '和龙市', 3, '222406', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222424', '汪清县', '汪清县', '汪清县', 3, '222424', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('222426', '安图县', '安图县', '安图县', 3, '222426', '2224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('23', '黑龙江省', '黑龙江省', '黑龙江省', 1, '23', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2301', '哈尔滨市', '哈尔滨市', '哈尔滨市', 2, '2301', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230102', '道里区', '道里区', '道里区', 3, '230102', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230103', '南岗区', '南岗区', '南岗区', 3, '230103', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230104', '道外区', '道外区', '道外区', 3, '230104', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230106', '香坊区', '香坊区', '香坊区', 3, '230106', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230108', '平房区', '平房区', '平房区', 3, '230108', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230109', '松北区', '松北区', '松北区', 3, '230109', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230111', '呼兰区', '呼兰区', '呼兰区', 3, '230111', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230123', '依兰县', '依兰县', '依兰县', 3, '230123', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230124', '方正县', '方正县', '方正县', 3, '230124', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230125', '宾县', '宾县', '宾县', 3, '230125', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230126', '巴彦县', '巴彦县', '巴彦县', 3, '230126', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230127', '木兰县', '木兰县', '木兰县', 3, '230127', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230128', '通河县', '通河县', '通河县', 3, '230128', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230129', '延寿县', '延寿县', '延寿县', 3, '230129', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230181', '阿城市', '阿城市', '阿城市', 3, '230181', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230182', '双城市', '双城市', '双城市', 3, '230182', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230183', '尚志市', '尚志市', '尚志市', 3, '230183', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230184', '五常市', '五常市', '五常市', 3, '230184', '2301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2302', '齐齐哈尔市', '齐齐哈尔市', '齐齐哈尔市', 2, '2302', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230202', '龙沙区', '龙沙区', '龙沙区', 3, '230202', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230203', '建华区', '建华区', '建华区', 3, '230203', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230204', '铁锋区', '铁锋区', '铁锋区', 3, '230204', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230205', '昂昂溪区', '昂昂溪区', '昂昂溪区', 3, '230205', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230206', '富拉尔基区', '富拉尔基区', '富拉尔基区', 3, '230206', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230207', '碾子山区', '碾子山区', '碾子山区', 3, '230207', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230208', '梅里斯达斡尔族区', '梅里斯达斡尔族区', '梅里斯达斡尔族区', 3, '230208', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230221', '龙江县', '龙江县', '龙江县', 3, '230221', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230223', '依安县', '依安县', '依安县', 3, '230223', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230224', '泰来县', '泰来县', '泰来县', 3, '230224', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230225', '甘南县', '甘南县', '甘南县', 3, '230225', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230227', '富裕县', '富裕县', '富裕县', 3, '230227', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230229', '克山县', '克山县', '克山县', 3, '230229', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230230', '克东县', '克东县', '克东县', 3, '230230', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230231', '拜泉县', '拜泉县', '拜泉县', 3, '230231', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230281', '讷河市', '讷河市', '讷河市', 3, '230281', '2302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2303', '鸡西市', '鸡西市', '鸡西市', 2, '2303', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230302', '鸡冠区', '鸡冠区', '鸡冠区', 3, '230302', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230303', '恒山区', '恒山区', '恒山区', 3, '230303', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230304', '滴道区民政局', '滴道区民政局', '滴道区民政局', 3, '230304', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230305', '梨树区', '梨树区', '梨树区', 3, '230305', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230306', '城子河区', '城子河区', '城子河区', 3, '230306', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230307', '麻山区', '麻山区', '麻山区', 3, '230307', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230321', '鸡东县', '鸡东县', '鸡东县', 3, '230321', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230381', '虎林市', '虎林市', '虎林市', 3, '230381', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230382', '密山市', '密山市', '密山市', 3, '230382', '2303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2304', '鹤岗市', '鹤岗市', '鹤岗市', 2, '2304', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230402', '向阳区', '向阳区', '向阳区', 3, '230402', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230403', '工农区', '工农区', '工农区', 3, '230403', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230404', '南山区', '南山区', '南山区', 3, '230404', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230405', '兴安区', '兴安区', '兴安区', 3, '230405', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230406', '东山区', '东山区', '东山区', 3, '230406', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230407', '兴山区', '兴山区', '兴山区', 3, '230407', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230421', '萝北县', '萝北县', '萝北县', 3, '230421', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230422', '绥滨县', '绥滨县', '绥滨县', 3, '230422', '2304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2305', '双鸭山市', '双鸭山市', '双鸭山市', 2, '2305', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230502', '尖山区', '尖山区', '尖山区', 3, '230502', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230503', '岭东区', '岭东区', '岭东区', 3, '230503', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230505', '四方台区', '四方台区', '四方台区', 3, '230505', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230506', '宝山区', '宝山区', '宝山区', 3, '230506', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230521', '集贤县', '集贤县', '集贤县', 3, '230521', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230522', '友谊县', '友谊县', '友谊县', 3, '230522', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230523', '宝清县', '宝清县', '宝清县', 3, '230523', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230524', '饶河县', '饶河县', '饶河县', 3, '230524', '2305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2306', '大庆市', '大庆市', '大庆市', 2, '2306', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230602', '萨尔图区', '萨尔图区', '萨尔图区', 3, '230602', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230603', '龙凤区', '龙凤区', '龙凤区', 3, '230603', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230604', '让胡路区', '让胡路区', '让胡路区', 3, '230604', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230605', '红岗区', '红岗区', '红岗区', 3, '230605', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230606', '大同区', '大同区', '大同区', 3, '230606', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230621', '肇州县', '肇州县', '肇州县', 3, '230621', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230622', '肇源县', '肇源县', '肇源县', 3, '230622', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230623', '林甸县', '林甸县', '林甸县', 3, '230623', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230624', '杜尔伯特蒙古自治县', '杜尔伯特蒙古自治县', '杜尔伯特蒙古自治县', 3, '230624', '2306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2307', '伊春市', '伊春市', '伊春市', 2, '2307', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230702', '伊春区', '伊春区', '伊春区', 3, '230702', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230703', '南岔区', '南岔区', '南岔区', 3, '230703', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230704', '友好区', '友好区', '友好区', 3, '230704', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230705', '西林区', '西林区', '西林区', 3, '230705', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230706', '翠峦区', '翠峦区', '翠峦区', 3, '230706', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230707', '新青区', '新青区', '新青区', 3, '230707', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230708', '美溪区', '美溪区', '美溪区', 3, '230708', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230709', '金山屯区', '金山屯区', '金山屯区', 3, '230709', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230710', '五营区', '五营区', '五营区', 3, '230710', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230711', '乌马河区', '乌马河区', '乌马河区', 3, '230711', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230712', '汤旺河区', '汤旺河区', '汤旺河区', 3, '230712', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230713', '带岭区', '带岭区', '带岭区', 3, '230713', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230714', '乌伊岭区', '乌伊岭区', '乌伊岭区', 3, '230714', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230715', '红星区', '红星区', '红星区', 3, '230715', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230716', '上甘岭区', '上甘岭区', '上甘岭区', 3, '230716', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230722', '嘉荫县', '嘉荫县', '嘉荫县', 3, '230722', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230781', '铁力市', '铁力市', '铁力市', 3, '230781', '2307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2308', '佳木斯市', '佳木斯市', '佳木斯市', 2, '2308', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230803', '向阳区', '向阳区', '向阳区', 3, '230803', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230804', '前进区', '前进区', '前进区', 3, '230804', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230805', '东风区', '东风区', '东风区', 3, '230805', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230811', '郊区', '郊区', '郊区', 3, '230811', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230822', '桦南县', '桦南县', '桦南县', 3, '230822', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230826', '桦川县', '桦川县', '桦川县', 3, '230826', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230828', '汤原县', '汤原县', '汤原县', 3, '230828', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230833', '抚远县', '抚远县', '抚远县', 3, '230833', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230881', '同江市', '同江市', '同江市', 3, '230881', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230882', '富锦市', '富锦市', '富锦市', 3, '230882', '2308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2309', '七台河市', '七台河市', '七台河市', 2, '2309', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230902', '新兴区', '新兴区', '新兴区', 3, '230902', '2309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230903', '桃山区', '桃山区', '桃山区', 3, '230903', '2309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230904', '茄子河区', '茄子河区', '茄子河区', 3, '230904', '2309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('230921', '勃利县', '勃利县', '勃利县', 3, '230921', '2309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2310', '牡丹江市', '牡丹江市', '牡丹江市', 2, '2310', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231002', '东安区', '东安区', '东安区', 3, '231002', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231003', '阳明区', '阳明区', '阳明区', 3, '231003', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231004', '爱民区', '爱民区', '爱民区', 3, '231004', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231005', '西安区', '西安区', '西安区', 3, '231005', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231024', '东宁县', '东宁县', '东宁县', 3, '231024', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231025', '林口县', '林口县', '林口县', 3, '231025', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231081', '绥芬河市', '绥芬河市', '绥芬河市', 3, '231081', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231083', '海林市', '海林市', '海林市', 3, '231083', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231084', '宁安市', '宁安市', '宁安市', 3, '231084', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231085', '穆棱市', '穆棱市', '穆棱市', 3, '231085', '2310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2311', '黑河市', '黑河市', '黑河市', 2, '2311', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231102', '爱辉区', '爱辉区', '爱辉区', 3, '231102', '2311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231121', '嫩江县', '嫩江县', '嫩江县', 3, '231121', '2311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231123', '逊克县', '逊克县', '逊克县', 3, '231123', '2311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231124', '孙吴县', '孙吴县', '孙吴县', 3, '231124', '2311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231181', '北安市', '北安市', '北安市', 3, '231181', '2311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231182', '五大连池市', '五大连池市', '五大连池市', 3, '231182', '2311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2312', '绥化市', '绥化市', '绥化市', 2, '2312', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231202', '北林区', '北林区', '北林区', 3, '231202', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231221', '望奎县', '望奎县', '望奎县', 3, '231221', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231222', '兰西县', '兰西县', '兰西县', 3, '231222', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231223', '青冈县', '青冈县', '青冈县', 3, '231223', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231224', '庆安县', '庆安县', '庆安县', 3, '231224', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231225', '明水县', '明水县', '明水县', 3, '231225', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231226', '绥棱县', '绥棱县', '绥棱县', 3, '231226', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231281', '安达市', '安达市', '安达市', 3, '231281', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231282', '肇东市', '肇东市', '肇东市', 3, '231282', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('231283', '海伦市', '海伦市', '海伦市', 3, '231283', '2312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2327', '大兴安岭地区', '大兴安岭地区', '大兴安岭地区', 2, '2327', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232701', '加格达奇区', '加格达奇区', '加格达奇区', 3, '232701', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232702', '松岭区民政局', '松岭区民政局', '松岭区民政局', 3, '232702', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232703', '新林区', '新林区', '新林区', 3, '232703', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232704', '呼中区', '呼中区', '呼中区', 3, '232704', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232721', '呼玛县', '呼玛县', '呼玛县', 3, '232721', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232722', '塔河县', '塔河县', '塔河县', 3, '232722', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('232723', '漠河县', '漠河县', '漠河县', 3, '232723', '2327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('2399', '黑龙江垦区', '黑龙江垦区', '黑龙江垦区', 2, '2399', '23', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239901', '宝泉岭分局', '宝泉岭分局', '宝泉岭分局', 3, '239901', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239902', '红兴隆分局', '红兴隆分局', '红兴隆分局', 3, '239902', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239903', '建三江分局', '建三江分局', '建三江分局', 3, '239903', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239904', '牡丹江分局', '牡丹江分局', '牡丹江分局', 3, '239904', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239905', '北安分局', '北安分局', '北安分局', 3, '239905', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239906', '九三分局', '九三分局', '九三分局', 3, '239906', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239907', '齐齐哈尔分局', '齐齐哈尔分局', '齐齐哈尔分局', 3, '239907', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239908', '绥化分局', '绥化分局', '绥化分局', 3, '239908', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('239909', '哈尔滨分局', '哈尔滨分局', '哈尔滨分局', 3, '239909', '2399', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('31', '上海市', '上海市', '上海市', 1, '31', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3101', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '3101', '31', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310101', '黄浦区', '黄浦区', '黄浦区', 3, '310101', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310103', '卢湾区', '卢湾区', '卢湾区', 3, '310103', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310104', '徐汇区', '徐汇区', '徐汇区', 3, '310104', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310105', '长宁区', '长宁区', '长宁区', 3, '310105', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310106', '静安区', '静安区', '静安区', 3, '310106', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310107', '普陀区', '普陀区', '普陀区', 3, '310107', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310108', '闸北区', '闸北区', '闸北区', 3, '310108', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310109', '虹口区', '虹口区', '虹口区', 3, '310109', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310110', '杨浦区', '杨浦区', '杨浦区', 3, '310110', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310112', '闵行区', '闵行区', '闵行区', 3, '310112', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310113', '宝山区', '宝山区', '宝山区', 3, '310113', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310114', '嘉定区', '嘉定区', '嘉定区', 3, '310114', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310115', '浦东新区', '浦东新区', '浦东新区', 3, '310115', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310116', '金山区', '金山区', '金山区', 3, '310116', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310117', '松江区', '松江区', '松江区', 3, '310117', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310118', '青浦区', '青浦区', '青浦区', 3, '310118', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310119', '南汇区', '南汇区', '南汇区', 3, '310119', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310120', '奉贤区', '奉贤区', '奉贤区', 3, '310120', '3101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3102', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '3102', '31', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('310230', '崇明县', '崇明县', '崇明县', 3, '310230', '3102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('32', '江苏省', '江苏省', '江苏省', 1, '32', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3201', '南京市', '南京市', '南京市', 2, '3201', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320102', '玄武区', '玄武区', '玄武区', 3, '320102', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320103', '白下区', '白下区', '白下区', 3, '320103', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320104', '秦淮区', '秦淮区', '秦淮区', 3, '320104', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320105', '建邺区', '建邺区', '建邺区', 3, '320105', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320106', '鼓楼区', '鼓楼区', '鼓楼区', 3, '320106', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320107', '下关区', '下关区', '下关区', 3, '320107', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320111', '浦口区', '浦口区', '浦口区', 3, '320111', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320113', '栖霞区', '栖霞区', '栖霞区', 3, '320113', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320114', '雨花台区', '雨花台区', '雨花台区', 3, '320114', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320115', '江宁区', '江宁区', '江宁区', 3, '320115', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320116', '六合区', '六合区', '六合区', 3, '320116', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320117', '沿江开发区', '沿江开发区', '沿江开发区', 3, '320117', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320124', '溧水县', '溧水县', '溧水县', 3, '320124', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320125', '高淳县', '高淳县', '高淳县', 3, '320125', '3201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3202', '无锡市', '无锡市', '无锡市', 2, '3202', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320202', '崇安区', '崇安区', '崇安区', 3, '320202', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320203', '南长区', '南长区', '南长区', 3, '320203', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320204', '北塘区', '北塘区', '北塘区', 3, '320204', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320205', '锡山区', '锡山区', '锡山区', 3, '320205', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320206', '惠山区', '惠山区', '惠山区', 3, '320206', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320211', '滨湖区', '滨湖区', '滨湖区', 3, '320211', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320281', '江阴市', '江阴市', '江阴市', 3, '320281', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320282', '宜兴市', '宜兴市', '宜兴市', 3, '320282', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320283', '新区', '新区', '新区', 3, '320283', '3202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3203', '徐州市', '徐州市', '徐州市', 2, '3203', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320302', '鼓楼区', '鼓楼区', '鼓楼区', 3, '320302', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320303', '云龙区', '云龙区', '云龙区', 3, '320303', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320304', '九里区', '九里区', '九里区', 3, '320304', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320305', '贾汪区', '贾汪区', '贾汪区', 3, '320305', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320311', '泉山区', '泉山区', '泉山区', 3, '320311', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320312', '金山桥开发区', '金山桥开发区', '金山桥开发区', 3, '320312', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320321', '丰县', '丰县', '丰县', 3, '320321', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320322', '沛县', '沛县', '沛县', 3, '320322', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320323', '铜山县', '铜山县', '铜山县', 3, '320323', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320324', '睢宁县', '睢宁县', '睢宁县', 3, '320324', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320381', '新沂市', '新沂市', '新沂市', 3, '320381', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320382', '邳州市', '邳州市', '邳州市', 3, '320382', '3203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3204', '常州市', '常州市', '常州市', 2, '3204', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320402', '天宁区', '天宁区', '天宁区', 3, '320402', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320404', '钟楼区', '钟楼区', '钟楼区', 3, '320404', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320405', '戚墅堰区', '戚墅堰区', '戚墅堰区', 3, '320405', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320411', '新北区', '新北区', '新北区', 3, '320411', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320412', '武进区', '武进区', '武进区', 3, '320412', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320481', '溧阳市', '溧阳市', '溧阳市', 3, '320481', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320482', '金坛市', '金坛市', '金坛市', 3, '320482', '3204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3205', '苏州市', '苏州市', '苏州市', 2, '3205', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320502', '沧浪区', '沧浪区', '沧浪区', 3, '320502', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320503', '平江区', '平江区', '平江区', 3, '320503', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320504', '金阊区', '金阊区', '金阊区', 3, '320504', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320505', '虎丘区（高新区）', '虎丘区（高新区）', '虎丘区（高新区）', 3, '320505', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320506', '吴中区', '吴中区', '吴中区', 3, '320506', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320507', '相城区', '相城区', '相城区', 3, '320507', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320581', '常熟市', '常熟市', '常熟市', 3, '320581', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320582', '张家港市', '张家港市', '张家港市', 3, '320582', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320583', '昆山市', '昆山市', '昆山市', 3, '320583', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320584', '吴江市', '吴江市', '吴江市', 3, '320584', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320585', '太仓市', '太仓市', '太仓市', 3, '320585', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320586', '工业园区', '工业园区', '工业园区', 3, '320586', '3205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3206', '南通市', '南通市', '南通市', 2, '3206', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320602', '崇川区', '崇川区', '崇川区', 3, '320602', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320611', '港闸区', '港闸区', '港闸区', 3, '320611', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320621', '海安县', '海安县', '海安县', 3, '320621', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320623', '如东县', '如东县', '如东县', 3, '320623', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320681', '启东市', '启东市', '启东市', 3, '320681', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320682', '如皋市', '如皋市', '如皋市', 3, '320682', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320683', '通州市', '通州市', '通州市', 3, '320683', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320684', '海门市', '海门市', '海门市', 3, '320684', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320685', '开发区', '开发区', '开发区', 3, '320685', '3206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3207', '连云港市', '连云港市', '连云港市', 2, '3207', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320703', '连云区', '连云区', '连云区', 3, '320703', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320705', '新浦区', '新浦区', '新浦区', 3, '320705', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320706', '海州区', '海州区', '海州区', 3, '320706', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320707', '开发区', '开发区', '开发区', 3, '320707', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320721', '赣榆县', '赣榆县', '赣榆县', 3, '320721', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320722', '东海县', '东海县', '东海县', 3, '320722', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320723', '灌云县', '灌云县', '灌云县', 3, '320723', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320724', '灌南县', '灌南县', '灌南县', 3, '320724', '3207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3208', '淮安市', '淮安市', '淮安市', 2, '3208', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320802', '清河区', '清河区', '清河区', 3, '320802', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320803', '楚州区', '楚州区', '楚州区', 3, '320803', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320804', '淮阴区', '淮阴区', '淮阴区', 3, '320804', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320811', '清浦区', '清浦区', '清浦区', 3, '320811', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320826', '涟水县', '涟水县', '涟水县', 3, '320826', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320829', '洪泽县', '洪泽县', '洪泽县', 3, '320829', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320830', '盱眙县', '盱眙县', '盱眙县', 3, '320830', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320831', '金湖县', '金湖县', '金湖县', 3, '320831', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320899', '开发区', '开发区', '开发区', 3, '320899', '3208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3209', '盐城市', '盐城市', '盐城市', 2, '3209', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320901', '市辖区', '市辖区', '市辖区', 3, '320901', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320902', '城区', '城区', '城区', 3, '320902', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320921', '响水县', '响水县', '响水县', 3, '320921', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320922', '滨海县', '滨海县', '滨海县', 3, '320922', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320923', '阜宁县', '阜宁县', '阜宁县', 3, '320923', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320924', '射阳县', '射阳县', '射阳县', 3, '320924', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320925', '建湖县', '建湖县', '建湖县', 3, '320925', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320928', '盐都县', '盐都县', '盐都县', 3, '320928', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320981', '东台市', '东台市', '东台市', 3, '320981', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('320982', '大丰市', '大丰市', '大丰市', 3, '320982', '3209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3210', '扬州市', '扬州市', '扬州市', 2, '3210', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321001', '市辖区', '市辖区', '市辖区', 3, '321001', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321002', '广陵区', '广陵区', '广陵区', 3, '321002', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321003', '邗江区', '邗江区', '邗江区', 3, '321003', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321011', '郊区', '郊区', '郊区', 3, '321011', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321023', '宝应县　', '宝应县　', '宝应县　', 3, '321023', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321081', '仪征市', '仪征市', '仪征市', 3, '321081', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321084', '高邮市', '高邮市', '高邮市', 3, '321084', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321088', '江都市', '江都市', '江都市', 3, '321088', '3210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3211', '镇江市', '镇江市', '镇江市', 2, '3211', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321101', '市辖区', '市辖区', '市辖区', 3, '321101', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321102', '京口区', '京口区', '京口区', 3, '321102', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321111', '润州区', '润州区', '润州区', 3, '321111', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321112', '丹徒区', '丹徒区', '丹徒区', 3, '321112', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321181', '丹阳市', '丹阳市', '丹阳市', 3, '321181', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321182', '扬中市', '扬中市', '扬中市', 3, '321182', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321183', '句容市', '句容市', '句容市', 3, '321183', '3211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3212', '泰州市', '泰州市', '泰州市', 2, '3212', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321202', '海陵区', '海陵区', '海陵区', 3, '321202', '3212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321203', '高港区', '高港区', '高港区', 3, '321203', '3212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321281', '兴化市', '兴化市', '兴化市', 3, '321281', '3212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321282', '靖江市', '靖江市', '靖江市', 3, '321282', '3212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321283', '泰兴市', '泰兴市', '泰兴市', 3, '321283', '3212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321284', '姜堰市', '姜堰市', '姜堰市', 3, '321284', '3212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3213', '宿迁市', '宿迁市', '宿迁市', 2, '3213', '32', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321302', '宿城区', '宿城区', '宿城区', 3, '321302', '3213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321311', '宿豫区', '宿豫区', '宿豫区', 3, '321311', '3213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321322', '沭阳县', '沭阳县', '沭阳县', 3, '321322', '3213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321323', '泗阳县', '泗阳县', '泗阳县', 3, '321323', '3213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('321324', '泗洪县', '泗洪县', '泗洪县', 3, '321324', '3213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('33', '浙江省', '浙江省', '浙江省', 1, '33', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3301', '杭州市', '杭州市', '杭州市', 2, '3301', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330102', '上城区', '上城区', '上城区', 3, '330102', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330103', '下城区', '下城区', '下城区', 3, '330103', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330104', '江干区', '江干区', '江干区', 3, '330104', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330105', '拱墅区', '拱墅区', '拱墅区', 3, '330105', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330106', '西湖区', '西湖区', '西湖区', 3, '330106', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330108', '滨江区', '滨江区', '滨江区', 3, '330108', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330109', '萧山区', '萧山区', '萧山区', 3, '330109', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330110', '余杭区', '余杭区', '余杭区', 3, '330110', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330122', '桐庐县', '桐庐县', '桐庐县', 3, '330122', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330127', '淳安县', '淳安县', '淳安县', 3, '330127', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330182', '建德市', '建德市', '建德市', 3, '330182', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330183', '富阳市', '富阳市', '富阳市', 3, '330183', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330185', '临安市', '临安市', '临安市', 3, '330185', '3301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3302', '宁波市', '宁波市', '宁波市', 2, '3302', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330203', '海曙区', '海曙区', '海曙区', 3, '330203', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330204', '江东区', '江东区', '江东区', 3, '330204', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330205', '江北区', '江北区', '江北区', 3, '330205', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330206', '北仑区', '北仑区', '北仑区', 3, '330206', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330211', '镇海区', '镇海区', '镇海区', 3, '330211', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330212', '鄞州区', '鄞州区', '鄞州区', 3, '330212', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330225', '象山县', '象山县', '象山县', 3, '330225', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330226', '宁海县', '宁海县', '宁海县', 3, '330226', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330281', '余姚市', '余姚市', '余姚市', 3, '330281', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330282', '慈溪市', '慈溪市', '慈溪市', 3, '330282', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330283', '奉化市', '奉化市', '奉化市', 3, '330283', '3302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3303', '温州市', '温州市', '温州市', 2, '3303', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330302', '鹿城区', '鹿城区', '鹿城区', 3, '330302', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330303', '龙湾区', '龙湾区', '龙湾区', 3, '330303', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330304', '瓯海区', '瓯海区', '瓯海区', 3, '330304', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330322', '洞头县', '洞头县', '洞头县', 3, '330322', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330324', '永嘉县', '永嘉县', '永嘉县', 3, '330324', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330326', '平阳县', '平阳县', '平阳县', 3, '330326', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330327', '苍南县', '苍南县', '苍南县', 3, '330327', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330328', '文成县', '文成县', '文成县', 3, '330328', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330329', '泰顺县', '泰顺县', '泰顺县', 3, '330329', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330381', '瑞安市', '瑞安市', '瑞安市', 3, '330381', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330382', '乐清市', '乐清市', '乐清市', 3, '330382', '3303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3304', '嘉兴市', '嘉兴市', '嘉兴市', 2, '3304', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330401', '经济开发区', '经济开发区', '经济开发区', 3, '330401', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330402', '秀城区', '秀城区', '秀城区', 3, '330402', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330411', '秀洲区', '秀洲区', '秀洲区', 3, '330411', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330421', '嘉善县', '嘉善县', '嘉善县', 3, '330421', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330424', '海盐县', '海盐县', '海盐县', 3, '330424', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330481', '海宁市', '海宁市', '海宁市', 3, '330481', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330482', '平湖市', '平湖市', '平湖市', 3, '330482', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330483', '桐乡市', '桐乡市', '桐乡市', 3, '330483', '3304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3305', '湖州市', '湖州市', '湖州市', 2, '3305', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330502', '吴兴区', '吴兴区', '吴兴区', 3, '330502', '3305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330503', '南浔区', '南浔区', '南浔区', 3, '330503', '3305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330521', '德清县', '德清县', '德清县', 3, '330521', '3305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330522', '长兴县', '长兴县', '长兴县', 3, '330522', '3305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330523', '安吉县', '安吉县', '安吉县', 3, '330523', '3305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3306', '绍兴市', '绍兴市', '绍兴市', 2, '3306', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330602', '绍兴市越城区', '绍兴市越城区', '绍兴市越城区', 3, '330602', '3306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330621', '绍兴县', '绍兴县', '绍兴县', 3, '330621', '3306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330624', '新昌县', '新昌县', '新昌县', 3, '330624', '3306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330681', '诸暨市', '诸暨市', '诸暨市', 3, '330681', '3306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330682', '上虞市', '上虞市', '上虞市', 3, '330682', '3306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330683', '嵊州市', '嵊州市', '嵊州市', 3, '330683', '3306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3307', '金华市', '金华市', '金华市', 2, '3307', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330702', '婺城区', '婺城区', '婺城区', 3, '330702', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330703', '金东区', '金东区', '金东区', 3, '330703', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330723', '武义县', '武义县', '武义县', 3, '330723', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330726', '浦江县', '浦江县', '浦江县', 3, '330726', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330727', '磐安县', '磐安县', '磐安县', 3, '330727', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330781', '兰溪市', '兰溪市', '兰溪市', 3, '330781', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330782', '义乌市', '义乌市', '义乌市', 3, '330782', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330783', '东阳市', '东阳市', '东阳市', 3, '330783', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330784', '永康市', '永康市', '永康市', 3, '330784', '3307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3308', '衢州市', '衢州市', '衢州市', 2, '3308', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330802', '柯城区', '柯城区', '柯城区', 3, '330802', '3308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330803', '衢江区', '衢江区', '衢江区', 3, '330803', '3308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330822', '常山县', '常山县', '常山县', 3, '330822', '3308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330824', '开化县', '开化县', '开化县', 3, '330824', '3308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330825', '龙游县', '龙游县', '龙游县', 3, '330825', '3308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330881', '江山市', '江山市', '江山市', 3, '330881', '3308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3309', '舟山市', '舟山市', '舟山市', 2, '3309', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330902', '定海区', '定海区', '定海区', 3, '330902', '3309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330903', '普陀区', '普陀区', '普陀区', 3, '330903', '3309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330921', '岱山县', '岱山县', '岱山县', 3, '330921', '3309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('330922', '嵊泗县', '嵊泗县', '嵊泗县', 3, '330922', '3309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3310', '台州市', '台州市', '台州市', 2, '3310', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331002', '椒江区', '椒江区', '椒江区', 3, '331002', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331003', '黄岩区', '黄岩区', '黄岩区', 3, '331003', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331004', '路桥区', '路桥区', '路桥区', 3, '331004', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331021', '玉环县', '玉环县', '玉环县', 3, '331021', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331022', '三门县', '三门县', '三门县', 3, '331022', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331023', '天台县', '天台县', '天台县', 3, '331023', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331024', '仙居县', '仙居县', '仙居县', 3, '331024', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331081', '温岭市', '温岭市', '温岭市', 3, '331081', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331082', '临海市', '临海市', '临海市', 3, '331082', '3310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3311', '丽水市', '丽水市', '丽水市', 2, '3311', '33', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331101', '市辖区', '市辖区', '市辖区', 3, '331101', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331102', '莲都区', '莲都区', '莲都区', 3, '331102', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331121', '青田县', '青田县', '青田县', 3, '331121', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331122', '缙云县', '缙云县', '缙云县', 3, '331122', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331123', '遂昌县', '遂昌县', '遂昌县', 3, '331123', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331124', '松阳县', '松阳县', '松阳县', 3, '331124', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331125', '云和县', '云和县', '云和县', 3, '331125', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331126', '庆元县', '庆元县', '庆元县', 3, '331126', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331127', '景宁县', '景宁县', '景宁县', 3, '331127', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('331181', '龙泉市', '龙泉市', '龙泉市', 3, '331181', '3311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('34', '安徽省', '安徽省', '安徽省', 1, '34', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3401', '合肥市', '合肥市', '合肥市', 2, '3401', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340101', '市辖区', '市辖区', '市辖区', 3, '340101', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340102', '瑶海区', '瑶海区', '瑶海区', 3, '340102', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340103', '庐阳区', '庐阳区', '庐阳区', 3, '340103', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340104', '蜀山区', '蜀山区', '蜀山区', 3, '340104', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340105', '经济技术开发区', '经济技术开发区', '经济技术开发区', 3, '340105', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340106', '高新技术开发区', '高新技术开发区', '高新技术开发区', 3, '340106', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340107', '新站综合开发试验区', '新站综合开发试验区', '新站综合开发试验区', 3, '340107', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340108', '政务区社会事业管理处', '政务区社会事业管理处', '政务区社会事业管理处', 3, '340108', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340111', '包河区', '包河区', '包河区', 3, '340111', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340121', '长丰县', '长丰县', '长丰县', 3, '340121', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340122', '肥西县', '肥西县', '肥西县', 3, '340122', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340123', '肥东县', '肥东县', '肥东县', 3, '340123', '3401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3402', '芜湖市', '芜湖市', '芜湖市', 2, '3402', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340202', '镜湖区', '镜湖区', '镜湖区', 3, '340202', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340203', '弋江区', '弋江区', '弋江区', 3, '340203', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340207', '鸠江区', '鸠江区', '鸠江区', 3, '340207', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340208', '三山区', '三山区', '三山区', 3, '340208', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340221', '芜湖县', '芜湖县', '芜湖县', 3, '340221', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340222', '繁昌县', '繁昌县', '繁昌县', 3, '340222', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340223', '南陵县', '南陵县', '南陵县', 3, '340223', '3402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3403', '蚌埠市', '蚌埠市', '蚌埠市', 2, '3403', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340302', '龙子湖区', '龙子湖区', '龙子湖区', 3, '340302', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340303', '蚌山区', '蚌山区', '蚌山区', 3, '340303', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340304', '禹会区', '禹会区', '禹会区', 3, '340304', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340305', '蚌埠市经济开发区', '蚌埠市经济开发区', '蚌埠市经济开发区', 3, '340305', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340306', '蚌埠市高新技术开发区', '蚌埠市高新技术开发区', '蚌埠市高新技术开发区', 3, '340306', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340311', '淮上区', '淮上区', '淮上区', 3, '340311', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340321', '怀远县', '怀远县', '怀远县', 3, '340321', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340322', '五河县', '五河县', '五河县', 3, '340322', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340323', '固镇县', '固镇县', '固镇县', 3, '340323', '3403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3404', '淮南市', '淮南市', '淮南市', 2, '3404', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340402', '大通区', '大通区', '大通区', 3, '340402', '3404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340403', '田家庵区', '田家庵区', '田家庵区', 3, '340403', '3404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340404', '谢家集区', '谢家集区', '谢家集区', 3, '340404', '3404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340405', '八公山区', '八公山区', '八公山区', 3, '340405', '3404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340406', '潘集区', '潘集区', '潘集区', 3, '340406', '3404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340421', '凤台县', '凤台县', '凤台县', 3, '340421', '3404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3405', '马鞍山市', '马鞍山市', '马鞍山市', 2, '3405', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340502', '金家庄区', '金家庄区', '金家庄区', 3, '340502', '3405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340503', '花山区', '花山区', '花山区', 3, '340503', '3405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340504', '雨山区', '雨山区', '雨山区', 3, '340504', '3405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340521', '当涂县', '当涂县', '当涂县', 3, '340521', '3405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3406', '淮北市', '淮北市', '淮北市', 2, '3406', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340602', '杜集区', '杜集区', '杜集区', 3, '340602', '3406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340603', '相山区', '相山区', '相山区', 3, '340603', '3406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340604', '烈山区', '烈山区', '烈山区', 3, '340604', '3406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340621', '濯县', '濯县', '濯县', 3, '340621', '3406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3407', '铜陵市', '铜陵市', '铜陵市', 2, '3407', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340702', '铜官山区', '铜官山区', '铜官山区', 3, '340702', '3407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340703', '狮子山区', '狮子山区', '狮子山区', 3, '340703', '3407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340711', '郊区', '郊区', '郊区', 3, '340711', '3407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340721', '铜陵县', '铜陵县', '铜陵县', 3, '340721', '3407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3408', '安庆市', '安庆市', '安庆市', 2, '3408', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340802', '迎江区', '迎江区', '迎江区', 3, '340802', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340803', '大观区', '大观区', '大观区', 3, '340803', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340804', '宜秀区', '宜秀区', '宜秀区', 3, '340804', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340805', '开发区', '开发区', '开发区', 3, '340805', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340822', '怀宁县', '怀宁县', '怀宁县', 3, '340822', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340823', '枞阳县', '枞阳县', '枞阳县', 3, '340823', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340824', '潜山县', '潜山县', '潜山县', 3, '340824', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340825', '太湖县', '太湖县', '太湖县', 3, '340825', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340827', '望江县', '望江县', '望江县', 3, '340827', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340828', '岳西县', '岳西县', '岳西县', 3, '340828', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('340881', '桐城市', '桐城市', '桐城市', 3, '340881', '3408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3410', '黄山市', '黄山市', '黄山市', 2, '3410', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341002', '屯溪区', '屯溪区', '屯溪区', 3, '341002', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341003', '黄山区', '黄山区', '黄山区', 3, '341003', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341004', '徽州区', '徽州区', '徽州区', 3, '341004', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341021', '歙县', '歙县', '歙县', 3, '341021', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341022', '休宁县', '休宁县', '休宁县', 3, '341022', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341023', '黟县', '黟县', '黟县', 3, '341023', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341024', '祁门县', '祁门县', '祁门县', 3, '341024', '3410', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3411', '滁州市', '滁州市', '滁州市', 2, '3411', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341102', '琅琊区', '琅琊区', '琅琊区', 3, '341102', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341103', '南谯区', '南谯区', '南谯区', 3, '341103', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341122', '来安县', '来安县', '来安县', 3, '341122', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341124', '全椒县', '全椒县', '全椒县', 3, '341124', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341125', '定远县', '定远县', '定远县', 3, '341125', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341126', '凤阳县', '凤阳县', '凤阳县', 3, '341126', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341181', '天长市', '天长市', '天长市', 3, '341181', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341182', '明光市', '明光市', '明光市', 3, '341182', '3411', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3412', '阜阳市', '阜阳市', '阜阳市', 2, '3412', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341202', '颍州区', '颍州区', '颍州区', 3, '341202', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341203', '颍东区', '颍东区', '颍东区', 3, '341203', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341204', '颍泉区', '颍泉区', '颍泉区', 3, '341204', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341221', '临泉县', '临泉县', '临泉县', 3, '341221', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341222', '太和县', '太和县', '太和县', 3, '341222', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341225', '阜南县', '阜南县', '阜南县', 3, '341225', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341226', '颍上县', '颍上县', '颍上县', 3, '341226', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341282', '界首市', '界首市', '界首市', 3, '341282', '3412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3413', '宿州市', '宿州市', '宿州市', 2, '3413', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341302', '墉桥区', '墉桥区', '墉桥区', 3, '341302', '3413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341321', '砀山县', '砀山县', '砀山县', 3, '341321', '3413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341322', '萧县', '萧县', '萧县', 3, '341322', '3413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341323', '灵璧县', '灵璧县', '灵璧县', 3, '341323', '3413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341324', '泗县', '泗县', '泗县', 3, '341324', '3413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3414', '巢湖市', '巢湖市', '巢湖市', 2, '3414', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341402', '居巢区', '居巢区', '居巢区', 3, '341402', '3414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341421', '庐江县', '庐江县', '庐江县', 3, '341421', '3414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341422', '无为县', '无为县', '无为县', 3, '341422', '3414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341423', '含山县', '含山县', '含山县', 3, '341423', '3414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341424', '和县', '和县', '和县', 3, '341424', '3414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3415', '六安市', '六安市', '六安市', 2, '3415', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341502', '金安区', '金安区', '金安区', 3, '341502', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341503', '裕安区', '裕安区', '裕安区', 3, '341503', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341521', '寿县', '寿县', '寿县', 3, '341521', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341522', '霍邱县', '霍邱县', '霍邱县', 3, '341522', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341523', '舒城县', '舒城县', '舒城县', 3, '341523', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341524', '金寨县', '金寨县', '金寨县', 3, '341524', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341525', '霍山县', '霍山县', '霍山县', 3, '341525', '3415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3416', '亳州市', '亳州市', '亳州市', 2, '3416', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341602', '谯城区', '谯城区', '谯城区', 3, '341602', '3416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341621', '涡阳县', '涡阳县', '涡阳县', 3, '341621', '3416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341622', '蒙城县', '蒙城县', '蒙城县', 3, '341622', '3416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341623', '利辛县', '利辛县', '利辛县', 3, '341623', '3416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3417', '池州市', '池州市', '池州市', 2, '3417', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341702', '贵池区', '贵池区', '贵池区', 3, '341702', '3417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341721', '东至县', '东至县', '东至县', 3, '341721', '3417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341722', '石台县', '石台县', '石台县', 3, '341722', '3417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341723', '青阳县', '青阳县', '青阳县', 3, '341723', '3417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3418', '宣城市', '宣城市', '宣城市', 2, '3418', '34', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341802', '宣州区', '宣州区', '宣州区', 3, '341802', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341821', '郎溪县', '郎溪县', '郎溪县', 3, '341821', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341822', '广德县', '广德县', '广德县', 3, '341822', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341823', '泾县', '泾县', '泾县', 3, '341823', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341824', '绩溪县', '绩溪县', '绩溪县', 3, '341824', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341825', '旌德县', '旌德县', '旌德县', 3, '341825', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('341881', '宁国市', '宁国市', '宁国市', 3, '341881', '3418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('35', '福建省', '福建省', '福建省', 1, '35', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3501', '福州市', '福州市', '福州市', 2, '3501', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350102', '鼓楼区', '鼓楼区', '鼓楼区', 3, '350102', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350103', '台江区', '台江区', '台江区', 3, '350103', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350104', '仓山区', '仓山区', '仓山区', 3, '350104', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350105', '马尾区', '马尾区', '马尾区', 3, '350105', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350111', '晋安区', '晋安区', '晋安区', 3, '350111', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350121', '闽侯县', '闽侯县', '闽侯县', 3, '350121', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350122', '连江县', '连江县', '连江县', 3, '350122', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350123', '罗源县', '罗源县', '罗源县', 3, '350123', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350124', '闽清县', '闽清县', '闽清县', 3, '350124', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350125', '永泰县', '永泰县', '永泰县', 3, '350125', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350128', '平潭县', '平潭县', '平潭县', 3, '350128', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350181', '福清市', '福清市', '福清市', 3, '350181', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350182', '长乐市', '长乐市', '长乐市', 3, '350182', '3501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3502', '厦门市', '厦门市', '厦门市', 2, '3502', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350203', '思明区', '思明区', '思明区', 3, '350203', '3502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350205', '海沧区', '海沧区', '海沧区', 3, '350205', '3502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350206', '湖里区', '湖里区', '湖里区', 3, '350206', '3502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350211', '集美区', '集美区', '集美区', 3, '350211', '3502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350212', '同安区', '同安区', '同安区', 3, '350212', '3502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350213', '翔安区', '翔安区', '翔安区', 3, '350213', '3502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3503', '莆田市', '莆田市', '莆田市', 2, '3503', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350302', '城厢区', '城厢区', '城厢区', 3, '350302', '3503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350303', '涵江区', '涵江区', '涵江区', 3, '350303', '3503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350304', '荔城区', '荔城区', '荔城区', 3, '350304', '3503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350305', '秀屿区', '秀屿区', '秀屿区', 3, '350305', '3503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350322', '仙游县', '仙游县', '仙游县', 3, '350322', '3503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3504', '三明市', '三明市', '三明市', 2, '3504', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350402', '梅列区', '梅列区', '梅列区', 3, '350402', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350403', '三元区', '三元区', '三元区', 3, '350403', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350421', '明溪县', '明溪县', '明溪县', 3, '350421', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350423', '清流县', '清流县', '清流县', 3, '350423', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350424', '宁化县', '宁化县', '宁化县', 3, '350424', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350425', '大田县', '大田县', '大田县', 3, '350425', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350426', '尤溪县', '尤溪县', '尤溪县', 3, '350426', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350427', '沙县', '沙县', '沙县', 3, '350427', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350428', '将乐县', '将乐县', '将乐县', 3, '350428', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350429', '泰宁县', '泰宁县', '泰宁县', 3, '350429', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350430', '建宁县', '建宁县', '建宁县', 3, '350430', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350481', '永安市', '永安市', '永安市', 3, '350481', '3504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3505', '泉州市', '泉州市', '泉州市', 2, '3505', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350502', '鲤城区', '鲤城区', '鲤城区', 3, '350502', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350503', '丰泽区', '丰泽区', '丰泽区', 3, '350503', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350504', '洛江区', '洛江区', '洛江区', 3, '350504', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350505', '泉港区', '泉港区', '泉港区', 3, '350505', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350521', '惠安县', '惠安县', '惠安县', 3, '350521', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350524', '安溪县', '安溪县', '安溪县', 3, '350524', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350525', '永春县', '永春县', '永春县', 3, '350525', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350526', '德化县', '德化县', '德化县', 3, '350526', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350581', '石狮市', '石狮市', '石狮市', 3, '350581', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350582', '晋江市', '晋江市', '晋江市', 3, '350582', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350583', '南安市', '南安市', '南安市', 3, '350583', '3505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3506', '漳州市', '漳州市', '漳州市', 2, '3506', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350602', '芗城区', '芗城区', '芗城区', 3, '350602', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350603', '龙文区', '龙文区', '龙文区', 3, '350603', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350604', '常山开发区', '常山开发区', '常山开发区', 3, '350604', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350622', '云霄县', '云霄县', '云霄县', 3, '350622', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350623', '漳浦县', '漳浦县', '漳浦县', 3, '350623', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350624', '诏安县', '诏安县', '诏安县', 3, '350624', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350625', '长泰县', '长泰县', '长泰县', 3, '350625', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350626', '东山县', '东山县', '东山县', 3, '350626', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350627', '南靖县', '南靖县', '南靖县', 3, '350627', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350628', '平和县', '平和县', '平和县', 3, '350628', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350629', '华安县', '华安县', '华安县', 3, '350629', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350681', '龙海市', '龙海市', '龙海市', 3, '350681', '3506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3507', '南平市', '南平市', '南平市', 2, '3507', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350702', '延平区', '延平区', '延平区', 3, '350702', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350721', '顺昌县', '顺昌县', '顺昌县', 3, '350721', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350722', '浦城县', '浦城县', '浦城县', 3, '350722', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350723', '光泽县', '光泽县', '光泽县', 3, '350723', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350724', '松溪县', '松溪县', '松溪县', 3, '350724', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350725', '政和县', '政和县', '政和县', 3, '350725', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350781', '邵武市', '邵武市', '邵武市', 3, '350781', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350782', '武夷山市', '武夷山市', '武夷山市', 3, '350782', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350783', '建瓯市', '建瓯市', '建瓯市', 3, '350783', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350784', '建阳市', '建阳市', '建阳市', 3, '350784', '3507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3508', '龙岩市', '龙岩市', '龙岩市', 2, '3508', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350802', '新罗区', '新罗区', '新罗区', 3, '350802', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350821', '长拓', '长拓', '长拓', 3, '350821', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350822', '永定县', '永定县', '永定县', 3, '350822', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350823', '上杭县', '上杭县', '上杭县', 3, '350823', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350824', '武平县', '武平县', '武平县', 3, '350824', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350825', '连城县', '连城县', '连城县', 3, '350825', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350881', '漳平市', '漳平市', '漳平市', 3, '350881', '3508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3509', '宁德市　', '宁德市　', '宁德市　', 2, '3509', '35', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350902', '蕉城区', '蕉城区', '蕉城区', 3, '350902', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350921', '霞浦县', '霞浦县', '霞浦县', 3, '350921', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350922', '古田县', '古田县', '古田县', 3, '350922', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350923', '屏南县', '屏南县', '屏南县', 3, '350923', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350924', '寿宁县', '寿宁县', '寿宁县', 3, '350924', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350925', '周宁县', '周宁县', '周宁县', 3, '350925', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350926', '柘荣县', '柘荣县', '柘荣县', 3, '350926', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350981', '福安市', '福安市', '福安市', 3, '350981', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('350982', '福鼎市', '福鼎市', '福鼎市', 3, '350982', '3509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('36', '江西省', '江西省', '江西省', 1, '36', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3601', '南昌451', '南昌市', '南昌20', 2, '3601', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360102', '东湖区', '东湖区', '东湖区', 3, '360102', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360103', '西湖区', '西湖区', '西湖区', 3, '360103', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360104', '青云谱区', '青云谱区', '青云谱区', 3, '360104', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360105', '湾里区', '湾里区', '湾里区', 3, '360105', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360111', '青山湖区', '青山湖区', '青山湖区', 3, '360111', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360112', '南昌经济技术开发区', '南昌经济技术开发区', '南昌经济技术开发区', 3, '360112', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360113', '南昌高新区', '南昌高新区', '南昌高新区', 3, '360113', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360114', '红谷滩区', '红谷滩区', '红谷滩区', 3, '360114', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360121', '南昌县', '南昌县', '南昌县', 3, '360121', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360122', '新建县', '新建县', '新建县', 3, '360122', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360123', '安义县', '安义县', '安义县', 3, '360123', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360124', '进贤县', '进贤县', '进贤县', 3, '360124', '3601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3602', '景德镇市', '景德镇市', '景德镇市', 2, '3602', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360202', '昌江区', '昌江区', '昌江区', 3, '360202', '3602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360203', '珠山区', '珠山区', '珠山区', 3, '360203', '3602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360222', '浮梁县', '浮梁县', '浮梁县', 3, '360222', '3602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360281', '乐平市', '乐平市', '乐平市', 3, '360281', '3602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3603', '萍乡市', '萍乡市', '萍乡市', 2, '3603', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360302', '安源区', '安源区', '安源区', 3, '360302', '3603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360313', '湘东区', '湘东区', '湘东区', 3, '360313', '3603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360321', '莲花县', '莲花县', '莲花县', 3, '360321', '3603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360322', '上栗县', '上栗县', '上栗县', 3, '360322', '3603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360323', '芦溪县', '芦溪县', '芦溪县', 3, '360323', '3603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3604', '九江市', '九江市', '九江市', 2, '3604', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360402', '庐山区', '庐山区', '庐山区', 3, '360402', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360403', '浔阳区', '浔阳区', '浔阳区', 3, '360403', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360408', '庐山管理局民政处', '庐山管理局民政处', '庐山管理局民政处', 3, '360408', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360409', '开发区', '开发区', '开发区', 3, '360409', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360421', '九江县', '九江县', '九江县', 3, '360421', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360423', '武宁县', '武宁县', '武宁县', 3, '360423', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360424', '修水县', '修水县', '修水县', 3, '360424', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360425', '永修县', '永修县', '永修县', 3, '360425', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360426', '德安县', '德安县', '德安县', 3, '360426', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360427', '星子县', '星子县', '星子县', 3, '360427', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360428', '都昌县', '都昌县', '都昌县', 3, '360428', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360429', '湖口县', '湖口县', '湖口县', 3, '360429', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360430', '彭泽县', '彭泽县', '彭泽县', 3, '360430', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360431', '共青城', '共青城', '共青城', 3, '360431', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360481', '瑞昌市', '瑞昌市', '瑞昌市', 3, '360481', '3604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3605', '新余市', '新余市', '新余市', 2, '3605', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360502', '渝水区', '渝水区', '渝水区', 3, '360502', '3605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360503', '仙女湖区', '仙女湖区', '仙女湖区', 3, '360503', '3605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360504', '高新开发区', '高新开发区', '高新开发区', 3, '360504', '3605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360521', '分宜县', '分宜县', '分宜县', 3, '360521', '3605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3606', '鹰潭市', '鹰潭市', '鹰潭市', 2, '3606', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360601', '市辖区(龙虎山)', '市辖区(龙虎山)', '市辖区(龙虎山)', 3, '360601', '3606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360602', '月湖区', '月湖区', '月湖区', 3, '360602', '3606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360622', '余江县', '余江县', '余江县', 3, '360622', '3606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360681', '贵溪市', '贵溪市', '贵溪市', 3, '360681', '3606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3607', '赣州市', '赣州市', '赣州市', 2, '3607', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360702', '章贡区', '章贡区', '章贡区', 3, '360702', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360703', '赣州经济技术开发区', '赣州经济技术开发区', '赣州经济技术开发区', 3, '360703', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360721', '赣县', '赣县', '赣县', 3, '360721', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360722', '信丰县', '信丰县', '信丰县', 3, '360722', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360723', '大余县', '大余县', '大余县', 3, '360723', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360724', '上犹县', '上犹县', '上犹县', 3, '360724', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360725', '崇义县', '崇义县', '崇义县', 3, '360725', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360726', '安远县', '安远县', '安远县', 3, '360726', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360727', '龙南县', '龙南县', '龙南县', 3, '360727', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360728', '定南县', '定南县', '定南县', 3, '360728', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360729', '全南县', '全南县', '全南县', 3, '360729', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360730', '宁都县', '宁都县', '宁都县', 3, '360730', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360731', '于都县', '于都县', '于都县', 3, '360731', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360732', '兴国县', '兴国县', '兴国县', 3, '360732', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360733', '会昌县', '会昌县', '会昌县', 3, '360733', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360734', '寻乌县', '寻乌县', '寻乌县', 3, '360734', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360735', '石城县', '石城县', '石城县', 3, '360735', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360781', '瑞金市', '瑞金市', '瑞金市', 3, '360781', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360782', '南康市', '南康市', '南康市', 3, '360782', '3607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3608', '吉安市', '吉安市', '吉安市', 2, '3608', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360802', '吉州区', '吉州区', '吉州区', 3, '360802', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360803', '青原区', '青原区', '青原区', 3, '360803', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360821', '吉安县', '吉安县', '吉安县', 3, '360821', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360822', '吉水县', '吉水县', '吉水县', 3, '360822', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360823', '峡江县', '峡江县', '峡江县', 3, '360823', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360824', '新干县', '新干县', '新干县', 3, '360824', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360825', '永丰县', '永丰县', '永丰县', 3, '360825', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360826', '泰和县', '泰和县', '泰和县', 3, '360826', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360827', '遂川县', '遂川县', '遂川县', 3, '360827', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360828', '万安县', '万安县', '万安县', 3, '360828', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360829', '安福县', '安福县', '安福县', 3, '360829', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360830', '永新县', '永新县', '永新县', 3, '360830', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360881', '井冈山市', '井冈山市', '井冈山市', 3, '360881', '3608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3609', '宜春市', '宜春市', '宜春市', 2, '3609', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360902', '袁州区', '袁州区', '袁州区', 3, '360902', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360921', '奉新县', '奉新县', '奉新县', 3, '360921', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360922', '万载县', '万载县', '万载县', 3, '360922', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360923', '上高县', '上高县', '上高县', 3, '360923', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360924', '宜丰县', '宜丰县', '宜丰县', 3, '360924', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360925', '靖安县', '靖安县', '靖安县', 3, '360925', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360926', '铜鼓县', '铜鼓县', '铜鼓县', 3, '360926', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360981', '丰城市', '丰城市', '丰城市', 3, '360981', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360982', '樟树市', '樟树市', '樟树市', 3, '360982', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('360983', '高安市', '高安市', '高安市', 3, '360983', '3609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3610', '抚州市', '抚州市', '抚州市', 2, '3610', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361002', '临川区', '临川区', '临川区', 3, '361002', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361021', '南城县', '南城县', '南城县', 3, '361021', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361022', '黎川县', '黎川县', '黎川县', 3, '361022', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361023', '南丰县', '南丰县', '南丰县', 3, '361023', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361024', '崇仁县', '崇仁县', '崇仁县', 3, '361024', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361025', '乐安县', '乐安县', '乐安县', 3, '361025', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361026', '宜黄县', '宜黄县', '宜黄县', 3, '361026', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361027', '金溪县', '金溪县', '金溪县', 3, '361027', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361028', '资溪县', '资溪县', '资溪县', 3, '361028', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361029', '东乡县', '东乡县', '东乡县', 3, '361029', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361030', '广昌县', '广昌县', '广昌县', 3, '361030', '3610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3611', '上饶市', '上饶市', '上饶市', 2, '3611', '36', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361102', '信州区', '信州区', '信州区', 3, '361102', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361121', '上饶县', '上饶县', '上饶县', 3, '361121', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361122', '广丰县', '广丰县', '广丰县', 3, '361122', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361123', '玉山县', '玉山县', '玉山县', 3, '361123', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361124', '铅山县', '铅山县', '铅山县', 3, '361124', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361125', '横峰县', '横峰县', '横峰县', 3, '361125', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361126', '弋阳县', '弋阳县', '弋阳县', 3, '361126', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361127', '余干县', '余干县', '余干县', 3, '361127', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361128', '鄱阳县', '鄱阳县', '鄱阳县', 3, '361128', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361129', '万年县', '万年县', '万年县', 3, '361129', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361130', '婺源县', '婺源县', '婺源县', 3, '361130', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('361181', '德兴市', '德兴市', '德兴市', 3, '361181', '3611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('37', '山东省', '山东省', '山东省', 1, '37', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3701', '济南市', '济南市', '济南市', 2, '3701', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370102', '历下区', '历下区', '历下区', 3, '370102', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370103', '市中区', '市中区', '市中区', 3, '370103', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370104', '槐荫区', '槐荫区', '槐荫区', 3, '370104', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370105', '天桥区', '天桥区', '天桥区', 3, '370105', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370112', '历城区', '历城区', '历城区', 3, '370112', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370113', '长清区', '长清区', '长清区', 3, '370113', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370114', '济南市开发区', '济南市开发区', '济南市开发区', 3, '370114', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370124', '平阴县', '平阴县', '平阴县', 3, '370124', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370125', '济阳县', '济阳县', '济阳县', 3, '370125', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370126', '商河县', '商河县', '商河县', 3, '370126', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370181', '章丘市', '章丘市', '章丘市', 3, '370181', '3701', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3702', '青岛市', '青岛市', '青岛市', 2, '3702', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370202', '市南区', '市南区', '市南区', 3, '370202', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370203', '市北区', '市北区', '市北区', 3, '370203', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370205', '四方区', '四方区', '四方区', 3, '370205', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370211', '黄岛区', '黄岛区', '黄岛区', 3, '370211', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370212', '崂山区', '崂山区', '崂山区', 3, '370212', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370213', '李沧区', '李沧区', '李沧区', 3, '370213', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370214', '城阳区', '城阳区', '城阳区', 3, '370214', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370281', '胶州市', '胶州市', '胶州市', 3, '370281', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370282', '即墨市', '即墨市', '即墨市', 3, '370282', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370283', '平度市', '平度市', '平度市', 3, '370283', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370284', '胶南市', '胶南市', '胶南市', 3, '370284', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370285', '莱西市', '莱西市', '莱西市', 3, '370285', '3702', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3703', '淄博市', '淄博市', '淄博市', 2, '3703', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370302', '淄川区', '淄川区', '淄川区', 3, '370302', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370303', '张店区', '张店区', '张店区', 3, '370303', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370304', '博山区', '博山区', '博山区', 3, '370304', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370305', '临淄区', '临淄区', '临淄区', 3, '370305', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370306', '周村区', '周村区', '周村区', 3, '370306', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370307', '淄博市高新技术开发区', '淄博市高新技术开发区', '淄博市高新技术开发区', 3, '370307', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370321', '桓台县', '桓台县', '桓台县', 3, '370321', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370322', '高青县', '高青县', '高青县', 3, '370322', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370323', '沂源县', '沂源县', '沂源县', 3, '370323', '3703', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3704', '枣庄市', '枣庄市', '枣庄市', 2, '3704', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370402', '市中区', '市中区', '市中区', 3, '370402', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370403', '薛城区', '薛城区', '薛城区', 3, '370403', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370404', '峄城区', '峄城区', '峄城区', 3, '370404', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370405', '台儿庄区', '台儿庄区', '台儿庄区', 3, '370405', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370406', '山亭区', '山亭区', '山亭区', 3, '370406', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370481', '滕州市', '滕州市', '滕州市', 3, '370481', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370499', '枣庄市高新技术开发区', '枣庄市高新技术开发区', '枣庄市高新技术开发区', 3, '370499', '3704', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3705', '东营市', '东营市', '东营市', 2, '3705', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370502', '东营区', '东营区', '东营区', 3, '370502', '3705', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370503', '河口区', '河口区', '河口区', 3, '370503', '3705', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370521', '垦利县', '垦利县', '垦利县', 3, '370521', '3705', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370522', '利津县', '利津县', '利津县', 3, '370522', '3705', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370523', '广饶县', '广饶县', '广饶县', 3, '370523', '3705', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3706', '烟台市', '烟台市', '烟台市', 2, '3706', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370602', '芝罘区', '芝罘区', '芝罘区', 3, '370602', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370611', '福山区', '福山区', '福山区', 3, '370611', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370612', '牟平区', '牟平区', '牟平区', 3, '370612', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370613', '莱山区', '莱山区', '莱山区', 3, '370613', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370614', '开发区', '开发区', '开发区', 3, '370614', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370634', '长岛县', '长岛县', '长岛县', 3, '370634', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370681', '龙口市', '龙口市', '龙口市', 3, '370681', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370682', '莱阳市', '莱阳市', '莱阳市', 3, '370682', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370683', '莱州市', '莱州市', '莱州市', 3, '370683', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370684', '蓬莱市', '蓬莱市', '蓬莱市', 3, '370684', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370685', '招远市', '招远市', '招远市', 3, '370685', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370686', '栖霞市', '栖霞市', '栖霞市', 3, '370686', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370687', '海阳市', '海阳市', '海阳市', 3, '370687', '3706', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3707', '潍坊市', '潍坊市', '潍坊市', 2, '3707', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370702', '潍城区', '潍城区', '潍城区', 3, '370702', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370703', '寒亭区', '寒亭区', '寒亭区', 3, '370703', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370704', '坊子区', '坊子区', '坊子区', 3, '370704', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370705', '奎文区', '奎文区', '奎文区', 3, '370705', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370706', '潍坊市高新技术开发区', '潍坊市高新技术开发区', '潍坊市高新技术开发区', 3, '370706', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370707', '潍坊市海洋技术开发区', '潍坊市海洋技术开发区', '潍坊市海洋技术开发区', 3, '370707', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370724', '临朐县', '临朐县', '临朐县', 3, '370724', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370725', '昌乐县', '昌乐县', '昌乐县', 3, '370725', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370781', '青州市', '青州市', '青州市', 3, '370781', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370782', '诸城市', '诸城市', '诸城市', 3, '370782', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370783', '寿光市', '寿光市', '寿光市', 3, '370783', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370784', '安丘市', '安丘市', '安丘市', 3, '370784', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370785', '高密市', '高密市', '高密市', 3, '370785', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370786', '昌邑市', '昌邑市', '昌邑市', 3, '370786', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370799', '潍坊经济技术开发区', '潍坊经济技术开发区', '潍坊经济技术开发区', 3, '370799', '3707', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3708', '济宁市', '济宁市', '济宁市', 2, '3708', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370802', '市中区', '市中区', '市中区', 3, '370802', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370811', '任城区', '任城区', '任城区', 3, '370811', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370812', '济宁市高新技术开发区', '济宁市高新技术开发区', '济宁市高新技术开发区', 3, '370812', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370826', '微山县', '微山县', '微山县', 3, '370826', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370827', '鱼台县', '鱼台县', '鱼台县', 3, '370827', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370828', '金乡县', '金乡县', '金乡县', 3, '370828', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370829', '嘉祥县', '嘉祥县', '嘉祥县', 3, '370829', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370830', '汶上县', '汶上县', '汶上县', 3, '370830', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370831', '泗水县', '泗水县', '泗水县', 3, '370831', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370832', '梁山县', '梁山县', '梁山县', 3, '370832', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370881', '曲阜市', '曲阜市', '曲阜市', 3, '370881', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370882', '兖州市', '兖州市', '兖州市', 3, '370882', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370883', '邹城市', '邹城市', '邹城市', 3, '370883', '3708', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3709', '泰安市', '泰安市', '泰安市', 2, '3709', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370902', '泰山区', '泰山区', '泰山区', 3, '370902', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370903', '岱岳区', '岱岳区', '岱岳区', 3, '370903', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370904', '泰安市高新技术开发区', '泰安市高新技术开发区', '泰安市高新技术开发区', 3, '370904', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370921', '宁阳县', '宁阳县', '宁阳县', 3, '370921', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370923', '东平县', '东平县', '东平县', 3, '370923', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370982', '新泰市', '新泰市', '新泰市', 3, '370982', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('370983', '肥城市', '肥城市', '肥城市', 3, '370983', '3709', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3710', '威海市', '威海市', '威海市', 2, '3710', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371002', '环翠区', '环翠区', '环翠区', 3, '371002', '3710', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371003', '威海市经济技术开发区', '威海市经济技术开发区', '威海市经济技术开发区', 3, '371003', '3710', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371004', '威海市高新技术开发区', '威海市高新技术开发区', '威海市高新技术开发区', 3, '371004', '3710', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371081', '文登市', '文登市', '文登市', 3, '371081', '3710', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371082', '荣成市', '荣成市', '荣成市', 3, '371082', '3710', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371083', '乳山市', '乳山市', '乳山市', 3, '371083', '3710', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3711', '日照市', '日照市', '日照市', 2, '3711', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371102', '东港区民政局', '东港区民政局', '东港区民政局', 3, '371102', '3711', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371103', '岚山区', '岚山区', '岚山区', 3, '371103', '3711', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371121', '五莲县', '五莲县', '五莲县', 3, '371121', '3711', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371122', '莒县', '莒县', '莒县', 3, '371122', '3711', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371199', '日照市开发区', '日照市开发区', '日照市开发区', 3, '371199', '3711', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3712', '莱芜市', '莱芜市', '莱芜市', 2, '3712', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371202', '莱城区', '莱城区', '莱城区', 3, '371202', '3712', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371203', '钢城区', '钢城区', '钢城区', 3, '371203', '3712', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371204', '开发区', '开发区', '开发区', 3, '371204', '3712', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3713', '临沂市', '临沂市', '临沂市', 2, '3713', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371302', '兰山区', '兰山区', '兰山区', 3, '371302', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371311', '罗庄区', '罗庄区', '罗庄区', 3, '371311', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371312', '河东区', '河东区', '河东区', 3, '371312', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371321', '沂南县', '沂南县', '沂南县', 3, '371321', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371322', '郯城县', '郯城县', '郯城县', 3, '371322', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371323', '沂水县', '沂水县', '沂水县', 3, '371323', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371324', '苍山县', '苍山县', '苍山县', 3, '371324', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371325', '费县', '费县', '费县', 3, '371325', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371326', '平邑县', '平邑县', '平邑县', 3, '371326', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371327', '莒南县', '莒南县', '莒南县', 3, '371327', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371328', '蒙阴县', '蒙阴县', '蒙阴县', 3, '371328', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371329', '临沭县', '临沭县', '临沭县', 3, '371329', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371398', '临沂市经济开发区', '临沂市经济开发区', '临沂市经济开发区', 3, '371398', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371399', '临沂市高新技术开发区', '临沂市高新技术开发区', '临沂市高新技术开发区', 3, '371399', '3713', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3714', '德州市', '德州市', '德州市', 2, '3714', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371402', '德城区', '德城区', '德城区', 3, '371402', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371421', '陵县', '陵县', '陵县', 3, '371421', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371422', '宁津县', '宁津县', '宁津县', 3, '371422', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371423', '庆云县', '庆云县', '庆云县', 3, '371423', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371424', '临邑县', '临邑县', '临邑县', 3, '371424', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371425', '齐河县', '齐河县', '齐河县', 3, '371425', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371426', '平原县', '平原县', '平原县', 3, '371426', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371427', '夏津县', '夏津县', '夏津县', 3, '371427', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371428', '武城县', '武城县', '武城县', 3, '371428', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371481', '乐陵市', '乐陵市', '乐陵市', 3, '371481', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371482', '禹城市', '禹城市', '禹城市', 3, '371482', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371498', '德州市商贸区', '德州市商贸区', '德州市商贸区', 3, '371498', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371499', '德州市经济开发区', '德州市经济开发区', '德州市经济开发区', 3, '371499', '3714', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3715', '聊城市', '聊城市', '聊城市', 2, '3715', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371502', '东昌府区', '东昌府区', '东昌府区', 3, '371502', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371521', '阳谷县', '阳谷县', '阳谷县', 3, '371521', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371522', '莘县', '莘县', '莘县', 3, '371522', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371523', '茌平县', '茌平县', '茌平县', 3, '371523', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371524', '东阿县', '东阿县', '东阿县', 3, '371524', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371525', '冠县', '冠县', '冠县', 3, '371525', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371526', '高唐县', '高唐县', '高唐县', 3, '371526', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371581', '临清市', '临清市', '临清市', 3, '371581', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371599', '聊城市经济技术开发区', '聊城市经济技术开发区', '聊城市经济技术开发区', 3, '371599', '3715', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3716', '滨州市', '滨州市', '滨州市', 2, '3716', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371602', '滨城区', '滨城区', '滨城区', 3, '371602', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371621', '惠民县', '惠民县', '惠民县', 3, '371621', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371622', '阳信县', '阳信县', '阳信县', 3, '371622', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371623', '无棣县', '无棣县', '无棣县', 3, '371623', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371624', '沾化县', '沾化县', '沾化县', 3, '371624', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371625', '博兴县', '博兴县', '博兴县', 3, '371625', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371626', '邹平县', '邹平县', '邹平县', 3, '371626', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371699', '滨州市经济技术开发区', '滨州市经济技术开发区', '滨州市经济技术开发区', 3, '371699', '3716', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('3717', '菏泽市', '菏泽市', '菏泽市', 2, '3717', '37', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371702', '牡丹区', '牡丹区', '牡丹区', 3, '371702', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371712', '菏泽市开发区', '菏泽市开发区', '菏泽市开发区', 3, '371712', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371721', '曹县', '曹县', '曹县', 3, '371721', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371722', '单县', '单县', '单县', 3, '371722', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371723', '成武县', '成武县', '成武县', 3, '371723', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371724', '巨野县', '巨野县', '巨野县', 3, '371724', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371725', '郓城县', '郓城县', '郓城县', 3, '371725', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371726', '鄄城县', '鄄城县', '鄄城县', 3, '371726', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371727', '定陶县', '定陶县', '定陶县', 3, '371727', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('371728', '东明县', '东明县', '东明县', 3, '371728', '3717', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('41', '河南省', '河南省', '河南省', 1, '41', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4101', '郑州市', '郑州市', '郑州市', 2, '4101', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410102', '中原区', '中原区', '中原区', 3, '410102', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410103', '二七区', '二七区', '二七区', 3, '410103', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410104', '管城回族区', '管城回族区', '管城回族区', 3, '410104', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410105', '金水区', '金水区', '金水区', 3, '410105', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410106', '上街区', '上街区', '上街区', 3, '410106', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410108', '惠济区', '惠济区', '惠济区', 3, '410108', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410110', '郑州经济技术开发区', '郑州经济技术开发区', '郑州经济技术开发区', 3, '410110', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410111', '郑州高新区', '郑州高新区', '郑州高新区', 3, '410111', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410122', '中牟县', '中牟县', '中牟县', 3, '410122', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410181', '巩义市', '巩义市', '巩义市', 3, '410181', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410182', '荥阳市', '荥阳市', '荥阳市', 3, '410182', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410183', '新密市', '新密市', '新密市', 3, '410183', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410184', '新郑市', '新郑市', '新郑市', 3, '410184', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410185', '登封市', '登封市', '登封市', 3, '410185', '4101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4102', '开封市', '开封市', '开封市', 2, '4102', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410202', '龙亭区', '龙亭区', '龙亭区', 3, '410202', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410203', '顺河回族区', '顺河回族区', '顺河回族区', 3, '410203', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410204', '鼓楼区', '鼓楼区', '鼓楼区', 3, '410204', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410205', '禹王台区', '禹王台区', '禹王台区', 3, '410205', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410211', '金明区', '金明区', '金明区', 3, '410211', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410221', '杞县', '杞县', '杞县', 3, '410221', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410222', '通许县', '通许县', '通许县', 3, '410222', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410223', '尉氏县', '尉氏县', '尉氏县', 3, '410223', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410224', '开封县', '开封县', '开封县', 3, '410224', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410225', '兰考县', '兰考县', '兰考县', 3, '410225', '4102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4103', '洛阳市', '洛阳市', '洛阳市', 2, '4103', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410302', '老城区', '老城区', '老城区', 3, '410302', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410303', '西工区', '西工区', '西工区', 3, '410303', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410304', '廛河回族区', '廛河回族区', '廛河回族区', 3, '410304', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410305', '涧西区', '涧西区', '涧西区', 3, '410305', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410306', '吉利区', '吉利区', '吉利区', 3, '410306', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410307', '洛龙区', '洛龙区', '洛龙区', 3, '410307', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410308', '高新开发区', '高新开发区', '高新开发区', 3, '410308', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410322', '孟津县', '孟津县', '孟津县', 3, '410322', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410323', '新安县', '新安县', '新安县', 3, '410323', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410324', '栾川县', '栾川县', '栾川县', 3, '410324', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410325', '嵩县', '嵩县', '嵩县', 3, '410325', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410326', '汝阳县', '汝阳县', '汝阳县', 3, '410326', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410327', '宜阳县', '宜阳县', '宜阳县', 3, '410327', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410328', '洛宁县', '洛宁县', '洛宁县', 3, '410328', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410329', '伊川县', '伊川县', '伊川县', 3, '410329', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410381', '偃师市', '偃师市', '偃师市', 3, '410381', '4103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4104', '平顶山市', '平顶山市', '平顶山市', 2, '4104', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410402', '新华区', '新华区', '新华区', 3, '410402', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410403', '卫东区', '卫东区', '卫东区', 3, '410403', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410404', '石龙区', '石龙区', '石龙区', 3, '410404', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410411', '湛河区', '湛河区', '湛河区', 3, '410411', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410421', '宝丰县', '宝丰县', '宝丰县', 3, '410421', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410422', '叶县', '叶县', '叶县', 3, '410422', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410423', '鲁山县', '鲁山县', '鲁山县', 3, '410423', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410425', '郏县', '郏县', '郏县', 3, '410425', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410481', '舞钢市', '舞钢市', '舞钢市', 3, '410481', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410482', '汝州市', '汝州市', '汝州市', 3, '410482', '4104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4105', '安阳市', '安阳市', '安阳市', 2, '4105', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410502', '文峰区', '文峰区', '文峰区', 3, '410502', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410503', '北关区', '北关区', '北关区', 3, '410503', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410505', '殷都区', '殷都区', '殷都区', 3, '410505', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410506', '龙安区', '龙安区', '龙安区', 3, '410506', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410507', '开发区', '开发区', '开发区', 3, '410507', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410522', '安阳县', '安阳县', '安阳县', 3, '410522', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410523', '汤阴县', '汤阴县', '汤阴县', 3, '410523', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410526', '滑县', '滑县', '滑县', 3, '410526', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410527', '内黄县', '内黄县', '内黄县', 3, '410527', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410581', '林州市', '林州市', '林州市', 3, '410581', '4105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4106', '鹤壁市', '鹤壁市', '鹤壁市', 2, '4106', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410602', '鹤山区', '鹤山区', '鹤山区', 3, '410602', '4106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410603', '山城区', '山城区', '山城区', 3, '410603', '4106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410604', '开发区', '开发区', '开发区', 3, '410604', '4106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410611', '淇滨区', '淇滨区', '淇滨区', 3, '410611', '4106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410621', '浚县', '浚县', '浚县', 3, '410621', '4106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410622', '淇县', '淇县', '淇县', 3, '410622', '4106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4107', '新乡市', '新乡市', '新乡市', 2, '4107', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410702', '红旗区', '红旗区', '红旗区', 3, '410702', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410703', '卫滨区', '卫滨区', '卫滨区', 3, '410703', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410704', '凤泉区', '凤泉区', '凤泉区', 3, '410704', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410711', '牧野区', '牧野区', '牧野区', 3, '410711', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410721', '新乡县', '新乡县', '新乡县', 3, '410721', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410724', '获嘉县', '获嘉县', '获嘉县', 3, '410724', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410725', '原阳县', '原阳县', '原阳县', 3, '410725', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410726', '延津县', '延津县', '延津县', 3, '410726', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410727', '封丘县', '封丘县', '封丘县', 3, '410727', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410728', '长垣县', '长垣县', '长垣县', 3, '410728', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410781', '卫辉市', '卫辉市', '卫辉市', 3, '410781', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410782', '辉县市', '辉县市', '辉县市', 3, '410782', '4107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4108', '焦作市', '焦作市', '焦作市', 2, '4108', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410802', '解放区', '解放区', '解放区', 3, '410802', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410803', '中站区', '中站区', '中站区', 3, '410803', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410804', '马村区', '马村区', '马村区', 3, '410804', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410811', '山阳区', '山阳区', '山阳区', 3, '410811', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410821', '修武县', '修武县', '修武县', 3, '410821', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410822', '博爱县', '博爱县', '博爱县', 3, '410822', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410823', '武陟县', '武陟县', '武陟县', 3, '410823', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410825', '温县', '温县', '温县', 3, '410825', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410882', '沁阳市', '沁阳市', '沁阳市', 3, '410882', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410883', '孟州市', '孟州市', '孟州市', 3, '410883', '4108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4109', '濮阳市', '濮阳市', '濮阳市', 2, '4109', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410902', '华龙区', '华龙区', '华龙区', 3, '410902', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410903', '濮阳高新区', '濮阳高新区', '濮阳高新区', 3, '410903', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410922', '清丰县', '清丰县', '清丰县', 3, '410922', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410923', '南乐县', '南乐县', '南乐县', 3, '410923', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410926', '范县', '范县', '范县', 3, '410926', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410927', '台前县', '台前县', '台前县', 3, '410927', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('410928', '濮阳县', '濮阳县', '濮阳县', 3, '410928', '4109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4110', '许昌市', '许昌市', '许昌市', 2, '4110', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411002', '魏都区', '魏都区', '魏都区', 3, '411002', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411003', '东城区管委会', '东城区管委会', '东城区管委会', 3, '411003', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411004', '经济开发区管委会', '经济开发区管委会', '经济开发区管委会', 3, '411004', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411023', '许昌县', '许昌县', '许昌县', 3, '411023', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411024', '鄢陵县', '鄢陵县', '鄢陵县', 3, '411024', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411025', '襄城县', '襄城县', '襄城县', 3, '411025', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411081', '禹州市', '禹州市', '禹州市', 3, '411081', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411082', '长葛市', '长葛市', '长葛市', 3, '411082', '4110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4111', '漯河市', '漯河市', '漯河市', 2, '4111', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411102', '源汇区', '源汇区', '源汇区', 3, '411102', '4111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411103', '郾城区', '郾城区', '郾城区', 3, '411103', '4111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411104', '召陵区', '召陵区', '召陵区', 3, '411104', '4111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411121', '舞阳县', '舞阳县', '舞阳县', 3, '411121', '4111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411122', '临颖县', '临颖县', '临颖县', 3, '411122', '4111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4112', '三门峡市', '三门峡市', '三门峡市', 2, '4112', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411202', '湖滨区', '湖滨区', '湖滨区', 3, '411202', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411203', '开发区', '开发区', '开发区', 3, '411203', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411221', '渑池县', '渑池县', '渑池县', 3, '411221', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411222', '陕县', '陕县', '陕县', 3, '411222', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411224', '卢氏县', '卢氏县', '卢氏县', 3, '411224', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411281', '义马市', '义马市', '义马市', 3, '411281', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411282', '灵宝市', '灵宝市', '灵宝市', 3, '411282', '4112', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4113', '南阳市', '南阳市', '南阳市', 2, '4113', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411302', '宛城区', '宛城区', '宛城区', 3, '411302', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411303', '卧龙区', '卧龙区', '卧龙区', 3, '411303', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411321', '南召县', '南召县', '南召县', 3, '411321', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411322', '方城县', '方城县', '方城县', 3, '411322', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411323', '西峡县', '西峡县', '西峡县', 3, '411323', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411324', '镇平县', '镇平县', '镇平县', 3, '411324', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411325', '内乡县', '内乡县', '内乡县', 3, '411325', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411326', '淅川县', '淅川县', '淅川县', 3, '411326', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411327', '社旗县', '社旗县', '社旗县', 3, '411327', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411328', '唐河县', '唐河县', '唐河县', 3, '411328', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411329', '新野县', '新野县', '新野县', 3, '411329', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411330', '桐柏县', '桐柏县', '桐柏县', 3, '411330', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411381', '邓州市', '邓州市', '邓州市', 3, '411381', '4113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4114', '商丘市', '商丘市', '商丘市', 2, '4114', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411402', '梁园区', '梁园区', '梁园区', 3, '411402', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411403', '睢阳区', '睢阳区', '睢阳区', 3, '411403', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411421', '民权县', '民权县', '民权县', 3, '411421', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411422', '钬', '钬', '钬', 3, '411422', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411423', '宁陵县', '宁陵县', '宁陵县', 3, '411423', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411424', '柘城县', '柘城县', '柘城县', 3, '411424', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411425', '虞城县', '虞城县', '虞城县', 3, '411425', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411426', '夏邑县', '夏邑县', '夏邑县', 3, '411426', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411481', '永城市', '永城市', '永城市', 3, '411481', '4114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4115', '信阳市', '信阳市', '信阳市', 2, '4115', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411502', '浉河区', '浉河区', '浉河区', 3, '411502', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411503', '平桥区', '平桥区', '平桥区', 3, '411503', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411521', '罗山县', '罗山县', '罗山县', 3, '411521', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411522', '光山县', '光山县', '光山县', 3, '411522', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411523', '新县', '新县', '新县', 3, '411523', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411524', '商城县', '商城县', '商城县', 3, '411524', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411525', '固始县', '固始县', '固始县', 3, '411525', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411526', '潢川县', '潢川县', '潢川县', 3, '411526', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411527', '淮滨县', '淮滨县', '淮滨县', 3, '411527', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411528', '息县', '息县', '息县', 3, '411528', '4115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4116', '周口市', '周口市', '周口市', 2, '4116', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411602', '川汇区', '川汇区', '川汇区', 3, '411602', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411621', '扶沟县', '扶沟县', '扶沟县', 3, '411621', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411622', '西华县', '西华县', '西华县', 3, '411622', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411623', '商水县', '商水县', '商水县', 3, '411623', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411624', '沈丘县', '沈丘县', '沈丘县', 3, '411624', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411625', '郸城县', '郸城县', '郸城县', 3, '411625', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411626', '淮阳县', '淮阳县', '淮阳县', 3, '411626', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411627', '太康县', '太康县', '太康县', 3, '411627', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411628', '鹿邑县', '鹿邑县', '鹿邑县', 3, '411628', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411681', '项城市', '项城市', '项城市', 3, '411681', '4116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4117', '驻马店市', '驻马店市', '驻马店市', 2, '4117', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411702', '驿城区', '驿城区', '驿城区', 3, '411702', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411703', '高新区', '高新区', '高新区', 3, '411703', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411721', '西平县', '西平县', '西平县', 3, '411721', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411722', '上蔡县', '上蔡县', '上蔡县', 3, '411722', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411723', '平舆县', '平舆县', '平舆县', 3, '411723', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411724', '正阳县', '正阳县', '正阳县', 3, '411724', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411725', '确山县', '确山县', '确山县', 3, '411725', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411726', '泌阳县', '泌阳县', '泌阳县', 3, '411726', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411727', '汝南县', '汝南县', '汝南县', 3, '411727', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411728', '遂平县', '遂平县', '遂平县', 3, '411728', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('411729', '新蔡县', '新蔡县', '新蔡县', 3, '411729', '4117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4129', '济源市', '济源市', '济源市', 2, '4129', '41', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('42', '湖北省', '湖北省', '湖北省', 1, '42', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4201', '武汉市', '武汉市', '武汉市', 2, '4201', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420102', '江岸区', '江岸区', '江岸区', 3, '420102', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420103', '江汉区', '江汉区', '江汉区', 3, '420103', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420104', '桥口区', '桥口区', '桥口区', 3, '420104', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420105', '汉阳区', '汉阳区', '汉阳区', 3, '420105', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420106', '武昌区', '武昌区', '武昌区', 3, '420106', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420107', '青山区', '青山区', '青山区', 3, '420107', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420111', '洪山区', '洪山区', '洪山区', 3, '420111', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420112', '东西湖区', '东西湖区', '东西湖区', 3, '420112', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420113', '汉南区', '汉南区', '汉南区', 3, '420113', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420114', '蔡甸区', '蔡甸区', '蔡甸区', 3, '420114', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420115', '江夏区', '江夏区', '江夏区', 3, '420115', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420116', '黄陂区', '黄陂区', '黄陂区', 3, '420116', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420117', '新洲区', '新洲区', '新洲区', 3, '420117', '4201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4202', '黄石市', '黄石市', '黄石市', 2, '4202', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420201', '市辖区', '市辖区', '市辖区', 3, '420201', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420202', '黄石港区', '黄石港区', '黄石港区', 3, '420202', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420203', '西塞山区', '西塞山区', '西塞山区', 3, '420203', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420204', '下陆区', '下陆区', '下陆区', 3, '420204', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420205', '铁山区', '铁山区', '铁山区', 3, '420205', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420222', '阳新县', '阳新县', '阳新县', 3, '420222', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420281', '大冶市', '大冶市', '大冶市', 3, '420281', '4202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4203', '十堰市', '十堰市', '十堰市', 2, '4203', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420302', '茅箭区', '茅箭区', '茅箭区', 3, '420302', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420303', '张湾区', '张湾区', '张湾区', 3, '420303', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420321', '郧县', '郧县', '郧县', 3, '420321', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420322', '郧西县', '郧西县', '郧西县', 3, '420322', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420323', '竹山县', '竹山县', '竹山县', 3, '420323', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420324', '竹溪县', '竹溪县', '竹溪县', 3, '420324', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420325', '房县', '房县', '房县', 3, '420325', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420381', '丹江口市', '丹江口市', '丹江口市', 3, '420381', '4203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4205', '宜昌市', '宜昌市', '宜昌市', 2, '4205', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420502', '西陵区', '西陵区', '西陵区', 3, '420502', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420503', '伍家岗区', '伍家岗区', '伍家岗区', 3, '420503', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420504', '点军区', '点军区', '点军区', 3, '420504', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420505', '猇亭区', '猇亭区', '猇亭区', 3, '420505', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420506', '夷陵区', '夷陵区', '夷陵区', 3, '420506', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420525', '远安县', '远安县', '远安县', 3, '420525', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420526', '兴山县', '兴山县', '兴山县', 3, '420526', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420527', '秭归县', '秭归县', '秭归县', 3, '420527', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420528', '长阳土家族自治县', '长阳土家族自治县', '长阳土家族自治县', 3, '420528', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420529', '五峰土家族自治县', '五峰土家族自治县', '五峰土家族自治县', 3, '420529', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420581', '宜都市', '宜都市', '宜都市', 3, '420581', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420582', '当阳市', '当阳市', '当阳市', 3, '420582', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420583', '枝江市', '枝江市', '枝江市', 3, '420583', '4205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4206', '襄樊市', '襄樊市', '襄樊市', 2, '4206', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420602', '襄城区', '襄城区', '襄城区', 3, '420602', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420606', '樊城区', '樊城区', '樊城区', 3, '420606', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420607', '襄阳区', '襄阳区', '襄阳区', 3, '420607', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420624', '南漳县民政局', '南漳县民政局', '南漳县民政局', 3, '420624', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420625', '谷城县', '谷城县', '谷城县', 3, '420625', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420626', '保康县', '保康县', '保康县', 3, '420626', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420682', '老河口市', '老河口市', '老河口市', 3, '420682', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420683', '枣阳市', '枣阳市', '枣阳市', 3, '420683', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420684', '宜城市', '宜城市', '宜城市', 3, '420684', '4206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4207', '鄂州市', '鄂州市', '鄂州市', 2, '4207', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420702', '粱子湖区', '粱子湖区', '粱子湖区', 3, '420702', '4207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420703', '华容区', '华容区', '华容区', 3, '420703', '4207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420704', '鄂城区', '鄂城区', '鄂城区', 3, '420704', '4207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4208', '荆门市', '荆门市', '荆门市', 2, '4208', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420802', '东宝区', '东宝区', '东宝区', 3, '420802', '4208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420804', '掇刀区', '掇刀区', '掇刀区', 3, '420804', '4208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420821', '京山县', '京山县', '京山县', 3, '420821', '4208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420822', '沙洋县', '沙洋县', '沙洋县', 3, '420822', '4208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420881', '钟祥市', '钟祥市', '钟祥市', 3, '420881', '4208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4209', '孝感市', '孝感市', '孝感市', 2, '4209', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420902', '孝南区', '孝南区', '孝南区', 3, '420902', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420921', '孝昌县', '孝昌县', '孝昌县', 3, '420921', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420922', '大悟县', '大悟县', '大悟县', 3, '420922', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420923', '云梦县', '云梦县', '云梦县', 3, '420923', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420981', '应城市', '应城市', '应城市', 3, '420981', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420982', '安陆市', '安陆市', '安陆市', 3, '420982', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('420984', '汉川市', '汉川市', '汉川市', 3, '420984', '4209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4210', '荆州市', '荆州市', '荆州市', 2, '4210', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421002', '沙市区', '沙市区', '沙市区', 3, '421002', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421003', '荆州区', '荆州区', '荆州区', 3, '421003', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421022', '公安县', '公安县', '公安县', 3, '421022', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421023', '监利县', '监利县', '监利县', 3, '421023', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421024', '江陵县', '江陵县', '江陵县', 3, '421024', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421081', '石首市', '石首市', '石首市', 3, '421081', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421083', '洪湖市', '洪湖市', '洪湖市', 3, '421083', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421087', '松滋市', '松滋市', '松滋市', 3, '421087', '4210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4211', '黄冈市', '黄冈市', '黄冈市', 2, '4211', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421102', '黄州区', '黄州区', '黄州区', 3, '421102', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421121', '团风县', '团风县', '团风县', 3, '421121', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421122', '红安县民政局', '红安县民政局', '红安县民政局', 3, '421122', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421123', '黄冈市罗田县', '黄冈市罗田县', '黄冈市罗田县', 3, '421123', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421124', '英山县', '英山县', '英山县', 3, '421124', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421125', '浠水县', '浠水县', '浠水县', 3, '421125', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421126', '黄冈市蕲春县', '黄冈市蕲春县', '黄冈市蕲春县', 3, '421126', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421127', '黄梅县', '黄梅县', '黄梅县', 3, '421127', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421181', '麻城市', '麻城市', '麻城市', 3, '421181', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421182', '武穴市', '武穴市', '武穴市', 3, '421182', '4211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4212', '咸宁市', '咸宁市', '咸宁市', 2, '4212', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421202', '咸宁市咸安区民政局', '咸宁市咸安区民政局', '咸宁市咸安区民政局', 3, '421202', '4212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421221', '嘉鱼县', '嘉鱼县', '嘉鱼县', 3, '421221', '4212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421222', '通城县', '通城县', '通城县', 3, '421222', '4212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421223', '崇阳县', '崇阳县', '崇阳县', 3, '421223', '4212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421224', '通山县', '通山县', '通山县', 3, '421224', '4212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421281', '赤壁市', '赤壁市', '赤壁市', 3, '421281', '4212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4213', '随州市', '随州市', '随州市', 2, '4213', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421302', '曾都区', '曾都区', '曾都区', 3, '421302', '4213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('421381', '广水市', '广水市', '广水市', 3, '421381', '4213', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4228', '恩施土家族苗族自治州', '恩施土家族苗族自治州', '恩施土家族苗族自治州', 2, '4228', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422801', '恩施市', '恩施市', '恩施市', 3, '422801', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422802', '利川市', '利川市', '利川市', 3, '422802', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422822', '建始县', '建始县', '建始县', 3, '422822', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422823', '巴东县', '巴东县', '巴东县', 3, '422823', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422825', '宣恩县', '宣恩县', '宣恩县', 3, '422825', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422826', '咸丰县', '咸丰县', '咸丰县', 3, '422826', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422827', '来凤县', '来凤县', '来凤县', 3, '422827', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('422828', '鹤峰县', '鹤峰县', '鹤峰县', 3, '422828', '4228', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4290', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '4290', '42', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('429004', '仙桃市', '仙桃市', '仙桃市', 3, '429004', '4290', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('429005', '潜江市', '潜江市', '潜江市', 3, '429005', '4290', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('429006', '天门市', '天门市', '天门市', 3, '429006', '4290', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('429021', '神农架林区', '神农架林区', '神农架林区', 3, '429021', '4290', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('43', '湖南省', '湖南省', '湖南省', 1, '43', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4301', '长沙市', '长沙市', '长沙市', 2, '4301', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430102', '芙蓉区', '芙蓉区', '芙蓉区', 3, '430102', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430103', '天心区', '天心区', '天心区', 3, '430103', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430104', '岳麓区', '岳麓区', '岳麓区', 3, '430104', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430105', '开福区', '开福区', '开福区', 3, '430105', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430111', '雨花区', '雨花区', '雨花区', 3, '430111', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430121', '长沙县', '长沙县', '长沙县', 3, '430121', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430122', '望城县', '望城县', '望城县', 3, '430122', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430124', '宁乡县', '宁乡县', '宁乡县', 3, '430124', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430181', '浏阳市', '浏阳市', '浏阳市', 3, '430181', '4301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4302', '株洲市', '株洲市', '株洲市', 2, '4302', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430202', '荷塘区', '荷塘区', '荷塘区', 3, '430202', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430203', '芦淞区民政局', '芦淞区民政局', '芦淞区民政局', 3, '430203', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430204', '石峰区', '石峰区', '石峰区', 3, '430204', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430211', '天元区', '天元区', '天元区', 3, '430211', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430221', '株洲县', '株洲县', '株洲县', 3, '430221', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430223', '攸县', '攸县', '攸县', 3, '430223', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430224', '茶陵县', '茶陵县', '茶陵县', 3, '430224', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430225', '炎陵县', '炎陵县', '炎陵县', 3, '430225', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430281', '醴陵市', '醴陵市', '醴陵市', 3, '430281', '4302', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4303', '湘潭市', '湘潭市', '湘潭市', 2, '4303', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430302', '雨湖区', '雨湖区', '雨湖区', 3, '430302', '4303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430304', '岳塘区', '岳塘区', '岳塘区', 3, '430304', '4303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430305', '高新区', '高新区', '高新区', 3, '430305', '4303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430321', '湘潭县', '湘潭县', '湘潭县', 3, '430321', '4303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430381', '湘乡市', '湘乡市', '湘乡市', 3, '430381', '4303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430382', '韶山市', '韶山市', '韶山市', 3, '430382', '4303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4304', '衡阳市', '衡阳市', '衡阳市', 2, '4304', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430405', '珠晖区', '珠晖区', '珠晖区', 3, '430405', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430406', '雁峰区', '雁峰区', '雁峰区', 3, '430406', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430407', '石鼓区', '石鼓区', '石鼓区', 3, '430407', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430408', '蒸湘区', '蒸湘区', '蒸湘区', 3, '430408', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430412', '南岳区', '南岳区', '南岳区', 3, '430412', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430421', '衡阳县', '衡阳县', '衡阳县', 3, '430421', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430422', '衡南县', '衡南县', '衡南县', 3, '430422', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430423', '衡山县', '衡山县', '衡山县', 3, '430423', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430424', '衡东县', '衡东县', '衡东县', 3, '430424', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430426', '祁东县', '祁东县', '祁东县', 3, '430426', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430481', '耒阳市', '耒阳市', '耒阳市', 3, '430481', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430482', '常宁市', '常宁市', '常宁市', 3, '430482', '4304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4305', '邵阳市', '邵阳市', '邵阳市', 2, '4305', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430502', '双清区', '双清区', '双清区', 3, '430502', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430503', '大祥区', '大祥区', '大祥区', 3, '430503', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430511', '北塔区', '北塔区', '北塔区', 3, '430511', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430521', '邵东县', '邵东县', '邵东县', 3, '430521', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430522', '新邵县', '新邵县', '新邵县', 3, '430522', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430523', '邵阳县民政局', '邵阳县民政局', '邵阳县民政局', 3, '430523', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430524', '隆回县', '隆回县', '隆回县', 3, '430524', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430525', '洞口县', '洞口县', '洞口县', 3, '430525', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430527', '绥宁县', '绥宁县', '绥宁县', 3, '430527', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430528', '新宁县民政局', '新宁县民政局', '新宁县民政局', 3, '430528', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430529', '城步苗族自治县', '城步苗族自治县', '城步苗族自治县', 3, '430529', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430581', '武冈市', '武冈市', '武冈市', 3, '430581', '4305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4306', '岳阳市', '岳阳市', '岳阳市', 2, '4306', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430602', '岳阳楼区', '岳阳楼区', '岳阳楼区', 3, '430602', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430603', '云溪区', '云溪区', '云溪区', 3, '430603', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430604', '屈原管理区', '屈原管理区', '屈原管理区', 3, '430604', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430605', '岳阳经济开发区', '岳阳经济开发区', '岳阳经济开发区', 3, '430605', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430606', '南湖风景区', '南湖风景区', '南湖风景区', 3, '430606', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430611', '君山区', '君山区', '君山区', 3, '430611', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430621', '岳阳县', '岳阳县', '岳阳县', 3, '430621', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430623', '华容县', '华容县', '华容县', 3, '430623', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430624', '湘阴县', '湘阴县', '湘阴县', 3, '430624', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430626', '平江县', '平江县', '平江县', 3, '430626', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430681', '汩罗市', '汩罗市', '汩罗市', 3, '430681', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430682', '临湘市', '临湘市', '临湘市', 3, '430682', '4306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4307', '常德市', '常德市', '常德市', 2, '4307', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430702', '武陵区', '武陵区', '武陵区', 3, '430702', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430703', '鼎城区', '鼎城区', '鼎城区', 3, '430703', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430721', '安乡县', '安乡县', '安乡县', 3, '430721', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430722', '汉寿县', '汉寿县', '汉寿县', 3, '430722', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430723', '澧县', '澧县', '澧县', 3, '430723', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430724', '临澧县', '临澧县', '临澧县', 3, '430724', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430725', '桃源县', '桃源县', '桃源县', 3, '430725', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430726', '石门县', '石门县', '石门县', 3, '430726', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430781', '津市市', '津市市', '津市市', 3, '430781', '4307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4308', '张家界市', '张家界市', '张家界市', 2, '4308', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430802', '永定区', '永定区', '永定区', 3, '430802', '4308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430811', '武陵源区', '武陵源区', '武陵源区', 3, '430811', '4308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430821', '慈利县', '慈利县', '慈利县', 3, '430821', '4308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430822', '桑植县', '桑植县', '桑植县', 3, '430822', '4308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4309', '益阳市', '益阳市', '益阳市', 2, '4309', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430902', '资阳区', '资阳区', '资阳区', 3, '430902', '4309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430903', '赫山区', '赫山区', '赫山区', 3, '430903', '4309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430921', '南县', '南县', '南县', 3, '430921', '4309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430922', '桃江县', '桃江县', '桃江县', 3, '430922', '4309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430923', '安化县', '安化县', '安化县', 3, '430923', '4309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('430981', '沅江市', '沅江市', '沅江市', 3, '430981', '4309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4310', '郴州市', '郴州市', '郴州市', 2, '4310', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431002', '北湖区', '北湖区', '北湖区', 3, '431002', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431003', '苏仙区', '苏仙区', '苏仙区', 3, '431003', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431021', '桂阳县', '桂阳县', '桂阳县', 3, '431021', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431022', '宜章县', '宜章县', '宜章县', 3, '431022', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431023', '永兴县', '永兴县', '永兴县', 3, '431023', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431024', '嘉禾县', '嘉禾县', '嘉禾县', 3, '431024', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431025', '临武县', '临武县', '临武县', 3, '431025', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431026', '汝城县', '汝城县', '汝城县', 3, '431026', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431027', '桂东县', '桂东县', '桂东县', 3, '431027', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431028', '安仁县', '安仁县', '安仁县', 3, '431028', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431081', '资兴市', '资兴市', '资兴市', 3, '431081', '4310', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4311', '永州市', '永州市', '永州市', 2, '4311', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431102', '零陵区', '零陵区', '零陵区', 3, '431102', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431103', '冷水滩区', '冷水滩区', '冷水滩区', 3, '431103', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431121', '祁阳县', '祁阳县', '祁阳县', 3, '431121', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431122', '东安县', '东安县', '东安县', 3, '431122', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431123', '双牌县', '双牌县', '双牌县', 3, '431123', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431124', '道县', '道县', '道县', 3, '431124', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431125', '江永县', '江永县', '江永县', 3, '431125', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431126', '宁远县', '宁远县', '宁远县', 3, '431126', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431127', '蓝山县', '蓝山县', '蓝山县', 3, '431127', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431128', '新田县', '新田县', '新田县', 3, '431128', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431129', '江华瑶族自治县', '江华瑶族自治县', '江华瑶族自治县', 3, '431129', '4311', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4312', '怀化市', '怀化市', '怀化市', 2, '4312', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431202', '鹤城区', '鹤城区', '鹤城区', 3, '431202', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431221', '中方县', '中方县', '中方县', 3, '431221', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431222', '沅陵县', '沅陵县', '沅陵县', 3, '431222', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431223', '辰溪县', '辰溪县', '辰溪县', 3, '431223', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431224', '溆浦县', '溆浦县', '溆浦县', 3, '431224', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431225', '会同县', '会同县', '会同县', 3, '431225', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431226', '麻阳苗族自治县', '麻阳苗族自治县', '麻阳苗族自治县', 3, '431226', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431227', '新晃侗族自治县', '新晃侗族自治县', '新晃侗族自治县', 3, '431227', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431228', '芷江侗族自治县', '芷江侗族自治县', '芷江侗族自治县', 3, '431228', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431229', '靖州苗族侗族县', '靖州苗族侗族县', '靖州苗族侗族县', 3, '431229', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431230', '通道侗族自治县', '通道侗族自治县', '通道侗族自治县', 3, '431230', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431281', '洪江市', '洪江市', '洪江市', 3, '431281', '4312', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4313', '娄底市', '娄底市', '娄底市', 2, '4313', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431302', '娄星区', '娄星区', '娄星区', 3, '431302', '4313', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431321', '双峰县', '双峰县', '双峰县', 3, '431321', '4313', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431322', '新化县', '新化县', '新化县', 3, '431322', '4313', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431381', '冷水江市', '冷水江市', '冷水江市', 3, '431381', '4313', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431382', '涟源市', '涟源市', '涟源市', 3, '431382', '4313', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('431383', '市经济技术开发区', '市经济技术开发区', '市经济技术开发区', 3, '431383', '4313', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4331', '湘西土家族苗族自治州', '湘西土家族苗族自治州', '湘西土家族苗族自治州', 2, '4331', '43', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433101', '吉首市', '吉首市', '吉首市', 3, '433101', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433122', '泸溪县', '泸溪县', '泸溪县', 3, '433122', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433123', '凤凰县', '凤凰县', '凤凰县', 3, '433123', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433124', '花垣县', '花垣县', '花垣县', 3, '433124', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433125', '保靖县', '保靖县', '保靖县', 3, '433125', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433126', '古丈县', '古丈县', '古丈县', 3, '433126', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433127', '永顺县', '永顺县', '永顺县', 3, '433127', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('433130', '龙山县', '龙山县', '龙山县', 3, '433130', '4331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('44', '广东省', '广东省', '广东省', 1, '44', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4401', '广州市', '广州市', '广州市', 2, '4401', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440103', '荔湾区', '荔湾区', '荔湾区', 3, '440103', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440104', '越秀区', '越秀区', '越秀区', 3, '440104', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440105', '海珠区', '海珠区', '海珠区', 3, '440105', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440106', '天河区', '天河区', '天河区', 3, '440106', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440111', '白云区', '白云区', '白云区', 3, '440111', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440112', '黄埔区', '黄埔区', '黄埔区', 3, '440112', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440113', '番禺区', '番禺区', '番禺区', 3, '440113', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440114', '花都区', '花都区', '花都区', 3, '440114', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440115', '南沙区', '南沙区', '南沙区', 3, '440115', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440116', '萝岗区', '萝岗区', '萝岗区', 3, '440116', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440183', '增城市', '增城市', '增城市', 3, '440183', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440184', '从化市', '从化市', '从化市', 3, '440184', '4401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4402', '韶关市', '韶关市', '韶关市', 2, '4402', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440203', '武江区', '武江区', '武江区', 3, '440203', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440204', '浈江区', '浈江区', '浈江区', 3, '440204', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440205', '曲江区', '曲江区', '曲江区', 3, '440205', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440222', '始兴县', '始兴县', '始兴县', 3, '440222', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440224', '仁化县', '仁化县', '仁化县', 3, '440224', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440229', '翁源县', '翁源县', '翁源县', 3, '440229', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440232', '乳源瑶族自治县', '乳源瑶族自治县', '乳源瑶族自治县', 3, '440232', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440233', '新丰县', '新丰县', '新丰县', 3, '440233', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440281', '乐昌市', '乐昌市', '乐昌市', 3, '440281', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440282', '南雄市', '南雄市', '南雄市', 3, '440282', '4402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4403', '深圳市', '深圳市', '深圳市', 2, '4403', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440303', '罗湖区', '罗湖区', '罗湖区', 3, '440303', '4403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440304', '福田区', '福田区', '福田区', 3, '440304', '4403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440305', '南山区', '南山区', '南山区', 3, '440305', '4403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440306', '宝安区', '宝安区', '宝安区', 3, '440306', '4403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440307', '龙岗区', '龙岗区', '龙岗区', 3, '440307', '4403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440308', '盐田区', '盐田区', '盐田区', 3, '440308', '4403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4404', '珠海市', '珠海市', '珠海市', 2, '4404', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440402', '香洲区', '香洲区', '香洲区', 3, '440402', '4404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440403', '斗门区', '斗门区', '斗门区', 3, '440403', '4404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440404', '金湾区', '金湾区', '金湾区', 3, '440404', '4404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4405', '汕头市', '汕头市', '汕头市', 2, '4405', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440502', '濠江区', '濠江区', '濠江区', 3, '440502', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440503', '龙湖区', '龙湖区', '龙湖区', 3, '440503', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440506', '澄海区', '澄海区', '澄海区', 3, '440506', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440511', '金平区', '金平区', '金平区', 3, '440511', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440513', '潮阳区', '潮阳区', '潮阳区', 3, '440513', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440514', '潮南区', '潮南区', '潮南区', 3, '440514', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440515', '澄海区', '澄海区', '澄海区', 3, '440515', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440523', '南澳县', '南澳县', '南澳县', 3, '440523', '4405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4406', '佛山市', '佛山市', '佛山市', 2, '4406', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440602', '禅城区', '禅城区', '禅城区', 3, '440602', '4406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440604', '南海区', '南海区', '南海区', 3, '440604', '4406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440605', '三水区', '三水区', '三水区', 3, '440605', '4406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440606', '高明区', '高明区', '高明区', 3, '440606', '4406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440607', '顺德区', '顺德区', '顺德区', 3, '440607', '4406', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4407', '江门市', '江门市', '江门市', 2, '4407', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440703', '蓬江区', '蓬江区', '蓬江区', 3, '440703', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440704', '江海区', '江海区', '江海区', 3, '440704', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440705', '新会市', '新会市', '新会市', 3, '440705', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440781', '台山市', '台山市', '台山市', 3, '440781', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440783', '开平市', '开平市', '开平市', 3, '440783', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440784', '鹤山市', '鹤山市', '鹤山市', 3, '440784', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440785', '恩平市', '恩平市', '恩平市', 3, '440785', '4407', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4408', '湛江市', '湛江市', '湛江市', 2, '4408', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440802', '赤坎区', '赤坎区', '赤坎区', 3, '440802', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440803', '霞山区', '霞山区', '霞山区', 3, '440803', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440804', '坡头区', '坡头区', '坡头区', 3, '440804', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440811', '麻章区', '麻章区', '麻章区', 3, '440811', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440823', '遂溪县', '遂溪县', '遂溪县', 3, '440823', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440825', '徐闻县', '徐闻县', '徐闻县', 3, '440825', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440881', '廉江市', '廉江市', '廉江市', 3, '440881', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440882', '雷州市', '雷州市', '雷州市', 3, '440882', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440883', '吴川市', '吴川市', '吴川市', 3, '440883', '4408', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4409', '茂名市', '茂名市', '茂名市', 2, '4409', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440902', '茂南区', '茂南区', '茂南区', 3, '440902', '4409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440903', '茂港区', '茂港区', '茂港区', 3, '440903', '4409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440923', '电白县', '电白县', '电白县', 3, '440923', '4409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440981', '高州市', '高州市', '高州市', 3, '440981', '4409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440982', '化州市', '化州市', '化州市', 3, '440982', '4409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('440983', '信宜市', '信宜市', '信宜市', 3, '440983', '4409', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4412', '肇庆市', '肇庆市', '肇庆市', 2, '4412', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441202', '端州区', '端州区', '端州区', 3, '441202', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441203', '鼎湖区', '鼎湖区', '鼎湖区', 3, '441203', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441223', '广宁县', '广宁县', '广宁县', 3, '441223', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441224', '怀集县', '怀集县', '怀集县', 3, '441224', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441225', '封开县', '封开县', '封开县', 3, '441225', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441226', '德庆县', '德庆县', '德庆县', 3, '441226', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441283', '高要市', '高要市', '高要市', 3, '441283', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441284', '四会市', '四会市', '四会市', 3, '441284', '4412', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4413', '惠州市', '惠州市', '惠州市', 2, '4413', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441302', '惠城区', '惠城区', '惠城区', 3, '441302', '4413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441303', '惠阳区', '惠阳区', '惠阳区', 3, '441303', '4413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441322', '博罗县', '博罗县', '博罗县', 3, '441322', '4413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441323', '惠东县', '惠东县', '惠东县', 3, '441323', '4413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441324', '龙门县', '龙门县', '龙门县', 3, '441324', '4413', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4414', '梅州市', '梅州市', '梅州市', 2, '4414', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441402', '梅江区', '梅江区', '梅江区', 3, '441402', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441421', '梅县', '梅县', '梅县', 3, '441421', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441422', '大埔县', '大埔县', '大埔县', 3, '441422', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441423', '丰顺县', '丰顺县', '丰顺县', 3, '441423', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441424', '五华县民政局', '五华县民政局', '五华县民政局', 3, '441424', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441426', '平远县', '平远县', '平远县', 3, '441426', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441427', '蕉岭县', '蕉岭县', '蕉岭县', 3, '441427', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441481', '兴宁市', '兴宁市', '兴宁市', 3, '441481', '4414', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4415', '汕尾市', '汕尾市', '汕尾市', 2, '4415', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441502', '城区', '城区', '城区', 3, '441502', '4415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441521', '海丰县', '海丰县', '海丰县', 3, '441521', '4415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441523', '陆河县', '陆河县', '陆河县', 3, '441523', '4415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441581', '陆丰市', '陆丰市', '陆丰市', 3, '441581', '4415', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4416', '河源市', '河源市', '河源市', 2, '4416', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441602', '源城', '源城', '源城', 3, '441602', '4416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441621', '紫金县', '紫金县', '紫金县', 3, '441621', '4416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441622', '龙川县', '龙川县', '龙川县', 3, '441622', '4416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441623', '连平县', '连平县', '连平县', 3, '441623', '4416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441624', '和平县', '和平县', '和平县', 3, '441624', '4416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441625', '东源县', '东源县', '东源县', 3, '441625', '4416', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4417', '阳江市', '阳江市', '阳江市', 2, '4417', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441702', '江城区', '江城区', '江城区', 3, '441702', '4417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441721', '阳西县', '阳西县', '阳西县', 3, '441721', '4417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441723', '阳东县', '阳东县', '阳东县', 3, '441723', '4417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441781', '阳春市', '阳春市', '阳春市', 3, '441781', '4417', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4418', '清远市', '清远市', '清远市', 2, '4418', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441802', '清城区', '清城区', '清城区', 3, '441802', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441821', '佛冈县', '佛冈县', '佛冈县', 3, '441821', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441823', '阳山县', '阳山县', '阳山县', 3, '441823', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441825', '连山壮族瑶族自治县', '连山壮族瑶族自治县', '连山壮族瑶族自治县', 3, '441825', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441826', '连南瑶族自治县', '连南瑶族自治县', '连南瑶族自治县', 3, '441826', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441827', '清新县', '清新县', '清新县', 3, '441827', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441881', '英德市', '英德市', '英德市', 3, '441881', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('441882', '连州市', '连州市', '连州市', 3, '441882', '4418', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4419', '东莞市', '东莞市', '东莞市', 2, '4419', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4420', '中山市', '中山市', '中山市', 2, '4420', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4451', '潮州市', '潮州市', '潮州市', 2, '4451', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445102', '湘桥区', '湘桥区', '湘桥区', 3, '445102', '4451', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445121', '潮安县', '潮安县', '潮安县', 3, '445121', '4451', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445122', '饶平县', '饶平县', '饶平县', 3, '445122', '4451', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4452', '揭阳市', '揭阳市', '揭阳市', 2, '4452', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445202', '榕城区', '榕城区', '榕城区', 3, '445202', '4452', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445221', '揭东县', '揭东县', '揭东县', 3, '445221', '4452', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445222', '揭西县', '揭西县', '揭西县', 3, '445222', '4452', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445224', '惠来县', '惠来县', '惠来县', 3, '445224', '4452', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445281', '普宁市', '普宁市', '普宁市', 3, '445281', '4452', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4453', '云浮市', '云浮市', '云浮市', 2, '4453', '44', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445302', '云城区', '云城区', '云城区', 3, '445302', '4453', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445321', '新兴县', '新兴县', '新兴县', 3, '445321', '4453', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445322', '郁南县', '郁南县', '郁南县', 3, '445322', '4453', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445323', '云安县', '云安县', '云安县', 3, '445323', '4453', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('445381', '罗定市', '罗定市', '罗定市', 3, '445381', '4453', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('45', '广西壮族自治区', '广西壮族自治区', '广西壮族自治区', 1, '45', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4501', '南宁市', '南宁市', '南宁市', 2, '4501', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450102', '兴宁区', '兴宁区', '兴宁区', 3, '450102', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450103', '青秀区', '青秀区', '青秀区', 3, '450103', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450105', '江南区', '江南区', '江南区', 3, '450105', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450107', '西乡塘区', '西乡塘区', '西乡塘区', 3, '450107', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450108', '良庆区', '良庆区', '良庆区', 3, '450108', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450109', '邕宁区', '邕宁区', '邕宁区', 3, '450109', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450122', '武鸣县', '武鸣县', '武鸣县', 3, '450122', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450123', '隆安县', '隆安县', '隆安县', 3, '450123', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450124', '马山县', '马山县', '马山县', 3, '450124', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450125', '上林县', '上林县', '上林县', 3, '450125', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450126', '宾阳县', '宾阳县', '宾阳县', 3, '450126', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450127', '横县', '横县', '横县', 3, '450127', '4501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4502', '柳州市', '柳州市', '柳州市', 2, '4502', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450202', '城中区', '城中区', '城中区', 3, '450202', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450203', '鱼峰区', '鱼峰区', '鱼峰区', 3, '450203', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450204', '柳南区', '柳南区', '柳南区', 3, '450204', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450205', '柳北区', '柳北区', '柳北区', 3, '450205', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450221', '柳江县', '柳江县', '柳江县', 3, '450221', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450222', '柳城县', '柳城县', '柳城县', 3, '450222', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450223', '鹿寨县', '鹿寨县', '鹿寨县', 3, '450223', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450224', '融安县', '融安县', '融安县', 3, '450224', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450225', '融水苗族自治县', '融水苗族自治县', '融水苗族自治县', 3, '450225', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450226', '三江侗族自治县', '三江侗族自治县', '三江侗族自治县', 3, '450226', '4502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4503', '桂林市', '桂林市', '桂林市', 2, '4503', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450302', '秀峰区', '秀峰区', '秀峰区', 3, '450302', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450303', '叠彩区', '叠彩区', '叠彩区', 3, '450303', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450304', '象山区', '象山区', '象山区', 3, '450304', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450305', '七星区', '七星区', '七星区', 3, '450305', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450311', '雁山区', '雁山区', '雁山区', 3, '450311', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450321', '阳朔县', '阳朔县', '阳朔县', 3, '450321', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450322', '临桂县', '临桂县', '临桂县', 3, '450322', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450323', '灵川县', '灵川县', '灵川县', 3, '450323', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450324', '全州县', '全州县', '全州县', 3, '450324', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450325', '兴安县', '兴安县', '兴安县', 3, '450325', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450326', '永福县', '永福县', '永福县', 3, '450326', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450327', '灌阳县', '灌阳县', '灌阳县', 3, '450327', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450328', '龙胜各族自治县', '龙胜各族自治县', '龙胜各族自治县', 3, '450328', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450329', '资源县', '资源县', '资源县', 3, '450329', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450330', '平乐县', '平乐县', '平乐县', 3, '450330', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450331', '荔浦县', '荔浦县', '荔浦县', 3, '450331', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450332', '恭城瑶族自治县', '恭城瑶族自治县', '恭城瑶族自治县', 3, '450332', '4503', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4504', '梧州市', '梧州市', '梧州市', 2, '4504', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450403', '万秀区', '万秀区', '万秀区', 3, '450403', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450404', '蝶山区', '蝶山区', '蝶山区', 3, '450404', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450405', '长洲区', '长洲区', '长洲区', 3, '450405', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450421', '苍梧县', '苍梧县', '苍梧县', 3, '450421', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450422', '藤县', '藤县', '藤县', 3, '450422', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450423', '蒙山县', '蒙山县', '蒙山县', 3, '450423', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450481', '岑溪市', '岑溪市', '岑溪市', 3, '450481', '4504', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4505', '北海市', '北海市', '北海市', 2, '4505', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450502', '海城区', '海城区', '海城区', 3, '450502', '4505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450503', '银海区', '银海区', '银海区', 3, '450503', '4505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450512', '铁山港区', '铁山港区', '铁山港区', 3, '450512', '4505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450521', '合浦县', '合浦县', '合浦县', 3, '450521', '4505', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4506', '防城港市', '防城港市', '防城港市', 2, '4506', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450602', '港口区', '港口区', '港口区', 3, '450602', '4506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450603', '防城区', '防城区', '防城区', 3, '450603', '4506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450621', '上思县', '上思县', '上思县', 3, '450621', '4506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450681', '东兴市', '东兴市', '东兴市', 3, '450681', '4506', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4507', '钦州市', '钦州市', '钦州市', 2, '4507', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450702', '钦南区', '钦南区', '钦南区', 3, '450702', '4507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450703', '钦北区', '钦北区', '钦北区', 3, '450703', '4507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450721', '灵山县', '灵山县', '灵山县', 3, '450721', '4507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450722', '浦北县', '浦北县', '浦北县', 3, '450722', '4507', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4508', '贵港市', '贵港市', '贵港市', 2, '4508', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450802', '港北区', '港北区', '港北区', 3, '450802', '4508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450803', '港南区', '港南区', '港南区', 3, '450803', '4508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450804', '覃塘区', '覃塘区', '覃塘区', 3, '450804', '4508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450821', '平南县', '平南县', '平南县', 3, '450821', '4508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450881', '桂平市', '桂平市', '桂平市', 3, '450881', '4508', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4509', '玉林市', '玉林市', '玉林市', 2, '4509', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450902', '玉州区', '玉州区', '玉州区', 3, '450902', '4509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450921', '容县', '容县', '容县', 3, '450921', '4509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450922', '陆川县', '陆川县', '陆川县', 3, '450922', '4509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450923', '博白县', '博白县', '博白县', 3, '450923', '4509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450924', '兴业县', '兴业县', '兴业县', 3, '450924', '4509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('450981', '北流市', '北流市', '北流市', 3, '450981', '4509', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4510', '百色市', '百色市', '百色市', 2, '4510', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451002', '右江区', '右江区', '右江区', 3, '451002', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451021', '田阳县', '田阳县', '田阳县', 3, '451021', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451022', '田东县', '田东县', '田东县', 3, '451022', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451023', '平果县', '平果县', '平果县', 3, '451023', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451024', '德保县', '德保县', '德保县', 3, '451024', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451025', '靖西县', '靖西县', '靖西县', 3, '451025', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451026', '那坡县', '那坡县', '那坡县', 3, '451026', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451027', '凌云县', '凌云县', '凌云县', 3, '451027', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451028', '乐业县', '乐业县', '乐业县', 3, '451028', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451029', '田林县', '田林县', '田林县', 3, '451029', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451030', '西林县', '西林县', '西林县', 3, '451030', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451031', '隆林各族自治县', '隆林各族自治县', '隆林各族自治县', 3, '451031', '4510', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4511', '贺州市', '贺州市', '贺州市', 2, '4511', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451102', '八步区', '八步区', '八步区', 3, '451102', '4511', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451121', '昭平县', '昭平县', '昭平县', 3, '451121', '4511', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451122', '钟山县', '钟山县', '钟山县', 3, '451122', '4511', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451123', '富川瑶族自治县', '富川瑶族自治县', '富川瑶族自治县', 3, '451123', '4511', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4512', '河池市', '河池市', '河池市', 2, '4512', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451202', '金城江区', '金城江区', '金城江区', 3, '451202', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451221', '南丹县', '南丹县', '南丹县', 3, '451221', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451222', '天峨县', '天峨县', '天峨县', 3, '451222', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451223', '凤山县', '凤山县', '凤山县', 3, '451223', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451224', '东兰县', '东兰县', '东兰县', 3, '451224', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451225', '罗城仫佬族自治县', '罗城仫佬族自治县', '罗城仫佬族自治县', 3, '451225', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451226', '环江毛南族自治县', '环江毛南族自治县', '环江毛南族自治县', 3, '451226', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451227', '巴马瑶族自治县', '巴马瑶族自治县', '巴马瑶族自治县', 3, '451227', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451228', '都安瑶族自治县', '都安瑶族自治县', '都安瑶族自治县', 3, '451228', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451229', '大化瑶族自治县', '大化瑶族自治县', '大化瑶族自治县', 3, '451229', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451281', '宜州市', '宜州市', '宜州市', 3, '451281', '4512', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4513', '来宾市', '来宾市', '来宾市', 2, '4513', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451302', '兴宾区', '兴宾区', '兴宾区', 3, '451302', '4513', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451321', '忻城县', '忻城县', '忻城县', 3, '451321', '4513', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451322', '象州县', '象州县', '象州县', 3, '451322', '4513', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451323', '武宣县', '武宣县', '武宣县', 3, '451323', '4513', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451324', '金秀瑶族自治县', '金秀瑶族自治县', '金秀瑶族自治县', 3, '451324', '4513', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451381', '合山市', '合山市', '合山市', 3, '451381', '4513', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4514', '崇左市', '崇左市', '崇左市', 2, '4514', '45', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451402', '江州区', '江州区', '江州区', 3, '451402', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451421', '扶绥县', '扶绥县', '扶绥县', 3, '451421', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451422', '宁明县', '宁明县', '宁明县', 3, '451422', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451423', '龙州县', '龙州县', '龙州县', 3, '451423', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451424', '大新县', '大新县', '大新县', 3, '451424', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451425', '天等县', '天等县', '天等县', 3, '451425', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('451481', '凭祥市', '凭祥市', '凭祥市', 3, '451481', '4514', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('46', '海南省', '海南省', '海南省', 1, '46', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4601', '海口市', '海口市', '海口市', 2, '4601', '46', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('460101', '市轄区', '市轄区', '市轄区', 3, '460101', '4601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('460105', '秀英区', '秀英区', '秀英区', 3, '460105', '4601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('460106', '龙华区', '龙华区', '龙华区', 3, '460106', '4601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('460107', '琼山区', '琼山区', '琼山区', 3, '460107', '4601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('460108', '美兰区', '美兰区', '美兰区', 3, '460108', '4601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4602', '三亚市', '三亚市', '三亚市', 2, '4602', '46', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('460201', '市辖区', '市辖区', '市辖区', 3, '460201', '4602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('4690', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '4690', '46', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469001', '五指山市', '五指山市', '五指山市', 3, '469001', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469002', '琼海市', '琼海市', '琼海市', 3, '469002', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469003', '儋州市', '儋州市', '儋州市', 3, '469003', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469005', '文昌市', '文昌市', '文昌市', 3, '469005', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469006', '万宁市', '万宁市', '万宁市', 3, '469006', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469007', '东方市', '东方市', '东方市', 3, '469007', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469025', '定安县', '定安县', '定安县', 3, '469025', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469026', '屯昌县', '屯昌县', '屯昌县', 3, '469026', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469027', '澄迈县', '澄迈县', '澄迈县', 3, '469027', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469028', '临高县', '临高县', '临高县', 3, '469028', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469030', '白沙黎族自治县', '白沙黎族自治县', '白沙黎族自治县', 3, '469030', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469031', '昌江黎族自治县', '昌江黎族自治县', '昌江黎族自治县', 3, '469031', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469033', '乐东黎族自治县', '乐东黎族自治县', '乐东黎族自治县', 3, '469033', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469034', '陵水黎族自治县', '陵水黎族自治县', '陵水黎族自治县', 3, '469034', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469035', '保亭黎族苗族自治县', '保亭黎族苗族自治县', '保亭黎族苗族自治县', 3, '469035', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469036', '琼中黎族苗族自治县', '琼中黎族苗族自治县', '琼中黎族苗族自治县', 3, '469036', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469037', '西沙群岛', '西沙群岛', '西沙群岛', 3, '469037', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469038', '南沙群岛', '南沙群岛', '南沙群岛', 3, '469038', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('469039', '中沙群岛的岛礁及其海域', '中沙群岛的岛礁及其海域', '中沙群岛的岛礁及其海域', 3, '469039', '4690', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('50', '重庆市', '重庆市', '重庆市', 1, '50', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5001', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '5001', '50', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500101', '万州区', '万州区', '万州区', 3, '500101', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500102', '涪陵区', '涪陵区', '涪陵区', 3, '500102', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500103', '渝中区', '渝中区', '渝中区', 3, '500103', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500104', '大渡口区', '大渡口区', '大渡口区', 3, '500104', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500105', '江北区', '江北区', '江北区', 3, '500105', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500106', '沙坪坝区', '沙坪坝区', '沙坪坝区', 3, '500106', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500107', '九龙坡区', '九龙坡区', '九龙坡区', 3, '500107', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500108', '南岸区', '南岸区', '南岸区', 3, '500108', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500109', '北碚区', '北碚区', '北碚区', 3, '500109', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500110', '万盛区', '万盛区', '万盛区', 3, '500110', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500111', '双桥区', '双桥区', '双桥区', 3, '500111', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500112', '渝北区', '渝北区', '渝北区', 3, '500112', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500113', '巴南区', '巴南区', '巴南区', 3, '500113', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500114', '黔江区', '黔江区', '黔江区', 3, '500114', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500115', '长寿区', '长寿区', '长寿区', 3, '500115', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500116', '高新区', '高新区', '高新区', 3, '500116', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500117', '经开区', '经开区', '经开区', 3, '500117', '5001', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5002', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '5002', '50', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500222', '綦江县', '綦江县', '綦江县', 3, '500222', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500223', '潼南县', '潼南县', '潼南县', 3, '500223', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500224', '铜梁县', '铜梁县', '铜梁县', 3, '500224', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500225', '大足县', '大足县', '大足县', 3, '500225', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500226', '荣昌县', '荣昌县', '荣昌县', 3, '500226', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500227', '璧山县', '璧山县', '璧山县', 3, '500227', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500228', '梁平县', '梁平县', '梁平县', 3, '500228', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500229', '城口县', '城口县', '城口县', 3, '500229', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500230', '丰都县', '丰都县', '丰都县', 3, '500230', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500231', '垫江县', '垫江县', '垫江县', 3, '500231', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500232', '武仑', '武仑', '武仑', 3, '500232', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500233', '忠县', '忠县', '忠县', 3, '500233', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500234', '开县', '开县', '开县', 3, '500234', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500235', '云阳县', '云阳县', '云阳县', 3, '500235', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500236', '奉节县', '奉节县', '奉节县', 3, '500236', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500237', '巫山县', '巫山县', '巫山县', 3, '500237', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500238', '巫溪县', '巫溪县', '巫溪县', 3, '500238', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500240', '石柱土家族自治县', '石柱土家族自治县', '石柱土家族自治县', 3, '500240', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500241', '秀山土家族苗族自治县', '秀山土家族苗族自治县', '秀山土家族苗族自治县', 3, '500241', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500242', '酉阳土家族自治县', '酉阳土家族自治县', '酉阳土家族自治县', 3, '500242', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500243', '彭水苗族土家族自治县', '彭水苗族土家族自治县', '彭水苗族土家族自治县', 3, '500243', '5002', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5003', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '5003', '50', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500381', '江津市', '江津市', '江津市', 3, '500381', '5003', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500382', '合川市', '合川市', '合川市', 3, '500382', '5003', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500383', '永川市', '永川市', '永川市', 3, '500383', '5003', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('500384', '南川市', '南川市', '南川市', 3, '500384', '5003', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('51', '四川省', '四川省', '四川省', 1, '51', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5101', '成都市', '成都市', '成都市', 2, '5101', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510104', '锦江区', '锦江区', '锦江区', 3, '510104', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510105', '青羊区', '青羊区', '青羊区', 3, '510105', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510106', '金牛区', '金牛区', '金牛区', 3, '510106', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510107', '武侯区', '武侯区', '武侯区', 3, '510107', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510108', '成华区', '成华区', '成华区', 3, '510108', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510112', '龙泉驿区', '龙泉驿区', '龙泉驿区', 3, '510112', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510113', '青白江区', '青白江区', '青白江区', 3, '510113', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510121', '金堂县', '金堂县', '金堂县', 3, '510121', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510122', '双流县', '双流县', '双流县', 3, '510122', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510123', '温江区', '温江区', '温江区', 3, '510123', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510124', '郫县', '郫县', '郫县', 3, '510124', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510125', '新都区', '新都区', '新都区', 3, '510125', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510129', '大邑县', '大邑县', '大邑县', 3, '510129', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510131', '蒲江县', '蒲江县', '蒲江县', 3, '510131', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510132', '新津县', '新津县', '新津县', 3, '510132', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510181', '都江堰市', '都江堰市', '都江堰市', 3, '510181', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510182', '彭州市', '彭州市', '彭州市', 3, '510182', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510183', '邛崃市', '邛崃市', '邛崃市', 3, '510183', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510184', '崇州市', '崇州市', '崇州市', 3, '510184', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510199', '高新区', '高新区', '高新区', 3, '510199', '5101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5103', '自贡市', '自贡市', '自贡市', 2, '5103', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510301', '高新区', '高新区', '高新区', 3, '510301', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510302', '自流井区', '自流井区', '自流井区', 3, '510302', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510303', '贡井区', '贡井区', '贡井区', 3, '510303', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510304', '大安区', '大安区', '大安区', 3, '510304', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510311', '沿滩区', '沿滩区', '沿滩区', 3, '510311', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510321', '荣县', '荣县', '荣县', 3, '510321', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510322', '富顺县', '富顺县', '富顺县', 3, '510322', '5103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5104', '攀枝花市', '攀枝花市', '攀枝花市', 2, '5104', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510402', '东区', '东区', '东区', 3, '510402', '5104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510403', '西区', '西区', '西区', 3, '510403', '5104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510411', '仁和区', '仁和区', '仁和区', 3, '510411', '5104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510421', '米易县', '米易县', '米易县', 3, '510421', '5104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510422', '盐边县', '盐边县', '盐边县', 3, '510422', '5104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5105', '泸州市', '泸州市', '泸州市', 2, '5105', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510502', '江阳区', '江阳区', '江阳区', 3, '510502', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510503', '纳溪区', '纳溪区', '纳溪区', 3, '510503', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510504', '龙马潭区', '龙马潭区', '龙马潭区', 3, '510504', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510521', '泸县', '泸县', '泸县', 3, '510521', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510522', '合江县', '合江县', '合江县', 3, '510522', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510524', '叙永县', '叙永县', '叙永县', 3, '510524', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510525', '古蔺县', '古蔺县', '古蔺县', 3, '510525', '5105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5106', '德阳市', '德阳市', '德阳市', 2, '5106', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510603', '旌阳区', '旌阳区', '旌阳区', 3, '510603', '5106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510623', '中江县', '中江县', '中江县', 3, '510623', '5106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510626', '罗江县', '罗江县', '罗江县', 3, '510626', '5106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510681', '广汉市', '广汉市', '广汉市', 3, '510681', '5106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510682', '什邡市', '什邡市', '什邡市', 3, '510682', '5106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510683', '绵竹市', '绵竹市', '绵竹市', 3, '510683', '5106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5107', '绵阳市', '绵阳市', '绵阳市', 2, '5107', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510703', '涪城区', '涪城区', '涪城区', 3, '510703', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510704', '游仙区', '游仙区', '游仙区', 3, '510704', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510722', '三台县', '三台县', '三台县', 3, '510722', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510723', '盐亭县', '盐亭县', '盐亭县', 3, '510723', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510724', '安县', '安县', '安县', 3, '510724', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510725', '梓潼县', '梓潼县', '梓潼县', 3, '510725', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510726', '北川羌族自治县', '北川羌族自治县', '北川羌族自治县', 3, '510726', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510727', '平武县', '平武县', '平武县', 3, '510727', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510781', '江油市', '江油市', '江油市', 3, '510781', '5107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5108', '广元市', '广元市', '广元市', 2, '5108', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510802', '市中区', '市中区', '市中区', 3, '510802', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510803', '广元经济开发区利州管委会', '广元经济开发区利州管委会', '广元经济开发区利州管委会', 3, '510803', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510811', '元坝区', '元坝区', '元坝区', 3, '510811', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510812', '朝天区', '朝天区', '朝天区', 3, '510812', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510821', '旺苍县民政局', '旺苍县民政局', '旺苍县民政局', 3, '510821', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510822', '青川县', '青川县', '青川县', 3, '510822', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510823', '剑阁县民政局', '剑阁县民政局', '剑阁县民政局', 3, '510823', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510824', '苍溪县', '苍溪县', '苍溪县', 3, '510824', '5108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5109', '遂宁市', '遂宁市', '遂宁市', 2, '5109', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510903', '船山区', '船山区', '船山区', 3, '510903', '5109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510904', '安居区', '安居区', '安居区', 3, '510904', '5109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510921', '蓬溪县', '蓬溪县', '蓬溪县', 3, '510921', '5109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510922', '射洪县', '射洪县', '射洪县', 3, '510922', '5109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('510923', '大英县', '大英县', '大英县', 3, '510923', '5109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5110', '内江市', '内江市', '内江市', 2, '5110', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511002', '市中区', '市中区', '市中区', 3, '511002', '5110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511011', '东兴区', '东兴区', '东兴区', 3, '511011', '5110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511024', '威远县', '威远县', '威远县', 3, '511024', '5110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511025', '资中县', '资中县', '资中县', 3, '511025', '5110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511028', '隆昌县', '隆昌县', '隆昌县', 3, '511028', '5110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5111', '乐山市', '乐山市', '乐山市', 2, '5111', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511102', '市中区', '市中区', '市中区', 3, '511102', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511111', '乐山市沙湾区', '乐山市沙湾区', '乐山市沙湾区', 3, '511111', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511112', '五通桥区', '五通桥区', '五通桥区', 3, '511112', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511113', '金口河区', '金口河区', '金口河区', 3, '511113', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511123', '犍为县', '犍为县', '犍为县', 3, '511123', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511124', '乐山市井研县', '乐山市井研县', '乐山市井研县', 3, '511124', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511126', '夹江县', '夹江县', '夹江县', 3, '511126', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511129', '沐川县', '沐川县', '沐川县', 3, '511129', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511132', '峨边彝族自治县', '峨边彝族自治县', '峨边彝族自治县', 3, '511132', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511133', '马边彝族自治县', '马边彝族自治县', '马边彝族自治县', 3, '511133', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511181', '峨眉山市', '峨眉山市', '峨眉山市', 3, '511181', '5111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5113', '南充市', '南充市', '南充市', 2, '5113', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511302', '顺庆区', '顺庆区', '顺庆区', 3, '511302', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511303', '高坪区', '高坪区', '高坪区', 3, '511303', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511304', '嘉陵区', '嘉陵区', '嘉陵区', 3, '511304', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511321', '南部县', '南部县', '南部县', 3, '511321', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511322', '营山县', '营山县', '营山县', 3, '511322', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511323', '蓬安县', '蓬安县', '蓬安县', 3, '511323', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511324', '仪陇县', '仪陇县', '仪陇县', 3, '511324', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511325', '西充县', '西充县', '西充县', 3, '511325', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511381', '阆中市', '阆中市', '阆中市', 3, '511381', '5113', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5114', '眉山市', '眉山市', '眉山市', 2, '5114', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511402', '东坡区', '东坡区', '东坡区', 3, '511402', '5114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511421', '仁寿县', '仁寿县', '仁寿县', 3, '511421', '5114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511422', '彭山县', '彭山县', '彭山县', 3, '511422', '5114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511423', '洪雅县', '洪雅县', '洪雅县', 3, '511423', '5114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511424', '丹棱县', '丹棱县', '丹棱县', 3, '511424', '5114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511425', '青神县', '青神县', '青神县', 3, '511425', '5114', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5115', '宜宾市', '宜宾市', '宜宾市', 2, '5115', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511502', '翠屏区', '翠屏区', '翠屏区', 3, '511502', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511521', '宜宾县', '宜宾县', '宜宾县', 3, '511521', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511522', '南溪县', '南溪县', '南溪县', 3, '511522', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511523', '江安县', '江安县', '江安县', 3, '511523', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511524', '长宁县', '长宁县', '长宁县', 3, '511524', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511525', '高县', '高县', '高县', 3, '511525', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511526', '珙县', '珙县', '珙县', 3, '511526', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511527', '筠连县', '筠连县', '筠连县', 3, '511527', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511528', '兴文县', '兴文县', '兴文县', 3, '511528', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511529', '屏山县', '屏山县', '屏山县', 3, '511529', '5115', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5116', '广安市', '广安市', '广安市', 2, '5116', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511602', '广安区', '广安区', '广安区', 3, '511602', '5116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511621', '岳池县', '岳池县', '岳池县', 3, '511621', '5116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511622', '武胜县', '武胜县', '武胜县', 3, '511622', '5116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511623', '邻水县', '邻水县', '邻水县', 3, '511623', '5116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511681', '华蓥市', '华蓥市', '华蓥市', 3, '511681', '5116', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5117', '达州市', '达州市', '达州市', 2, '5117', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511702', '通川区', '通川区', '通川区', 3, '511702', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511721', '达县', '达县', '达县', 3, '511721', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511722', '宣汉县', '宣汉县', '宣汉县', 3, '511722', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511723', '开江县', '开江县', '开江县', 3, '511723', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511724', '大竹县', '大竹县', '大竹县', 3, '511724', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511725', '渠县', '渠县', '渠县', 3, '511725', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511781', '万源市', '万源市', '万源市', 3, '511781', '5117', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5118', '雅安市', '雅安市', '雅安市', 2, '5118', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511802', '雨城区', '雨城区', '雨城区', 3, '511802', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511821', '名山县', '名山县', '名山县', 3, '511821', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511822', '荥经县', '荥经县', '荥经县', 3, '511822', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511823', '汉源县', '汉源县', '汉源县', 3, '511823', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511824', '石棉县', '石棉县', '石棉县', 3, '511824', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511825', '天全县', '天全县', '天全县', 3, '511825', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511826', '芦山县', '芦山县', '芦山县', 3, '511826', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511827', '宝兴县', '宝兴县', '宝兴县', 3, '511827', '5118', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5119', '巴中市', '巴中市', '巴中市', 2, '5119', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511902', '巴州区', '巴州区', '巴州区', 3, '511902', '5119', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511907', '巴中市经济技术开发区', '巴中市经济技术开发区', '巴中市经济技术开发区', 3, '511907', '5119', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511921', '通江县', '通江县', '通江县', 3, '511921', '5119', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511922', '南江县', '南江县', '南江县', 3, '511922', '5119', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('511923', '平昌县', '平昌县', '平昌县', 3, '511923', '5119', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5120', '资阳市', '资阳市', '资阳市', 2, '5120', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('512002', '雁江区', '雁江区', '雁江区', 3, '512002', '5120', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('512021', '安岳县', '安岳县', '安岳县', 3, '512021', '5120', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('512022', '乐至县', '乐至县', '乐至县', 3, '512022', '5120', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('512081', '简阳市', '简阳市', '简阳市', 3, '512081', '5120', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5132', '阿坝藏族羌族自治州', '阿坝藏族羌族自治州', '阿坝藏族羌族自治州', 2, '5132', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513221', '汶川县', '汶川县', '汶川县', 3, '513221', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513222', '理县', '理县', '理县', 3, '513222', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513223', '茂县', '茂县', '茂县', 3, '513223', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513224', '松潘县', '松潘县', '松潘县', 3, '513224', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513225', '九寨沟县', '九寨沟县', '九寨沟县', 3, '513225', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513226', '金川县', '金川县', '金川县', 3, '513226', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513227', '小金县', '小金县', '小金县', 3, '513227', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513228', '黑水县', '黑水县', '黑水县', 3, '513228', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513229', '马尔康县', '马尔康县', '马尔康县', 3, '513229', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513230', '壤塘县', '壤塘县', '壤塘县', 3, '513230', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513231', '阿坝县', '阿坝县', '阿坝县', 3, '513231', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513232', '若尔盖县', '若尔盖县', '若尔盖县', 3, '513232', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513233', '红原县', '红原县', '红原县', 3, '513233', '5132', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5133', '甘孜藏族自治州', '甘孜藏族自治州', '甘孜藏族自治州', 2, '5133', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513321', '康定县', '康定县', '康定县', 3, '513321', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513322', '泸定县', '泸定县', '泸定县', 3, '513322', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513323', '丹巴县', '丹巴县', '丹巴县', 3, '513323', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513324', '九龙县', '九龙县', '九龙县', 3, '513324', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513325', '雅江县', '雅江县', '雅江县', 3, '513325', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513326', '道孚县', '道孚县', '道孚县', 3, '513326', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513327', '炉霍县', '炉霍县', '炉霍县', 3, '513327', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513328', '甘孜县', '甘孜县', '甘孜县', 3, '513328', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513329', '新龙县', '新龙县', '新龙县', 3, '513329', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513330', '德格县', '德格县', '德格县', 3, '513330', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513331', '白玉县', '白玉县', '白玉县', 3, '513331', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513332', '石渠县', '石渠县', '石渠县', 3, '513332', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513333', '色达县', '色达县', '色达县', 3, '513333', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513334', '理塘县', '理塘县', '理塘县', 3, '513334', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513335', '巴塘县', '巴塘县', '巴塘县', 3, '513335', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513336', '乡城县', '乡城县', '乡城县', 3, '513336', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513337', '稻城县', '稻城县', '稻城县', 3, '513337', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513338', '得荣县', '得荣县', '得荣县', 3, '513338', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513339', '海螺沟景区管理局', '海螺沟景区管理局', '海螺沟景区管理局', 3, '513339', '5133', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5134', '凉山彝族自治州', '凉山彝族自治州', '凉山彝族自治州', 2, '5134', '51', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513401', '西昌市', '西昌市', '西昌市', 3, '513401', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513422', '木里藏族自治县', '木里藏族自治县', '木里藏族自治县', 3, '513422', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513423', '盐源县', '盐源县', '盐源县', 3, '513423', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513424', '德昌县', '德昌县', '德昌县', 3, '513424', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513425', '会理县', '会理县', '会理县', 3, '513425', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513426', '会东县', '会东县', '会东县', 3, '513426', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513427', '宁南县', '宁南县', '宁南县', 3, '513427', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513428', '普格县', '普格县', '普格县', 3, '513428', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513429', '布拖县', '布拖县', '布拖县', 3, '513429', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513430', '金阳县', '金阳县', '金阳县', 3, '513430', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513431', '昭觉县', '昭觉县', '昭觉县', 3, '513431', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513432', '喜德县', '喜德县', '喜德县', 3, '513432', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513433', '冕宁县', '冕宁县', '冕宁县', 3, '513433', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513434', '越西县', '越西县', '越西县', 3, '513434', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513435', '甘洛县', '甘洛县', '甘洛县', 3, '513435', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513436', '美姑县', '美姑县', '美姑县', 3, '513436', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('513437', '雷波县', '雷波县', '雷波县', 3, '513437', '5134', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('52', '贵州省', '贵州省', '贵州省', 1, '52', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5201', '贵阳市', '贵阳市', '贵阳市', 2, '5201', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520102', '南明区', '南明区', '南明区', 3, '520102', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520103', '云岩区', '云岩区', '云岩区', 3, '520103', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520111', '花溪区', '花溪区', '花溪区', 3, '520111', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520112', '乌当区', '乌当区', '乌当区', 3, '520112', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520113', '白云区', '白云区', '白云区', 3, '520113', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520114', '小河区', '小河区', '小河区', 3, '520114', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520121', '开阳县', '开阳县', '开阳县', 3, '520121', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520122', '息烽县', '息烽县', '息烽县', 3, '520122', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520123', '修文县', '修文县', '修文县', 3, '520123', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520181', '清镇市', '清镇市', '清镇市', 3, '520181', '5201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5202', '六盘水市', '六盘水市', '六盘水市', 2, '5202', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520201', '钟山区', '钟山区', '钟山区', 3, '520201', '5202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520203', '六枝特区', '六枝特区', '六枝特区', 3, '520203', '5202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520221', '水城县', '水城县', '水城县', 3, '520221', '5202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520222', '盘县', '盘县', '盘县', 3, '520222', '5202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5203', '遵义市', '遵义市', '遵义市', 2, '5203', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520302', '红花岗区', '红花岗区', '红花岗区', 3, '520302', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520303', '汇川区', '汇川区', '汇川区', 3, '520303', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520321', '遵义县', '遵义县', '遵义县', 3, '520321', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520322', '桐梓县', '桐梓县', '桐梓县', 3, '520322', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520323', '绥阳县', '绥阳县', '绥阳县', 3, '520323', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520324', '正安县', '正安县', '正安县', 3, '520324', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520325', '道真仡佬族苗族自治县', '道真仡佬族苗族自治县', '道真仡佬族苗族自治县', 3, '520325', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520326', '务川仡佬族苗族自治县', '务川仡佬族苗族自治县', '务川仡佬族苗族自治县', 3, '520326', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520327', '凤冈县', '凤冈县', '凤冈县', 3, '520327', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520328', '湄潭县', '湄潭县', '湄潭县', 3, '520328', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520329', '余庆县', '余庆县', '余庆县', 3, '520329', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520330', '习水县', '习水县', '习水县', 3, '520330', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520381', '赤水市', '赤水市', '赤水市', 3, '520381', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520382', '仁怀市', '仁怀市', '仁怀市', 3, '520382', '5203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5204', '安顺市', '安顺市', '安顺市', 2, '5204', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520402', '西秀区', '西秀区', '西秀区', 3, '520402', '5204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520421', '平坝县', '平坝县', '平坝县', 3, '520421', '5204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520422', '普定县', '普定县', '普定县', 3, '520422', '5204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520423', '镇宁布依族苗族自治县', '镇宁布依族苗族自治县', '镇宁布依族苗族自治县', 3, '520423', '5204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520424', '关岭布依族苗族自治县', '关岭布依族苗族自治县', '关岭布依族苗族自治县', 3, '520424', '5204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('520425', '紫云苗族布依族自治县', '紫云苗族布依族自治县', '紫云苗族布依族自治县', 3, '520425', '5204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5222', '铜仁地区', '铜仁地区', '铜仁地区', 2, '5222', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522201', '铜仁市民政局', '铜仁市民政局', '铜仁市民政局', 3, '522201', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522222', '江口县', '江口县', '江口县', 3, '522222', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522223', '玉屏侗族自治县', '玉屏侗族自治县', '玉屏侗族自治县', 3, '522223', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522224', '石阡县', '石阡县', '石阡县', 3, '522224', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522225', '思南县', '思南县', '思南县', 3, '522225', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522226', '印江土家族苗族自治县', '印江土家族苗族自治县', '印江土家族苗族自治县', 3, '522226', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522227', '德江县', '德江县', '德江县', 3, '522227', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522228', '沿河土家族自治县', '沿河土家族自治县', '沿河土家族自治县', 3, '522228', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522229', '松桃苗族自治县', '松桃苗族自治县', '松桃苗族自治县', 3, '522229', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522230', '万山特区民政局', '万山特区民政局', '万山特区民政局', 3, '522230', '5222', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5223', '黔西南布依族苗族自治州', '黔西南布依族苗族自治州', '黔西南布依族苗族自治州', 2, '5223', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522301', '兴义市', '兴义市', '兴义市', 3, '522301', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522322', '兴仁县', '兴仁县', '兴仁县', 3, '522322', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522323', '普安县', '普安县', '普安县', 3, '522323', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522324', '晴仑', '晴仑', '晴仑', 3, '522324', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522325', '贞丰县', '贞丰县', '贞丰县', 3, '522325', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522326', '望谟县', '望谟县', '望谟县', 3, '522326', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522327', '册亨县', '册亨县', '册亨县', 3, '522327', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522328', '安龙县', '安龙县', '安龙县', 3, '522328', '5223', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5224', '毕节地区', '毕节地区', '毕节地区', 2, '5224', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522401', '毕节市', '毕节市', '毕节市', 3, '522401', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522422', '大方县', '大方县', '大方县', 3, '522422', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522423', '黔西县', '黔西县', '黔西县', 3, '522423', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522424', '金沙县', '金沙县', '金沙县', 3, '522424', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522425', '织金县', '织金县', '织金县', 3, '522425', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522426', '纳雍县', '纳雍县', '纳雍县', 3, '522426', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522427', '威宁彝族回族苗族自治县', '威宁彝族回族苗族自治县', '威宁彝族回族苗族自治县', 3, '522427', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522428', '赫章县', '赫章县', '赫章县', 3, '522428', '5224', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5226', '黔东南苗族侗族自治州', '黔东南苗族侗族自治州', '黔东南苗族侗族自治州', 2, '5226', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522601', '凯里市', '凯里市', '凯里市', 3, '522601', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522622', '黄平县', '黄平县', '黄平县', 3, '522622', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522623', '施秉县', '施秉县', '施秉县', 3, '522623', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522624', '三穗县', '三穗县', '三穗县', 3, '522624', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522625', '镇远县', '镇远县', '镇远县', 3, '522625', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522626', '岑巩县', '岑巩县', '岑巩县', 3, '522626', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522627', '天柱县', '天柱县', '天柱县', 3, '522627', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522628', '锦屏县', '锦屏县', '锦屏县', 3, '522628', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522629', '剑河县', '剑河县', '剑河县', 3, '522629', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522630', '台江县', '台江县', '台江县', 3, '522630', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522631', '黎平县', '黎平县', '黎平县', 3, '522631', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522632', '榕江县', '榕江县', '榕江县', 3, '522632', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522633', '从江县', '从江县', '从江县', 3, '522633', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522634', '雷山县', '雷山县', '雷山县', 3, '522634', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522635', '麻江县', '麻江县', '麻江县', 3, '522635', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522636', '丹寨县', '丹寨县', '丹寨县', 3, '522636', '5226', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5227', '黔南布依族苗族自治州', '黔南布依族苗族自治州', '黔南布依族苗族自治州', 2, '5227', '52', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522701', '都匀市', '都匀市', '都匀市', 3, '522701', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522702', '福泉市', '福泉市', '福泉市', 3, '522702', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522722', '荔波县', '荔波县', '荔波县', 3, '522722', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522723', '贵定县', '贵定县', '贵定县', 3, '522723', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522725', '瓮安县', '瓮安县', '瓮安县', 3, '522725', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522726', '独山县', '独山县', '独山县', 3, '522726', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522727', '平塘县', '平塘县', '平塘县', 3, '522727', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522728', '罗甸县', '罗甸县', '罗甸县', 3, '522728', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522729', '长顺县', '长顺县', '长顺县', 3, '522729', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522730', '龙里县', '龙里县', '龙里县', 3, '522730', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522731', '惠水县', '惠水县', '惠水县', 3, '522731', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('522732', '三都水族自治县', '三都水族自治县', '三都水族自治县', 3, '522732', '5227', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('53', '云南省', '云南省', '云南省', 1, '53', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5301', '昆明市', '昆明市', '昆明市', 2, '5301', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530102', '五华区', '五华区', '五华区', 3, '530102', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530103', '盘龙区', '盘龙区', '盘龙区', 3, '530103', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530111', '官渡区', '官渡区', '官渡区', 3, '530111', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530112', '西山区', '西山区', '西山区', 3, '530112', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530113', '东川区', '东川区', '东川区', 3, '530113', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530121', '呈贡县', '呈贡县', '呈贡县', 3, '530121', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530122', '晋宁县', '晋宁县', '晋宁县', 3, '530122', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530124', '富民县', '富民县', '富民县', 3, '530124', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530125', '宜良县', '宜良县', '宜良县', 3, '530125', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530126', '石林彝族自治县', '石林彝族自治县', '石林彝族自治县', 3, '530126', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530127', '嵩明县', '嵩明县', '嵩明县', 3, '530127', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530128', '禄劝彝族苗族自治县', '禄劝彝族苗族自治县', '禄劝彝族苗族自治县', 3, '530128', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530129', '寻甸回族彝族自治县', '寻甸回族彝族自治县', '寻甸回族彝族自治县', 3, '530129', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530181', '安宁市', '安宁市', '安宁市', 3, '530181', '5301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5303', '曲靖市', '曲靖市', '曲靖市', 2, '5303', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530302', '麒麟区', '麒麟区', '麒麟区', 3, '530302', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530321', '马龙县', '马龙县', '马龙县', 3, '530321', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530322', '陆良县', '陆良县', '陆良县', 3, '530322', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530323', '师宗县', '师宗县', '师宗县', 3, '530323', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530324', '罗平县', '罗平县', '罗平县', 3, '530324', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530325', '富源县', '富源县', '富源县', 3, '530325', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530326', '会泽县', '会泽县', '会泽县', 3, '530326', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530328', '沾益县', '沾益县', '沾益县', 3, '530328', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530381', '宣威市', '宣威市', '宣威市', 3, '530381', '5303', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5304', '玉溪市', '玉溪市', '玉溪市', 2, '5304', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530402', '红塔区', '红塔区', '红塔区', 3, '530402', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530421', '江川县', '江川县', '江川县', 3, '530421', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530422', '澄江县', '澄江县', '澄江县', 3, '530422', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530423', '通海县', '通海县', '通海县', 3, '530423', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530424', '华宁县', '华宁县', '华宁县', 3, '530424', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530425', '易门县', '易门县', '易门县', 3, '530425', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530426', '峨山县', '峨山县', '峨山县', 3, '530426', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530427', '新平县', '新平县', '新平县', 3, '530427', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530428', '元江县', '元江县', '元江县', 3, '530428', '5304', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5305', '保山市', '保山市', '保山市', 2, '5305', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530502', '隆阳区', '隆阳区', '隆阳区', 3, '530502', '5305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530521', '施甸县', '施甸县', '施甸县', 3, '530521', '5305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530522', '腾冲县', '腾冲县', '腾冲县', 3, '530522', '5305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530523', '龙陵县', '龙陵县', '龙陵县', 3, '530523', '5305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530524', '昌宁县', '昌宁县', '昌宁县', 3, '530524', '5305', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5306', '昭通市', '昭通市', '昭通市', 2, '5306', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530602', '昭阳区', '昭阳区', '昭阳区', 3, '530602', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530621', '鲁甸县', '鲁甸县', '鲁甸县', 3, '530621', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530622', '巧家县', '巧家县', '巧家县', 3, '530622', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530623', '盐津县', '盐津县', '盐津县', 3, '530623', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530624', '大关县', '大关县', '大关县', 3, '530624', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530625', '永善县', '永善县', '永善县', 3, '530625', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530626', '绥江县', '绥江县', '绥江县', 3, '530626', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530627', '镇雄县', '镇雄县', '镇雄县', 3, '530627', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530628', '彝良县', '彝良县', '彝良县', 3, '530628', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530629', '威信县', '威信县', '威信县', 3, '530629', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530630', '水富县', '水富县', '水富县', 3, '530630', '5306', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5307', '丽江市', '丽江市', '丽江市', 2, '5307', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530702', '古城区民政局', '古城区民政局', '古城区民政局', 3, '530702', '5307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530721', '玉龙纳西族自治县', '玉龙纳西族自治县', '玉龙纳西族自治县', 3, '530721', '5307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530722', '永胜县', '永胜县', '永胜县', 3, '530722', '5307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530723', '华坪县', '华坪县', '华坪县', 3, '530723', '5307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530724', '宁蒗县', '宁蒗县', '宁蒗县', 3, '530724', '5307', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5308', '思茅市', '思茅市', '思茅市', 2, '5308', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530802', '翠云区', '翠云区', '翠云区', 3, '530802', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530821', '普洱哈尼族彝族自治县', '普洱哈尼族彝族自治县', '普洱哈尼族彝族自治县', 3, '530821', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530822', '墨江哈尼族自治县', '墨江哈尼族自治县', '墨江哈尼族自治县', 3, '530822', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530823', '景东彝族自治县', '景东彝族自治县', '景东彝族自治县', 3, '530823', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530824', '景谷傣族彝族自治县', '景谷傣族彝族自治县', '景谷傣族彝族自治县', 3, '530824', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530825', '镇沅彝族哈尼族拉祜族自治县', '镇沅彝族哈尼族拉祜族自治县', '镇沅彝族哈尼族拉祜族自治县', 3, '530825', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530826', '江城哈尼族彝族自治县', '江城哈尼族彝族自治县', '江城哈尼族彝族自治县', 3, '530826', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530827', '孟连傣族拉祜族佤族自治县', '孟连傣族拉祜族佤族自治县', '孟连傣族拉祜族佤族自治县', 3, '530827', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530828', '澜沧拉祜族自治县', '澜沧拉祜族自治县', '澜沧拉祜族自治县', 3, '530828', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530829', '西盟佤族自治县', '西盟佤族自治县', '西盟佤族自治县', 3, '530829', '5308', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5309', '临沧市', '临沧市', '临沧市', 2, '5309', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530902', '临翔区', '临翔区', '临翔区', 3, '530902', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530921', '凤庆县.', '凤庆县.', '凤庆县.', 3, '530921', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530922', '云县', '云县', '云县', 3, '530922', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530923', '永德县', '永德县', '永德县', 3, '530923', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530924', '镇康县', '镇康县', '镇康县', 3, '530924', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530925', '双江拉祜族佤族布朗族傣族自治县', '双江拉祜族佤族布朗族傣族自治县', '双江拉祜族佤族布朗族傣族自治县', 3, '530925', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530926', '耿马傣族佤族县', '耿马傣族佤族县', '耿马傣族佤族县', 3, '530926', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('530927', '沧源佤族自治县', '沧源佤族自治县', '沧源佤族自治县', 3, '530927', '5309', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5323', '楚雄彝族自治州', '楚雄彝族自治州', '楚雄彝族自治州', 2, '5323', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532301', '楚雄市', '楚雄市', '楚雄市', 3, '532301', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532322', '双柏县', '双柏县', '双柏县', 3, '532322', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532323', '牟定县', '牟定县', '牟定县', 3, '532323', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532324', '南华县', '南华县', '南华县', 3, '532324', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532325', '姚安县', '姚安县', '姚安县', 3, '532325', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532326', '大姚县', '大姚县', '大姚县', 3, '532326', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532327', '永仁县', '永仁县', '永仁县', 3, '532327', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532328', '元谋县', '元谋县', '元谋县', 3, '532328', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532329', '武定县', '武定县', '武定县', 3, '532329', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532331', '禄丰县', '禄丰县', '禄丰县', 3, '532331', '5323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5325', '红河哈尼族彝族自治州', '红河哈尼族彝族自治州', '红河哈尼族彝族自治州', 2, '5325', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532501', '个旧市', '个旧市', '个旧市', 3, '532501', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532502', '开远市', '开远市', '开远市', 3, '532502', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532522', '蒙自县', '蒙自县', '蒙自县', 3, '532522', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532523', '屏边苗族自治县', '屏边苗族自治县', '屏边苗族自治县', 3, '532523', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532524', '建水县', '建水县', '建水县', 3, '532524', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532525', '石屏县', '石屏县', '石屏县', 3, '532525', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532526', '弥勒县', '弥勒县', '弥勒县', 3, '532526', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532527', '泸西县', '泸西县', '泸西县', 3, '532527', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532528', '元阳县', '元阳县', '元阳县', 3, '532528', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532529', '红河县', '红河县', '红河县', 3, '532529', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532530', '金平苗族瑶族傣族自治县', '金平苗族瑶族傣族自治县', '金平苗族瑶族傣族自治县', 3, '532530', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532531', '绿春县', '绿春县', '绿春县', 3, '532531', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532532', '河口县', '河口县', '河口县', 3, '532532', '5325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5326', '文山壮族苗族自治州', '文山壮族苗族自治州', '文山壮族苗族自治州', 2, '5326', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532621', '文山县', '文山县', '文山县', 3, '532621', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532622', '砚山县', '砚山县', '砚山县', 3, '532622', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532623', '西畴县', '西畴县', '西畴县', 3, '532623', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532624', '麻栗坡县', '麻栗坡县', '麻栗坡县', 3, '532624', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532625', '马关县', '马关县', '马关县', 3, '532625', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532626', '丘北县', '丘北县', '丘北县', 3, '532626', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532627', '广南县', '广南县', '广南县', 3, '532627', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532628', '富宁县', '富宁县', '富宁县', 3, '532628', '5326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5328', '西双版纳傣族自治州', '西双版纳傣族自治州', '西双版纳傣族自治州', 2, '5328', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532801', '景洪市', '景洪市', '景洪市', 3, '532801', '5328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532822', '勐海县', '勐海县', '勐海县', 3, '532822', '5328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532823', '勐腊县', '勐腊县', '勐腊县', 3, '532823', '5328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5329', '大理白族自治州', '大理白族自治州', '大理白族自治州', 2, '5329', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532901', '大理市', '大理市', '大理市', 3, '532901', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532922', '漾濞彝族自治县', '漾濞彝族自治县', '漾濞彝族自治县', 3, '532922', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532923', '祥云县', '祥云县', '祥云县', 3, '532923', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532924', '宾川县', '宾川县', '宾川县', 3, '532924', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532925', '弥渡县', '弥渡县', '弥渡县', 3, '532925', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532926', '南涧彝族自治县', '南涧彝族自治县', '南涧彝族自治县', 3, '532926', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532927', '巍山彝族回族自治县', '巍山彝族回族自治县', '巍山彝族回族自治县', 3, '532927', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532928', '永平县', '永平县', '永平县', 3, '532928', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532929', '云龙县', '云龙县', '云龙县', 3, '532929', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532930', '洱源县', '洱源县', '洱源县', 3, '532930', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532931', '剑川县', '剑川县', '剑川县', 3, '532931', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('532932', '鹤庆县', '鹤庆县', '鹤庆县', 3, '532932', '5329', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5331', '德宏傣族景颇族自治州', '德宏傣族景颇族自治州', '德宏傣族景颇族自治州', 2, '5331', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533102', '瑞丽市', '瑞丽市', '瑞丽市', 3, '533102', '5331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533103', '潞西市', '潞西市', '潞西市', 3, '533103', '5331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533122', '梁河县', '梁河县', '梁河县', 3, '533122', '5331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533123', '盈江县', '盈江县', '盈江县', 3, '533123', '5331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533124', '陇川县', '陇川县', '陇川县', 3, '533124', '5331', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5333', '怒江傈僳族自治州', '怒江傈僳族自治州', '怒江傈僳族自治州', 2, '5333', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533321', '泸水县', '泸水县', '泸水县', 3, '533321', '5333', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533323', '福贡县', '福贡县', '福贡县', 3, '533323', '5333', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533324', '贡山独龙族怒族自治县', '贡山独龙族怒族自治县', '贡山独龙族怒族自治县', 3, '533324', '5333', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533325', '兰坪白族普米族自治县', '兰坪白族普米族自治县', '兰坪白族普米族自治县', 3, '533325', '5333', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5334', '迪庆藏族自治州', '迪庆藏族自治州', '迪庆藏族自治州', 2, '5334', '53', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533421', '香格里拉县民政局', '香格里拉县民政局', '香格里拉县民政局', 3, '533421', '5334', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533422', '德钦县', '德钦县', '德钦县', 3, '533422', '5334', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('533423', '维西傈僳族自治县', '维西傈僳族自治县', '维西傈僳族自治县', 3, '533423', '5334', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('54', '西藏自治区', '西藏自治区', '西藏自治区', 1, '54', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5401', '拉萨市', '拉萨市', '拉萨市', 2, '5401', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540101', '市辖区', '市辖区', '市辖区', 3, '540101', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540102', '城关区', '城关区', '城关区', 3, '540102', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540121', '林周县', '林周县', '林周县', 3, '540121', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540122', '当雄县', '当雄县', '当雄县', 3, '540122', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540123', '尼木县', '尼木县', '尼木县', 3, '540123', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540124', '曲水县', '曲水县', '曲水县', 3, '540124', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540125', '堆龙德庆县', '堆龙德庆县', '堆龙德庆县', 3, '540125', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540126', '达孜县', '达孜县', '达孜县', 3, '540126', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('540127', '墨竹工卡县', '墨竹工卡县', '墨竹工卡县', 3, '540127', '5401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5421', '昌都地区', '昌都地区', '昌都地区', 2, '5421', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542121', '昌都县', '昌都县', '昌都县', 3, '542121', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542122', '江达县', '江达县', '江达县', 3, '542122', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542123', '贡觉县', '贡觉县', '贡觉县', 3, '542123', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542124', '类乌齐县', '类乌齐县', '类乌齐县', 3, '542124', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542125', '丁青县', '丁青县', '丁青县', 3, '542125', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542126', '察雅县', '察雅县', '察雅县', 3, '542126', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542127', '八宿县', '八宿县', '八宿县', 3, '542127', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542128', '左贡县', '左贡县', '左贡县', 3, '542128', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542129', '芒康县', '芒康县', '芒康县', 3, '542129', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542132', '洛仑', '洛仑', '洛仑', 3, '542132', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542133', '边坝县', '边坝县', '边坝县', 3, '542133', '5421', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5422', '山南地区', '山南地区', '山南地区', 2, '5422', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542221', '乃东县', '乃东县', '乃东县', 3, '542221', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542222', '扎囊县', '扎囊县', '扎囊县', 3, '542222', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542223', '贡嘎县', '贡嘎县', '贡嘎县', 3, '542223', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542224', '桑日县', '桑日县', '桑日县', 3, '542224', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542225', '琼结县', '琼结县', '琼结县', 3, '542225', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542226', '曲松县', '曲松县', '曲松县', 3, '542226', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542227', '措美县', '措美县', '措美县', 3, '542227', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542228', '洛扎县', '洛扎县', '洛扎县', 3, '542228', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542229', '加查县', '加查县', '加查县', 3, '542229', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542231', '隆子县', '隆子县', '隆子县', 3, '542231', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542232', '错那县', '错那县', '错那县', 3, '542232', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542233', '浪卡子县', '浪卡子县', '浪卡子县', 3, '542233', '5422', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5423', '日喀则地区', '日喀则地区', '日喀则地区', 2, '5423', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542301', '日喀则市', '日喀则市', '日喀则市', 3, '542301', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542322', '南木林县', '南木林县', '南木林县', 3, '542322', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542323', '江孜县', '江孜县', '江孜县', 3, '542323', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542324', '定日县', '定日县', '定日县', 3, '542324', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542325', '萨迦县', '萨迦县', '萨迦县', 3, '542325', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542326', '拉孜县', '拉孜县', '拉孜县', 3, '542326', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542327', '昂仁县', '昂仁县', '昂仁县', 3, '542327', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542328', '谢通门县', '谢通门县', '谢通门县', 3, '542328', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542329', '白朗县', '白朗县', '白朗县', 3, '542329', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542330', '仁布县', '仁布县', '仁布县', 3, '542330', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542331', '康马县', '康马县', '康马县', 3, '542331', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542332', '定结县', '定结县', '定结县', 3, '542332', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542333', '仲巴县', '仲巴县', '仲巴县', 3, '542333', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542334', '亚东县', '亚东县', '亚东县', 3, '542334', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542335', '吉仑', '吉仑', '吉仑', 3, '542335', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542336', '聂拉木县', '聂拉木县', '聂拉木县', 3, '542336', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542337', '萨嘎县', '萨嘎县', '萨嘎县', 3, '542337', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542338', '岗巴县', '岗巴县', '岗巴县', 3, '542338', '5423', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5424', '那曲地区', '那曲地区', '那曲地区', 2, '5424', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542421', '那曲县', '那曲县', '那曲县', 3, '542421', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542422', '嘉黎县', '嘉黎县', '嘉黎县', 3, '542422', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542423', '比如县', '比如县', '比如县', 3, '542423', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542424', '聂荣县', '聂荣县', '聂荣县', 3, '542424', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542425', '安多县', '安多县', '安多县', 3, '542425', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542426', '申扎县', '申扎县', '申扎县', 3, '542426', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542427', '索县', '索县', '索县', 3, '542427', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542428', '班戈县', '班戈县', '班戈县', 3, '542428', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542429', '巴青县', '巴青县', '巴青县', 3, '542429', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542430', '尼玛县', '尼玛县', '尼玛县', 3, '542430', '5424', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5425', '阿里地区', '阿里地区', '阿里地区', 2, '5425', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542521', '普兰县', '普兰县', '普兰县', 3, '542521', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542522', '札达县', '札达县', '札达县', 3, '542522', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542523', '噶尔县', '噶尔县', '噶尔县', 3, '542523', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542524', '日土县', '日土县', '日土县', 3, '542524', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542525', '革吉县', '革吉县', '革吉县', 3, '542525', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542526', '改则县', '改则县', '改则县', 3, '542526', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542527', '措勤县', '措勤县', '措勤县', 3, '542527', '5425', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('5426', '林芝地区', '林芝地区', '林芝地区', 2, '5426', '54', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542621', '林芝县', '林芝县', '林芝县', 3, '542621', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542622', '工布江达县', '工布江达县', '工布江达县', 3, '542622', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542623', '米林县', '米林县', '米林县', 3, '542623', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542624', '墨脱县', '墨脱县', '墨脱县', 3, '542624', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542625', '波密县', '波密县', '波密县', 3, '542625', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542626', '察隅县', '察隅县', '察隅县', 3, '542626', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('542627', '朗县', '朗县', '朗县', 3, '542627', '5426', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('61', '陕西省', '陕西省', '陕西省', 1, '61', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6101', '西安市', '西安市', '西安市', 2, '6101', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610101', '市辖区', '市辖区', '市辖区', 3, '610101', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610102', '新城区', '新城区', '新城区', 3, '610102', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610103', '碑林区', '碑林区', '碑林区', 3, '610103', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610104', '莲湖区', '莲湖区', '莲湖区', 3, '610104', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610111', '灞桥区', '灞桥区', '灞桥区', 3, '610111', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610112', '未央区', '未央区', '未央区', 3, '610112', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610113', '雁塔区', '雁塔区', '雁塔区', 3, '610113', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610114', '阎良区', '阎良区', '阎良区', 3, '610114', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610115', '临潼区', '临潼区', '临潼区', 3, '610115', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610116', '长安区', '长安区', '长安区', 3, '610116', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610122', '蓝田县', '蓝田县', '蓝田县', 3, '610122', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610124', '周至县', '周至县', '周至县', 3, '610124', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610125', '户县', '户县', '户县', 3, '610125', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610126', '高陵县', '高陵县', '高陵县', 3, '610126', '6101', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6102', '铜川市', '铜川市', '铜川市', 2, '6102', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610201', '市辖区', '市辖区', '市辖区', 3, '610201', '6102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610202', '王益区', '王益区', '王益区', 3, '610202', '6102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610203', '印台区', '印台区', '印台区', 3, '610203', '6102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610204', '耀州区', '耀州区', '耀州区', 3, '610204', '6102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610222', '宜君县', '宜君县', '宜君县', 3, '610222', '6102', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6103', '宝鸡市', '宝鸡市', '宝鸡市', 2, '6103', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610301', '市辖区', '市辖区', '市辖区', 3, '610301', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610302', '渭滨区', '渭滨区', '渭滨区', 3, '610302', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610303', '金台区', '金台区', '金台区', 3, '610303', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610321', '陈仓区', '陈仓区', '陈仓区', 3, '610321', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610322', '凤翔县', '凤翔县', '凤翔县', 3, '610322', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610323', '岐山县', '岐山县', '岐山县', 3, '610323', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610324', '扶风县', '扶风县', '扶风县', 3, '610324', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610326', '眉县', '眉县', '眉县', 3, '610326', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610327', '陇县', '陇县', '陇县', 3, '610327', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610328', '千阳县', '千阳县', '千阳县', 3, '610328', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610329', '麟游县', '麟游县', '麟游县', 3, '610329', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610330', '凤县', '凤县', '凤县', 3, '610330', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610331', '太白县', '太白县', '太白县', 3, '610331', '6103', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6104', '咸阳市', '咸阳市', '咸阳市', 2, '6104', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610401', '市辖区', '市辖区', '市辖区', 3, '610401', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610402', '秦都区', '秦都区', '秦都区', 3, '610402', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610404', '渭城区', '渭城区', '渭城区', 3, '610404', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610422', '三原县', '三原县', '三原县', 3, '610422', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610423', '泾阳县', '泾阳县', '泾阳县', 3, '610423', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610424', '乾县', '乾县', '乾县', 3, '610424', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610425', '礼泉县', '礼泉县', '礼泉县', 3, '610425', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610426', '永寿县', '永寿县', '永寿县', 3, '610426', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610427', '彬县', '彬县', '彬县', 3, '610427', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610428', '长武县', '长武县', '长武县', 3, '610428', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610429', '旬邑县', '旬邑县', '旬邑县', 3, '610429', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610430', '淳化县', '淳化县', '淳化县', 3, '610430', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610431', '武功县', '武功县', '武功县', 3, '610431', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610481', '兴平市', '兴平市', '兴平市', 3, '610481', '6104', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6105', '渭南市', '渭南市', '渭南市', 2, '6105', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610501', '市辖区', '市辖区', '市辖区', 3, '610501', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610502', '临渭区', '临渭区', '临渭区', 3, '610502', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610521', '华县', '华县', '华县', 3, '610521', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610522', '潼关县', '潼关县', '潼关县', 3, '610522', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610523', '大荔县', '大荔县', '大荔县', 3, '610523', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610524', '合阳县', '合阳县', '合阳县', 3, '610524', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610525', '澄城县', '澄城县', '澄城县', 3, '610525', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610526', '蒲城县', '蒲城县', '蒲城县', 3, '610526', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610527', '白水县', '白水县', '白水县', 3, '610527', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610528', '富平县', '富平县', '富平县', 3, '610528', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610581', '韩城市', '韩城市', '韩城市', 3, '610581', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610582', '华阴市', '华阴市', '华阴市', 3, '610582', '6105', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6106', '延安市', '延安市', '延安市', 2, '6106', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610601', '市辖区', '市辖区', '市辖区', 3, '610601', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610602', '宝塔区', '宝塔区', '宝塔区', 3, '610602', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610621', '延长县', '延长县', '延长县', 3, '610621', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610622', '延川县', '延川县', '延川县', 3, '610622', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610623', '子长县', '子长县', '子长县', 3, '610623', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610624', '安塞县', '安塞县', '安塞县', 3, '610624', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610625', '志丹县', '志丹县', '志丹县', 3, '610625', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610626', '吴起县', '吴起县', '吴起县', 3, '610626', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610627', '甘泉县', '甘泉县', '甘泉县', 3, '610627', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610628', '富县', '富县', '富县', 3, '610628', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610629', '洛川县', '洛川县', '洛川县', 3, '610629', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610630', '宜川县', '宜川县', '宜川县', 3, '610630', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610631', '黄龙县', '黄龙县', '黄龙县', 3, '610631', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610632', '黄陵县', '黄陵县', '黄陵县', 3, '610632', '6106', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6107', '汉中市', '汉中市', '汉中市', 2, '6107', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610701', '汉中经济开发区', '汉中经济开发区', '汉中经济开发区', 3, '610701', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610702', '汉台区', '汉台区', '汉台区', 3, '610702', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610721', '南郑县', '南郑县', '南郑县', 3, '610721', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610722', '城固县', '城固县', '城固县', 3, '610722', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610723', '洋县', '洋县', '洋县', 3, '610723', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610724', '西乡县', '西乡县', '西乡县', 3, '610724', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610725', '勉县', '勉县', '勉县', 3, '610725', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610726', '宁强县', '宁强县', '宁强县', 3, '610726', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610727', '略阳县', '略阳县', '略阳县', 3, '610727', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610728', '镇巴县', '镇巴县', '镇巴县', 3, '610728', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610729', '留坝县', '留坝县', '留坝县', 3, '610729', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610730', '佛坪县', '佛坪县', '佛坪县', 3, '610730', '6107', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6108', '榆林市', '榆林市', '榆林市', 2, '6108', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610801', '市辖区', '市辖区', '市辖区', 3, '610801', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610802', '榆阳区', '榆阳区', '榆阳区', 3, '610802', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610821', '神木县', '神木县', '神木县', 3, '610821', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610822', '府谷县', '府谷县', '府谷县', 3, '610822', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610823', '横山县', '横山县', '横山县', 3, '610823', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610824', '靖边县', '靖边县', '靖边县', 3, '610824', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610825', '定边县', '定边县', '定边县', 3, '610825', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610826', '绥德县', '绥德县', '绥德县', 3, '610826', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610827', '米脂县', '米脂县', '米脂县', 3, '610827', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610828', '佳县', '佳县', '佳县', 3, '610828', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610829', '吴堡县', '吴堡县', '吴堡县', 3, '610829', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610830', '清涧县', '清涧县', '清涧县', 3, '610830', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610831', '子洲县', '子洲县', '子洲县', 3, '610831', '6108', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6109', '安康市', '安康市', '安康市', 2, '6109', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610901', '市辖区', '市辖区', '市辖区', 3, '610901', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610902', '汉滨区', '汉滨区', '汉滨区', 3, '610902', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610921', '汉阴县', '汉阴县', '汉阴县', 3, '610921', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610922', '石泉县', '石泉县', '石泉县', 3, '610922', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610923', '宁陕县', '宁陕县', '宁陕县', 3, '610923', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610924', '紫阳县', '紫阳县', '紫阳县', 3, '610924', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610925', '岚皋县', '岚皋县', '岚皋县', 3, '610925', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610926', '平利县', '平利县', '平利县', 3, '610926', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610927', '镇坪县', '镇坪县', '镇坪县', 3, '610927', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610928', '旬阳县', '旬阳县', '旬阳县', 3, '610928', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('610929', '白河县', '白河县', '白河县', 3, '610929', '6109', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6110', '商洛市', '商洛市', '商洛市', 2, '6110', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611001', '市辖区', '市辖区', '市辖区', 3, '611001', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611002', '商州区', '商州区', '商州区', 3, '611002', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611021', '洛南县', '洛南县', '洛南县', 3, '611021', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611022', '丹凤县', '丹凤县', '丹凤县', 3, '611022', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611023', '商南县', '商南县', '商南县', 3, '611023', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611024', '山阳县', '山阳县', '山阳县', 3, '611024', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611025', '镇安县', '镇安县', '镇安县', 3, '611025', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611026', '柞水县', '柞水县', '柞水县', 3, '611026', '6110', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6111', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '6111', '61', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('611101', '杨陵区', '杨陵区', '杨陵区', 3, '611101', '6111', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('62', '甘肃省', '甘肃省', '甘肃省', 1, '62', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6201', '兰州市', '兰州市', '兰州市', 2, '6201', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620102', '城关区', '城关区', '城关区', 3, '620102', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620103', '七里河区', '七里河区', '七里河区', 3, '620103', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620104', '西固区', '西固区', '西固区', 3, '620104', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620105', '安宁区', '安宁区', '安宁区', 3, '620105', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620111', '红古区', '红古区', '红古区', 3, '620111', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620121', '永登县', '永登县', '永登县', 3, '620121', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620122', '皋兰县', '皋兰县', '皋兰县', 3, '620122', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620123', '榆中县', '榆中县', '榆中县', 3, '620123', '6201', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6202', '嘉峪关市', '嘉峪关市', '嘉峪关市', 2, '6202', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620201', '市辖区', '市辖区', '市辖区', 3, '620201', '6202', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6203', '金昌市', '金昌市', '金昌市', 2, '6203', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620302', '金川区', '金川区', '金川区', 3, '620302', '6203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620321', '永昌县', '永昌县', '永昌县', 3, '620321', '6203', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6204', '白银市', '白银市', '白银市', 2, '6204', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620402', '白银区', '白银区', '白银区', 3, '620402', '6204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620403', '平川区', '平川区', '平川区', 3, '620403', '6204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620421', '靖远县', '靖远县', '靖远县', 3, '620421', '6204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620422', '会宁县', '会宁县', '会宁县', 3, '620422', '6204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620423', '景泰县', '景泰县', '景泰县', 3, '620423', '6204', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6205', '天水市', '天水市', '天水市', 2, '6205', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620502', '秦州区', '秦州区', '秦州区', 3, '620502', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620503', '麦积区', '麦积区', '麦积区', 3, '620503', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620521', '清水县', '清水县', '清水县', 3, '620521', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620522', '秦安县', '秦安县', '秦安县', 3, '620522', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620523', '甘谷县', '甘谷县', '甘谷县', 3, '620523', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620524', '武山县', '武山县', '武山县', 3, '620524', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620525', '张家川回族自治县', '张家川回族自治县', '张家川回族自治县', 3, '620525', '6205', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6206', '武威市', '武威市', '武威市', 2, '6206', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620602', '凉州区', '凉州区', '凉州区', 3, '620602', '6206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620621', '民勤县', '民勤县', '民勤县', 3, '620621', '6206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620622', '古浪县', '古浪县', '古浪县', 3, '620622', '6206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620623', '天祝藏族自治县', '天祝藏族自治县', '天祝藏族自治县', 3, '620623', '6206', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6207', '张掖市', '张掖市', '张掖市', 2, '6207', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620702', '甘州区', '甘州区', '甘州区', 3, '620702', '6207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620721', '肃南裕固族自治县', '肃南裕固族自治县', '肃南裕固族自治县', 3, '620721', '6207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620722', '民乐县', '民乐县', '民乐县', 3, '620722', '6207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620723', '临泽县', '临泽县', '临泽县', 3, '620723', '6207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620724', '高台县', '高台县', '高台县', 3, '620724', '6207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620725', '山丹县', '山丹县', '山丹县', 3, '620725', '6207', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6208', '平凉市', '平凉市', '平凉市', 2, '6208', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620802', '崆峒区', '崆峒区', '崆峒区', 3, '620802', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620821', '泾川县', '泾川县', '泾川县', 3, '620821', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620822', '灵台县', '灵台县', '灵台县', 3, '620822', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620823', '崇信县', '崇信县', '崇信县', 3, '620823', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620824', '华亭县', '华亭县', '华亭县', 3, '620824', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620825', '庄浪县', '庄浪县', '庄浪县', 3, '620825', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620826', '静宁县', '静宁县', '静宁县', 3, '620826', '6208', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6209', '酒泉市', '酒泉市', '酒泉市', 2, '6209', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620902', '肃州区', '肃州区', '肃州区', 3, '620902', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620921', '金塔县', '金塔县', '金塔县', 3, '620921', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620922', '安西县', '安西县', '安西县', 3, '620922', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620923', '肃北蒙古族自治县', '肃北蒙古族自治县', '肃北蒙古族自治县', 3, '620923', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620924', '阿克塞哈萨克自治县', '阿克塞哈萨克自治县', '阿克塞哈萨克自治县', 3, '620924', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620981', '玉门市', '玉门市', '玉门市', 3, '620981', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('620982', '敦煌市', '敦煌市', '敦煌市', 3, '620982', '6209', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6210', '庆阳市', '庆阳市', '庆阳市', 2, '6210', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621002', '西峰区', '西峰区', '西峰区', 3, '621002', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621021', '庆城县', '庆城县', '庆城县', 3, '621021', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621022', '环县', '环县', '环县', 3, '621022', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621023', '华池县', '华池县', '华池县', 3, '621023', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621024', '合水县', '合水县', '合水县', 3, '621024', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621025', '正宁县', '正宁县', '正宁县', 3, '621025', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621026', '宁县', '宁县', '宁县', 3, '621026', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621027', '镇原县', '镇原县', '镇原县', 3, '621027', '6210', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6211', '定西市', '定西市', '定西市', 2, '6211', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621102', '安定区', '安定区', '安定区', 3, '621102', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621121', '通渭县', '通渭县', '通渭县', 3, '621121', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621122', '陇西县', '陇西县', '陇西县', 3, '621122', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621123', '渭源县', '渭源县', '渭源县', 3, '621123', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621124', '临洮县', '临洮县', '临洮县', 3, '621124', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621125', '漳县', '漳县', '漳县', 3, '621125', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621126', '岷县', '岷县', '岷县', 3, '621126', '6211', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6212', '陇南市', '陇南市', '陇南市', 2, '6212', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621201', '武都区', '武都区', '武都区', 3, '621201', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621221', '成县', '成县', '成县', 3, '621221', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621222', '文县', '文县', '文县', 3, '621222', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621223', '宕昌县', '宕昌县', '宕昌县', 3, '621223', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621224', '康县', '康县', '康县', 3, '621224', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621225', '西和县', '西和县', '西和县', 3, '621225', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621226', '礼县', '礼县', '礼县', 3, '621226', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621227', '徽县', '徽县', '徽县', 3, '621227', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('621228', '两当县', '两当县', '两当县', 3, '621228', '6212', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6229', '临夏回族自治州', '临夏回族自治州', '临夏回族自治州', 2, '6229', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622901', '临夏市', '临夏市', '临夏市', 3, '622901', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622921', '临夏县', '临夏县', '临夏县', 3, '622921', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622922', '康乐县', '康乐县', '康乐县', 3, '622922', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622923', '永靖县', '永靖县', '永靖县', 3, '622923', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622924', '广河县', '广河县', '广河县', 3, '622924', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622925', '和政县', '和政县', '和政县', 3, '622925', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622926', '东乡县', '东乡县', '东乡县', 3, '622926', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('622927', '积石山县', '积石山县', '积石山县', 3, '622927', '6229', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6230', '甘南藏族自治州', '甘南藏族自治州', '甘南藏族自治州', 2, '6230', '62', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623001', '合作市', '合作市', '合作市', 3, '623001', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623021', '临潭县', '临潭县', '临潭县', 3, '623021', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623022', '卓尼县', '卓尼县', '卓尼县', 3, '623022', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623023', '舟曲县', '舟曲县', '舟曲县', 3, '623023', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623024', '迭部县', '迭部县', '迭部县', 3, '623024', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623025', '玛曲县', '玛曲县', '玛曲县', 3, '623025', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623026', '碌曲县', '碌曲县', '碌曲县', 3, '623026', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('623027', '夏河县', '夏河县', '夏河县', 3, '623027', '6230', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('63', '青海省', '青海省', '青海省', 1, '63', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6301', '西宁市', '西宁市', '西宁市', 2, '6301', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630102', '城东区', '城东区', '城东区', 3, '630102', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630103', '城中区', '城中区', '城中区', 3, '630103', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630104', '城西区', '城西区', '城西区', 3, '630104', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630105', '城北区', '城北区', '城北区', 3, '630105', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630121', '大通县', '大通县', '大通县', 3, '630121', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630122', '湟中县', '湟中县', '湟中县', 3, '630122', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('630123', '湟源县', '湟源县', '湟源县', 3, '630123', '6301', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6321', '海东地区', '海东地区', '海东地区', 2, '6321', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632121', '平安县', '平安县', '平安县', 3, '632121', '6321', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632122', '民和县', '民和县', '民和县', 3, '632122', '6321', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632123', '乐都县', '乐都县', '乐都县', 3, '632123', '6321', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632126', '互助县', '互助县', '互助县', 3, '632126', '6321', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632127', '化仑', '化仑', '化仑', 3, '632127', '6321', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632128', '循化县', '循化县', '循化县', 3, '632128', '6321', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6322', '海北州', '海北州', '海北州', 2, '6322', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632221', '门源县', '门源县', '门源县', 3, '632221', '6322', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632222', '祁连县', '祁连县', '祁连县', 3, '632222', '6322', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632223', '海晏县', '海晏县', '海晏县', 3, '632223', '6322', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632224', '刚察县', '刚察县', '刚察县', 3, '632224', '6322', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6323', '黄南州', '黄南州', '黄南州', 2, '6323', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632321', '同仁县', '同仁县', '同仁县', 3, '632321', '6323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632322', '尖扎县', '尖扎县', '尖扎县', 3, '632322', '6323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632323', '泽库县', '泽库县', '泽库县', 3, '632323', '6323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632324', '河南县', '河南县', '河南县', 3, '632324', '6323', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6325', '海南州', '海南州', '海南州', 2, '6325', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632521', '共和县民政局', '共和县民政局', '共和县民政局', 3, '632521', '6325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632522', '同德县', '同德县', '同德县', 3, '632522', '6325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632523', '贵德县', '贵德县', '贵德县', 3, '632523', '6325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632524', '兴海县', '兴海县', '兴海县', 3, '632524', '6325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632525', '贵南县', '贵南县', '贵南县', 3, '632525', '6325', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6326', '果洛州', '果洛州', '果洛州', 2, '6326', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632621', '玛沁县', '玛沁县', '玛沁县', 3, '632621', '6326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632622', '班玛县', '班玛县', '班玛县', 3, '632622', '6326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632623', '甘德县', '甘德县', '甘德县', 3, '632623', '6326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632624', '达日县', '达日县', '达日县', 3, '632624', '6326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632625', '久治县', '久治县', '久治县', 3, '632625', '6326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632626', '玛多县', '玛多县', '玛多县', 3, '632626', '6326', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6327', '玉树州', '玉树州', '玉树州', 2, '6327', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632721', '玉树县', '玉树县', '玉树县', 3, '632721', '6327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632722', '杂多县', '杂多县', '杂多县', 3, '632722', '6327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632723', '称多县', '称多县', '称多县', 3, '632723', '6327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632724', '治多县', '治多县', '治多县', 3, '632724', '6327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632725', '囊谦县', '囊谦县', '囊谦县', 3, '632725', '6327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632726', '曲麻莱县', '曲麻莱县', '曲麻莱县', 3, '632726', '6327', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6328', '海西州', '海西州', '海西州', 2, '6328', '63', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632801', '格尔木市', '格尔木市', '格尔木市', 3, '632801', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632802', '德令哈市', '德令哈市', '德令哈市', 3, '632802', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632821', '乌兰县', '乌兰县', '乌兰县', 3, '632821', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632822', '都兰县', '都兰县', '都兰县', 3, '632822', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632823', '天峻县', '天峻县', '天峻县', 3, '632823', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632824', '茫崖行委', '茫崖行委', '茫崖行委', 3, '632824', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632825', '大柴旦行委', '大柴旦行委', '大柴旦行委', 3, '632825', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632827', '冷湖行委', '冷湖行委', '冷湖行委', 3, '632827', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('632828', '青海油田', '青海油田', '青海油田', 3, '632828', '6328', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('64', '宁夏回族自治区', '宁夏回族自治区', '宁夏回族自治区', 1, '64', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6401', '银川市', '银川市', '银川市', 2, '6401', '64', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640104', '兴庆区民政局', '兴庆区民政局', '兴庆区民政局', 3, '640104', '6401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640105', '西夏区', '西夏区', '西夏区', 3, '640105', '6401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640106', '金凤区', '金凤区', '金凤区', 3, '640106', '6401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640121', '永宁县', '永宁县', '永宁县', 3, '640121', '6401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640122', '贺兰县', '贺兰县', '贺兰县', 3, '640122', '6401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640181', '灵武市', '灵武市', '灵武市', 3, '640181', '6401', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6402', '石嘴山市', '石嘴山市', '石嘴山市', 2, '6402', '64', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640202', '大武口区', '大武口区', '大武口区', 3, '640202', '6402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640205', '惠农区', '惠农区', '惠农区', 3, '640205', '6402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640221', '平罗县', '平罗县', '平罗县', 3, '640221', '6402', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6403', '吴忠市', '吴忠市', '吴忠市', 2, '6403', '64', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640302', '利通区', '利通区', '利通区', 3, '640302', '6403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640323', '盐池县', '盐池县', '盐池县', 3, '640323', '6403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640324', '同心县', '同心县', '同心县', 3, '640324', '6403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640381', '青铜峡市', '青铜峡市', '青铜峡市', 3, '640381', '6403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640382', '红寺堡开发区', '红寺堡开发区', '红寺堡开发区', 3, '640382', '6403', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6404', '固原市', '固原市', '固原市', 2, '6404', '64', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640402', '原州区', '原州区', '原州区', 3, '640402', '6404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640422', '西吉县', '西吉县', '西吉县', 3, '640422', '6404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640423', '隆德县', '隆德县', '隆德县', 3, '640423', '6404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640424', '泾源县', '泾源县', '泾源县', 3, '640424', '6404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640425', '彭阳县', '彭阳县', '彭阳县', 3, '640425', '6404', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6405', '中卫市', '中卫市', '中卫市', 2, '6405', '64', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640502', '沙坡头区', '沙坡头区', '沙坡头区', 3, '640502', '6405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640521', '中宁县', '中宁县', '中宁县', 3, '640521', '6405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('640522', '海原县', '海原县', '海原县', 3, '640522', '6405', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('65', '新疆维吾尔自治区', '新疆维吾尔自治区', '新疆维吾尔自治区', 1, '65', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6501', '乌鲁木齐市', '乌鲁木齐市', '乌鲁木齐市', 2, '6501', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650102', '天山区', '天山区', '天山区', 3, '650102', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650103', '沙依巴克区', '沙依巴克区', '沙依巴克区', 3, '650103', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650104', '新市区', '新市区', '新市区', 3, '650104', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650105', '水磨沟区', '水磨沟区', '水磨沟区', 3, '650105', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650106', '头屯河区', '头屯河区', '头屯河区', 3, '650106', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650107', '达板城区', '达板城区', '达板城区', 3, '650107', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650108', '东山区', '东山区', '东山区', 3, '650108', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650121', '乌鲁木齐县', '乌鲁木齐县', '乌鲁木齐县', 3, '650121', '6501', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6502', '克拉玛依市', '克拉玛依市', '克拉玛依市', 2, '6502', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650202', '独山子区', '独山子区', '独山子区', 3, '650202', '6502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650203', '克拉玛依区', '克拉玛依区', '克拉玛依区', 3, '650203', '6502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650204', '白碱滩区', '白碱滩区', '白碱滩区', 3, '650204', '6502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('650205', '乌尔禾区', '乌尔禾区', '乌尔禾区', 3, '650205', '6502', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6521', '吐鲁番地区', '吐鲁番地区', '吐鲁番地区', 2, '6521', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652101', '吐鲁番市', '吐鲁番市', '吐鲁番市', 3, '652101', '6521', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652122', '鄯善县', '鄯善县', '鄯善县', 3, '652122', '6521', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652123', '托克逊县', '托克逊县', '托克逊县', 3, '652123', '6521', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6522', '哈密地区', '哈密地区', '哈密地区', 2, '6522', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652201', '哈密市', '哈密市', '哈密市', 3, '652201', '6522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652222', '巴里坤哈萨克自治县', '巴里坤哈萨克自治县', '巴里坤哈萨克自治县', 3, '652222', '6522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652223', '伊吾县', '伊吾县', '伊吾县', 3, '652223', '6522', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6523', '昌吉州', '昌吉州', '昌吉州', 2, '6523', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652301', '昌吉市', '昌吉市', '昌吉市', 3, '652301', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652302', '阜康市', '阜康市', '阜康市', 3, '652302', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652303', '米泉市', '米泉市', '米泉市', 3, '652303', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652323', '呼图壁县', '呼图壁县', '呼图壁县', 3, '652323', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652324', '玛纳斯县', '玛纳斯县', '玛纳斯县', 3, '652324', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652325', '奇台县', '奇台县', '奇台县', 3, '652325', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652327', '吉木萨尔县', '吉木萨尔县', '吉木萨尔县', 3, '652327', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652328', '木垒县', '木垒县', '木垒县', 3, '652328', '6523', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6527', '博尔塔拉蒙古自治州', '博尔塔拉蒙古自治州', '博尔塔拉蒙古自治州', 2, '6527', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652701', '博乐市', '博乐市', '博乐市', 3, '652701', '6527', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652722', '精河县', '精河县', '精河县', 3, '652722', '6527', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652723', '温泉县', '温泉县', '温泉县', 3, '652723', '6527', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6528', '巴州', '巴州', '巴州', 2, '6528', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652801', '库尔勒市', '库尔勒市', '库尔勒市', 3, '652801', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652822', '轮台县', '轮台县', '轮台县', 3, '652822', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652823', '尉犁县', '尉犁县', '尉犁县', 3, '652823', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652824', '若羌县', '若羌县', '若羌县', 3, '652824', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652825', '且末县', '且末县', '且末县', 3, '652825', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652826', '焉耆县', '焉耆县', '焉耆县', 3, '652826', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652827', '和静县', '和静县', '和静县', 3, '652827', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652828', '和硕县', '和硕县', '和硕县', 3, '652828', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652829', '博湖县', '博湖县', '博湖县', 3, '652829', '6528', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6529', '阿克苏地区', '阿克苏地区', '阿克苏地区', 2, '6529', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652901', '阿克苏市', '阿克苏市', '阿克苏市', 3, '652901', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652922', '温宿县', '温宿县', '温宿县', 3, '652922', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652923', '库车县', '库车县', '库车县', 3, '652923', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652924', '沙雅县', '沙雅县', '沙雅县', 3, '652924', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652925', '新和县', '新和县', '新和县', 3, '652925', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652926', '拜城县', '拜城县', '拜城县', 3, '652926', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652927', '乌什县', '乌什县', '乌什县', 3, '652927', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652928', '阿瓦提县', '阿瓦提县', '阿瓦提县', 3, '652928', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('652929', '柯坪县', '柯坪县', '柯坪县', 3, '652929', '6529', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6530', '克州', '克州', '克州', 2, '6530', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653001', '阿图什市', '阿图什市', '阿图什市', 3, '653001', '6530', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653022', '阿克陶县', '阿克陶县', '阿克陶县', 3, '653022', '6530', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653023', '阿合奇县', '阿合奇县', '阿合奇县', 3, '653023', '6530', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653024', '乌秦', '乌秦', '乌秦', 3, '653024', '6530', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6531', '喀什地区', '喀什地区', '喀什地区', 2, '6531', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653101', '喀什市', '喀什市', '喀什市', 3, '653101', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653121', '疏附县', '疏附县', '疏附县', 3, '653121', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653122', '疏勒县', '疏勒县', '疏勒县', 3, '653122', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653123', '英吉沙县', '英吉沙县', '英吉沙县', 3, '653123', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653124', '泽普县', '泽普县', '泽普县', 3, '653124', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653125', '莎车县', '莎车县', '莎车县', 3, '653125', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653126', '叶城县', '叶城县', '叶城县', 3, '653126', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653127', '麦盖提县', '麦盖提县', '麦盖提县', 3, '653127', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653128', '岳普湖县', '岳普湖县', '岳普湖县', 3, '653128', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653129', '伽师县', '伽师县', '伽师县', 3, '653129', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653130', '巴楚县', '巴楚县', '巴楚县', 3, '653130', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653131', '塔什库尔干县', '塔什库尔干县', '塔什库尔干县', 3, '653131', '6531', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6532', '和田地区', '和田地区', '和田地区', 2, '6532', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653201', '和田市', '和田市', '和田市', 3, '653201', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653221', '和田县', '和田县', '和田县', 3, '653221', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653222', '墨玉县', '墨玉县', '墨玉县', 3, '653222', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653223', '皮山县', '皮山县', '皮山县', 3, '653223', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653224', '洛浦县', '洛浦县', '洛浦县', 3, '653224', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653225', '策勒县', '策勒县', '策勒县', 3, '653225', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653226', '于田县', '于田县', '于田县', 3, '653226', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('653227', '民丰县', '民丰县', '民丰县', 3, '653227', '6532', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6540', '伊犁州', '伊犁州', '伊犁州', 2, '6540', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654002', '伊宁市', '伊宁市', '伊宁市', 3, '654002', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654003', '奎屯市', '奎屯市', '奎屯市', 3, '654003', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654021', '伊宁县', '伊宁县', '伊宁县', 3, '654021', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654022', '察布查尔县', '察布查尔县', '察布查尔县', 3, '654022', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654023', '霍城县', '霍城县', '霍城县', 3, '654023', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654024', '巩留县', '巩留县', '巩留县', 3, '654024', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654025', '新源县', '新源县', '新源县', 3, '654025', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654026', '昭苏县', '昭苏县', '昭苏县', 3, '654026', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654027', '特克斯县', '特克斯县', '特克斯县', 3, '654027', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654028', '尼勒克县', '尼勒克县', '尼勒克县', 3, '654028', '6540', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6542', '塔城地区', '塔城地区', '塔城地区', 2, '6542', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654201', '塔城市', '塔城市', '塔城市', 3, '654201', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654202', '乌苏市', '乌苏市', '乌苏市', 3, '654202', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654221', '额敏县', '额敏县', '额敏县', 3, '654221', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654223', '沙湾县', '沙湾县', '沙湾县', 3, '654223', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654224', '托里县', '托里县', '托里县', 3, '654224', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654225', '裕民县', '裕民县', '裕民县', 3, '654225', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654226', '和布克赛尔蒙古自治县', '和布克赛尔蒙古自治县', '和布克赛尔蒙古自治县', 3, '654226', '6542', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6543', '阿勒泰地区', '阿勒泰地区', '阿勒泰地区', 2, '6543', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654301', '阿勒泰市', '阿勒泰市', '阿勒泰市', 3, '654301', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654321', '布尔津县', '布尔津县', '布尔津县', 3, '654321', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654322', '富蕴县', '富蕴县', '富蕴县', 3, '654322', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654323', '福海县', '福海县', '福海县', 3, '654323', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654324', '哈巴河县', '哈巴河县', '哈巴河县', 3, '654324', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654325', '青河县', '青河县', '青河县', 3, '654325', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('654326', '吉木乃县', '吉木乃县', '吉木乃县', 3, '654326', '6543', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6590', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', '省直辖区（虚拟编码）', 2, '6590', '65', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('659001', '石河子市', '石河子市', '石河子市', 3, '659001', '6590', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('659002', '阿拉尔市', '阿拉尔市', '阿拉尔市', 3, '659002', '6590', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('659003', '图木舒克市', '图木舒克市', '图木舒克市', 3, '659003', '6590', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('659004', '五家渠市', '五家渠市', '五家渠市', 3, '659004', '6590', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('66', '新疆兵团', '新疆兵团', '新疆兵团', 1, '66', NULL, NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6601', '农一师', '农一师', '农一师', 2, '6601', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660101', '一团', '一团', '一团', 3, '660101', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660102', '二团', '二团', '二团', 3, '660102', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660103', '三团', '三团', '三团', 3, '660103', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660104', '四团', '四团', '四团', 3, '660104', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660105', '五团', '五团', '五团', 3, '660105', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660106', '六团', '六团', '六团', 3, '660106', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660107', '七团', '七团', '七团', 3, '660107', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660108', '八团', '八团', '八团', 3, '660108', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660109', '九团', '九团', '九团', 3, '660109', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660110', '十团', '十团', '十团', 3, '660110', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660111', '十一团', '十一团', '十一团', 3, '660111', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660112', '十二团', '十二团', '十二团', 3, '660112', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660113', '十三团', '十三团', '十三团', 3, '660113', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660114', '十四团', '十四团', '十四团', 3, '660114', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660115', '十五团', '十五团', '十五团', 3, '660115', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660116', '十六团', '十六团', '十六团', 3, '660116', '6601', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6602', '农二师', '农二师', '农二师', 2, '6602', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660201', '二十一团', '二十一团', '二十一团', 3, '660201', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660202', '二十二团', '二十二团', '二十二团', 3, '660202', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660203', '二十三团', '二十三团', '二十三团', 3, '660203', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660204', '二十四团', '二十四团', '二十四团', 3, '660204', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660205', '二十五团', '二十五团', '二十五团', 3, '660205', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660206', '二十六团', '二十六团', '二十六团', 3, '660206', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660207', '二十七团', '二十七团', '二十七团', 3, '660207', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660208', '二十八团', '二十八团', '二十八团', 3, '660208', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660209', '二十九团', '二十九团', '二十九团', 3, '660209', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660210', '三十团', '三十团', '三十团', 3, '660210', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660211', '三十一团', '三十一团', '三十一团', 3, '660211', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660212', '三十二团', '三十二团', '三十二团', 3, '660212', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660213', '三十三团', '三十三团', '三十三团', 3, '660213', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660214', '三十四团', '三十四团', '三十四团', 3, '660214', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660215', '三十五团', '三十五团', '三十五团', 3, '660215', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660216', '三十六团', '三十六团', '三十六团', 3, '660216', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660217', '二二三团', '二二三团', '二二三团', 3, '660217', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660230', '金三角商贸集团公司', '金三角商贸集团公司', '金三角商贸集团公司', 3, '660230', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660231', '天宇公司', '天宇公司', '天宇公司', 3, '660231', '6602', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6603', '农三师', '农三师', '农三师', 2, '6603', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660301', '四十一团', '四十一团', '四十一团', 3, '660301', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660302', '四十二团', '四十二团', '四十二团', 3, '660302', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660303', '四十三团', '四十三团', '四十三团', 3, '660303', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660304', '四十四团', '四十四团', '四十四团', 3, '660304', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660305', '四十五团', '四十五团', '四十五团', 3, '660305', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660306', '四十六团', '四十六团', '四十六团', 3, '660306', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660307', '四十八团', '四十八团', '四十八团', 3, '660307', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660308', '四十九团', '四十九团', '四十九团', 3, '660308', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660309', '五十团', '五十团', '五十团', 3, '660309', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660310', '五十一团', '五十一团', '五十一团', 3, '660310', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660311', '五十二团', '五十二团', '五十二团', 3, '660311', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660312', '五十三团', '五十三团', '五十三团', 3, '660312', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660313', '伽师农场', '伽师农场', '伽师农场', 3, '660313', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660314', '东风农场', '东风农场', '东风农场', 3, '660314', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660315', '红旗农场', '红旗农场', '红旗农场', 3, '660315', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660317', '叶城农场', '叶城农场', '叶城农场', 3, '660317', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660318', '托云农场', '托云农场', '托云农场', 3, '660318', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660319', '工程团', '工程团', '工程团', 3, '660319', '6603', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6604', '农四师', '农四师', '农四师', 2, '6604', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660401', '六十一团', '六十一团', '六十一团', 3, '660401', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660402', '六十二团', '六十二团', '六十二团', 3, '660402', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660403', '六十三团', '六十三团', '六十三团', 3, '660403', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660404', '六十四团', '六十四团', '六十四团', 3, '660404', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660405', '六十五团', '六十五团', '六十五团', 3, '660405', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660406', '六十六团', '六十六团', '六十六团', 3, '660406', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660407', '六十七团', '六十七团', '六十七团', 3, '660407', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660408', '六十八团', '六十八团', '六十八团', 3, '660408', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660409', '六十九团', '六十九团', '六十九团', 3, '660409', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660410', '七十团', '七十团', '七十团', 3, '660410', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660411', '七十一团', '七十一团', '七十一团', 3, '660411', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660412', '七十二团', '七十二团', '七十二团', 3, '660412', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660413', '七十三团', '七十三团', '七十三团', 3, '660413', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660414', '七十四团', '七十四团', '七十四团', 3, '660414', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660415', '七十五团', '七十五团', '七十五团', 3, '660415', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660416', '七十六团', '七十六团', '七十六团', 3, '660416', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660417', '七十七团', '七十七团', '七十七团', 3, '660417', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660418', '七十八团', '七十八团', '七十八团', 3, '660418', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660419', '七十九团', '七十九团', '七十九团', 3, '660419', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660420', '拜什墩农场', '拜什墩农场', '拜什墩农场', 3, '660420', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660421', '粮繁场', '粮繁场', '粮繁场', 3, '660421', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660430', '县直辖村（虚拟编码）', '县直辖村（虚拟编码）', '县直辖村（虚拟编码）', 3, '660430', '6604', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6605', '农五师', '农五师', '农五师', 2, '6605', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660501', '八十一团', '八十一团', '八十一团', 3, '660501', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660502', '八十二团', '八十二团', '八十二团', 3, '660502', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660503', '八十三团', '八十三团', '八十三团', 3, '660503', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660504', '八十四团', '八十四团', '八十四团', 3, '660504', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660505', '八十五团', '八十五团', '八十五团', 3, '660505', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660506', '八十六团', '八十六团', '八十六团', 3, '660506', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660507', '八十七团', '八十七团', '八十七团', 3, '660507', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660508', '八十八团', '八十八团', '八十八团', 3, '660508', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660509', '八十九团', '八十九团', '八十九团', 3, '660509', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660510', '九十团', '九十团', '九十团', 3, '660510', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660511', '九十一团', '九十一团', '九十一团', 3, '660511', '6605', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6606', '农六师', '农六师', '农六师', 2, '6606', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660601', '一零一团', '一零一团', '一零一团', 3, '660601', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660602', '一零二团', '一零二团', '一零二团', 3, '660602', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660603', '一零三团', '一零三团', '一零三团', 3, '660603', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660604', '一零五团', '一零五团', '一零五团', 3, '660604', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660605', '一零六团', '一零六团', '一零六团', 3, '660605', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660606', '一零七团', '一零七团', '一零七团', 3, '660606', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660607', '一零八团', '一零八团', '一零八团', 3, '660607', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660608', '一零九团', '一零九团', '一零九团', 3, '660608', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660609', '一一零团', '一一零团', '一一零团', 3, '660609', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660610', '一一一团', '一一一团', '一一一团', 3, '660610', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660611', '芳草湖农场', '芳草湖农场', '芳草湖农场', 3, '660611', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660612', '新湖农场', '新湖农场', '新湖农场', 3, '660612', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660613', '军户农场', '军户农场', '军户农场', 3, '660613', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660614', '共青团农场', '共青团农场', '共青团农场', 3, '660614', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660615', '土墩子农场', '土墩子农场', '土墩子农场', 3, '660615', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660617', '红旗农场', '红旗农场', '红旗农场', 3, '660617', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660618', '奇台农场', '奇台农场', '奇台农场', 3, '660618', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660619', '北塔山牧场', '北塔山牧场', '北塔山牧场', 3, '660619', '6606', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6607', '农七师', '农七师', '农七师', 2, '6607', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660701', '一二三团', '一二三团', '一二三团', 3, '660701', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660702', '一二四团', '一二四团', '一二四团', 3, '660702', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660703', '一二五团', '一二五团', '一二五团', 3, '660703', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660704', '一二六团', '一二六团', '一二六团', 3, '660704', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660705', '一二八团', '一二八团', '一二八团', 3, '660705', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660706', '一二七团', '一二七团', '一二七团', 3, '660706', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660707', '一二九团', '一二九团', '一二九团', 3, '660707', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660708', '一三零团', '一三零团', '一三零团', 3, '660708', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660709', '一三一团', '一三一团', '一三一团', 3, '660709', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660710', '一三七团', '一三七团', '一三七团', 3, '660710', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660711', '九建', '九建', '九建', 3, '660711', '6607', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6608', '农八师', '农八师', '农八师', 2, '6608', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660801', '一二一团', '一二一团', '一二一团', 3, '660801', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660802', '一二二团', '一二二团', '一二二团', 3, '660802', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660803', '一三二团', '一三二团', '一三二团', 3, '660803', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660804', '一三三团', '一三三团', '一三三团', 3, '660804', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660805', '一三四团', '一三四团', '一三四团', 3, '660805', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660806', '一三五团', '一三五团', '一三五团', 3, '660806', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660807', '一三六团', '一三六团', '一三六团', 3, '660807', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660808', '一四一团', '一四一团', '一四一团', 3, '660808', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660809', '一四二团', '一四二团', '一四二团', 3, '660809', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660810', '一四三团', '一四三团', '一四三团', 3, '660810', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660811', '一四四团', '一四四团', '一四四团', 3, '660811', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660812', '石河子总场', '石河子总场', '石河子总场', 3, '660812', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660813', '一四七团', '一四七团', '一四七团', 3, '660813', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660814', '一四八团', '一四八团', '一四八团', 3, '660814', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660815', '一四九团', '一四九团', '一四九团', 3, '660815', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660816', '一五零团', '一五零团', '一五零团', 3, '660816', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660817', '一五一团', '一五一团', '一五一团', 3, '660817', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660818', '一五二团', '一五二团', '一五二团', 3, '660818', '6608', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6609', '农九师', '农九师', '农九师', 2, '6609', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660901', '一六一团', '一六一团', '一六一团', 3, '660901', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660902', '一六二团', '一六二团', '一六二团', 3, '660902', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660903', '一六三团', '一六三团', '一六三团', 3, '660903', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660904', '一六四团', '一六四团', '一六四团', 3, '660904', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660905', '一六五团', '一六五团', '一六五团', 3, '660905', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660906', '一六六团', '一六六团', '一六六团', 3, '660906', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660907', '一六七团', '一六七团', '一六七团', 3, '660907', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660908', '一六八团', '一六八团', '一六八团', 3, '660908', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660909', '一六九团', '一六九团', '一六九团', 3, '660909', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660910', '一七零团', '一七零团', '一七零团', 3, '660910', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('660911', '团结农场', '团结农场', '团结农场', 3, '660911', '6609', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6610', '农十师', '农十师', '农十师', 2, '6610', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661001', '一八一团', '一八一团', '一八一团', 3, '661001', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661002', '一八二团', '一八二团', '一八二团', 3, '661002', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661003', '一八三团', '一八三团', '一八三团', 3, '661003', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661004', '一八四团', '一八四团', '一八四团', 3, '661004', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661005', '一八五团', '一八五团', '一八五团', 3, '661005', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661006', '一八六团', '一八六团', '一八六团', 3, '661006', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661007', '一八七团', '一八七团', '一八七团', 3, '661007', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661008', '一八八团', '一八八团', '一八八团', 3, '661008', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661009', '一八九团', '一八九团', '一八九团', 3, '661009', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661010', '一九零团', '一九零团', '一九零团', 3, '661010', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661011', '青河农场', '青河农场', '青河农场', 3, '661011', '6610', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6611', '建工师', '建工师', '建工师', 2, '6611', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661104', '四团', '四团', '四团', 3, '661104', '6611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661105', '五团', '五团', '五团', 3, '661105', '6611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661106', '六团', '六团', '六团', 3, '661106', '6611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661107', '七团', '七团', '七团', 3, '661107', '6611', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6612', '农十二师', '农十二师', '农十二师', 2, '6612', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661201', '西山农场', '西山农场', '西山农场', 3, '661201', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661202', '一四团', '一四团', '一四团', 3, '661202', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661203', '头屯河农场', '头屯河农场', '头屯河农场', 3, '661203', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661204', '三坪农场', '三坪农场', '三坪农场', 3, '661204', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661205', '五一农场', '五一农场', '五一农场', 3, '661205', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661206', '养禽场', '养禽场', '养禽场', 3, '661206', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661207', '二二一团', '二二一团', '二二一团', 3, '661207', '6612', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6613', '农十三师', '农十三师', '农十三师', 2, '6613', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661301', '红星一场', '红星一场', '红星一场', 3, '661301', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661302', '红星二场', '红星二场', '红星二场', 3, '661302', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661303', '红星三场', '红星三场', '红星三场', 3, '661303', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661304', '红星四场', '红星四场', '红星四场', 3, '661304', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661305', '火箭农场', '火箭农场', '火箭农场', 3, '661305', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661306', '柳树泉农场', '柳树泉农场', '柳树泉农场', 3, '661306', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661307', '黄田农场', '黄田农场', '黄田农场', 3, '661307', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661308', '红山农场', '红山农场', '红山农场', 3, '661308', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661309', '红星一牧场', '红星一牧场', '红星一牧场', 3, '661309', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661310', '红星二牧场', '红星二牧场', '红星二牧场', 3, '661310', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661312', '淖毛湖农场', '淖毛湖农场', '淖毛湖农场', 3, '661312', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661330', '县直辖村（虚拟编码）', '县直辖村（虚拟编码）', '县直辖村（虚拟编码）', 3, '661330', '6613', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6614', '农十四师', '农十四师', '农十四师', 2, '6614', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661401', '皮山农场', '皮山农场', '皮山农场', 3, '661401', '6614', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661402', '四十七团', '四十七团', '四十七团', 3, '661402', '6614', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661403', '一牧场', '一牧场', '一牧场', 3, '661403', '6614', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('661404', '二二四团', '二二四团', '二二四团', 3, '661404', '6614', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('6620', '市直辖乡（虚拟编码）', '市直辖乡（虚拟编码）', '市直辖乡（虚拟编码）', 2, '6620', '66', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('662003', '石河子大学', '石河子大学', '石河子大学', 3, '662003', '6620', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('662004', '农科院', '农科院', '农科院', 3, '662004', '6620', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('662005', '塔里木农大', '塔里木农大', '塔里木农大', 3, '662005', '6620', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('662008', '二二二团', '二二二团', '二二二团', 3, '662008', '6620', NULL, NULL, '86');
INSERT INTO `xt_region` VALUES ('662030', '直辖单位', '直辖单位', '直辖单位', 3, '662030', '6620', NULL, NULL, '86');

-- ----------------------------
-- Table structure for xt_resources
-- ----------------------------
DROP TABLE IF EXISTS `xt_resources`;
CREATE TABLE `xt_resources`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源名称',
  `alias_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源别名',
  `res_type_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源类型（DICT)',
  `res_addr_type` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源所在分类（DICT)',
  `system_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在业务系统ID',
  `icon_path` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '图标路径',
  `path` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源路径',
  `description` varchar(1500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '描述',
  `level_code` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源层级编码',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `parent_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '父资源ID',
  `origin_sys_id` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '来源系统',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '资源' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_resources
-- ----------------------------
INSERT INTO `xt_resources` VALUES ('authMMaanger', '权限管理', '权限管理', 'SOURCE_WJJ', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xitongguanli', 'F', '', '', '2020-10-12 00:00:00', NULL, 9, NULL, 'nowsystem');
INSERT INTO `xt_resources` VALUES ('autoReplyConf', '公众号自动回复', '公众号自动回复', 'SOURCE_XIQX', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'msgUserWechatAction-autoReplyConf.do', '', '', '2020-09-01 00:00:00', NULL, 2, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('commonTypeManager', '类型管理', '类型管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-leixing', 'xtCommonType-manage.do', '通用类型管理', '', '2020-05-20 00:00:00', NULL, 2, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('dictManager', '系统字典', '系统字典', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xitongzidian', 'xtDict-manage.do', '系统字典', '000010000800001', '2020-05-20 00:00:00', NULL, 0, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('exportTemplate', '模板管理', '模板管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-moban', 'eptExportTemplateAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 3, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('flowInstance', '流程实例', '流程实例', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'workflow/flow/orderList', '', '6', '2020-07-06 09:24:59', NULL, NULL, 'workflowManger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('innerMsgList', '站内信管理', '站内信管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-zhanneixin', 'msgMessagesAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 9, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('MembersList', '用户管理', '', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-yonghuguanli-copy', 'ucUser-list.do', '', '00001000060000500002', '2020-05-20 00:00:00', NULL, 3, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('MembersList-add', 'MembersList-add', 'MembersList-add', 'SOURCE_DATA', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'MembersList-add', '', '', '2017-02-17 00:00:00', NULL, 6, 'orgmultiOrgType', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('MembersList-del', '删除用户权限', '删除用户权限', 'SOURCE_DATA', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'f', '', '', '2017-02-28 00:00:00', NULL, 4, 'orgmultiOrgType', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('MembersList-edit', '编辑用户权限', '编辑用户权限', 'SOURCE_DATA', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'f', '', '', '2017-02-28 00:00:00', NULL, 5, 'orgmultiOrgType', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('messagesRecordList', '消息管理', '消息管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xiaoxi', 'smsmsgMessagesRecordAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 8, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('multiOrgManager', '多机构管理', '多机构管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-jigouguanli', 'orgOrgAction-multiOrgManager.do', '', '', '2020-05-20 00:00:00', NULL, 2, 'org-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('myundoList', '我的待办', '我的待办', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'workflow/task/currentActiveList', '', '', '2020-07-06 09:24:55', NULL, NULL, 'workflowManger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('my_api_list', '我的API接口', '我的API接口', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-nav', 'abApiInvokerAction-mylist.do', '', '', '2019-12-27 00:00:00', NULL, 1, 'checkTask', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('NewsManager01', '新闻管理', '新闻管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xinwenguanli', 'newsNewsAction-manager.do', '', '', '2020-05-20 00:00:00', NULL, 8, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('noStructDbConfig', 'API接口任务', 'API接口任务', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-nav', 'abApiInvokerAction-list.do', '', '', '2019-12-13 00:00:00', NULL, 0, 'processMan', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('operateLogManager', '操作日志', '操作日志', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'blOperateLogAction-list.do', '', '', '2016-11-29 00:00:00', NULL, 8, 'CIRCLEMANAGE', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('operateLogManager1', '操作日志', '操作日志', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xitongrizhi', 'blOperateLogAction-list.do', '', '', '2020-05-21 00:00:00', NULL, 9, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('org-manager', '机构管理', '机构管理', 'SOURCE_WJJ', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-yunpingtai_jigouguanli', '9', '', '000010000600003', '2020-05-19 00:00:00', NULL, 9, NULL, 'nowsystem');
INSERT INTO `xt_resources` VALUES ('orgmultiOrgType', '机构用户管理', '机构用户管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-jigouyonghu', 'orgOrgAction-orgusermanage.do', '', '00001000060000300003', '2020-05-21 00:00:00', NULL, 3, 'org-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('orgOrgmultiOrgType', '多机构查看', '多机构查看', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-jigouchakan', 'orgOrgAction-multiOrgTypeview.do', '', '', '2020-05-20 00:00:00', NULL, 8, 'org-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('publicServiceManger', '发布服务管理', '发布服务管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-nav', 'interPublicService-manage.do', NULL, NULL, NULL, NULL, 3, 'interfaceManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('qrCodeConfig', '二维码管理', '二维码管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-qrcode', 'xqrQrcodesAction-manage.do', '', '', '2020-05-29 00:00:00', NULL, 10, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('RegionList', '省市县管理', 'RegionList', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-shengshiqu', 'ucRegionAction-list.do', '省市县管理', '000010000800002', '2020-05-20 00:00:00', NULL, 6, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('remoteFoldTask', '数据库监控任务', '数据库监控任务', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-nav', 'abDbMonitorAction-list.do', '', '', '2019-12-13 00:00:00', NULL, 3, 'processMan', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('resList', '资源列表', '资源列表', 'SOURCE_DATA', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-ziyuanliebiao-weidianliang', 'ucResources-list.do', '资源列表', '00001000060000200003', '2020-05-29 00:00:00', NULL, 0, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('resourceManager', '资源管理', '资源管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-ziyuanguanli', 'ucResources-resourceManager.do', 'resourceManager', '00001000060000200004', '2020-05-20 00:00:00', NULL, 1, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('sendWechatNews', '发送图文消息', '发送图文消息', 'SOURCE_XIQX', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'msgWechatMenuAction-sendNews.do', '', '', '2020-09-01 00:00:00', NULL, 5, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('shareRecord-list', '分享记录列表', '分享记录列表', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-fenxiangjilu', 'msgShareRecordAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 7, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('sss', '角色管理', '角色管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-yonghuzuguanli', 'ucRoleAction-chooseRoletype.do', '', '', '2020-05-20 00:00:00', NULL, 2, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('system-manager', '系统管理', '系统管理', 'SOURCE_WJJ', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xitongguanli', '1', '', '000010000600001', '2020-05-22 00:00:00', NULL, 8, NULL, 'nowsystem');
INSERT INTO `xt_resources` VALUES ('SystemConfigList', '系统配置', '', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-nav', 'sysConfigAction-list.do', '', '00001000060000100002', '2020-06-11 00:00:00', NULL, 1, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('systemModuleManager', '系统管理', '系统管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-HGxitongmokuai', 'sysSystemAction-manager.do', '', '', '2020-05-29 00:00:00', NULL, 6, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('timingManager', '定时管理', '定时管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-dingshi', 'schedulerAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 5, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('ToDealList', '统一待办', '统一待办', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-daibanguanli', 'toDeal/list', '', '00001000060000100002', '2020-05-29 00:00:00', NULL, 4, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('USERBYPOSITION', '岗位用户查看', '', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-gangwei', 'ucUserAction-positionU.do', '', '', '2020-05-20 00:00:00', NULL, 1, 'org-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('userGroup', '用户组管理', '', 'SOURCE_WJJ', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-yonghuzuguanli1', 'ucGroup-list.do', '', '000010000600006', '2020-05-20 00:00:00', '40288193535929d2015359784df70006', 7, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('userUndoList', '所有待办', '所有待办', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'workflow/process/userList', '', '', '2020-07-06 09:24:43', NULL, NULL, 'workflowManger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('versionManager', '版本管理', '版本管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-banben', 'vsAppVersionAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 7, 'system-manager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('wechatManager', '消息管理', '消息管理', 'SOURCE_WJJ', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-weixin', '1', 'http://localhost:8080/chain-main/uums/jsp/res/resourcesInput.jsp?type=1#', '', '2020-06-11 00:00:00', NULL, 18, NULL, 'nowsystem');
INSERT INTO `xt_resources` VALUES ('weChatNumList', '公众号管理', '公众号管理', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-weixingongzhonghaoguanli', 'msgWechatMenuAction-weChatNumList.do', '', '', '2020-05-20 00:00:00', NULL, 0, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('weChatNumUserList', '公众号用户列表', '公众号用户列表', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-yonghuliebiao', 'msgAttentionAction-list.do', '', '', '2020-05-20 00:00:00', NULL, 6, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('wechatTemplateInput', '发送模板消息', '发送模板消息', 'SOURCE_XIQX', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-yifasongxiaoxi', 'smsmsgMessagesRecordAction-wxTemplateInput.do', '', '', '2020-09-01 00:00:00', NULL, 4, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('welcomePage', '首页', '首页', 'SOURCE_DATA', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-shouye', 'admin/index.jsp', '', '111', '2020-06-11 00:00:00', NULL, 5, 'authMMaanger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('workflowmanager', '工作流设计', '工作流设计', 'SOURCE_YM', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'wf/processList.jsp', '', '', '2020-07-06 09:24:36', NULL, 1, 'workflowManger', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('workflowManger', '流程管理', '流程管理', 'SOURCE_WJJ', 'RESADDRTYPE_ADNUB', 'nowsystem', 'icon-xitongguanli', 'f', '', '', '2020-10-12 00:00:00', NULL, 50, NULL, 'nowsystem');
INSERT INTO `xt_resources` VALUES ('wxInput', '发送微信消息', '发送微信消息', 'SOURCE_XIQX', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'smsmsgMessagesRecordAction-input.do', '', '', '2020-09-01 00:00:00', NULL, 3, 'wechatManager', 'nowsystem');
INSERT INTO `xt_resources` VALUES ('wxMenu', '公众号菜单定制', '公众号菜单定制', 'SOURCE_XIQX', 'RESADDRTYPE_ADNUB', 'nowsystem', '', 'msgWechatMenuAction-list.do', '', '', '2020-09-01 00:00:00', NULL, 1, 'wechatManager', 'nowsystem');

-- ----------------------------
-- Table structure for xt_role
-- ----------------------------
DROP TABLE IF EXISTS `xt_role`;
CREATE TABLE `xt_role`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '名称',
  `role_type_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色分类id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_role_role_type_id_xt_role_t`(`role_type_id`) USING BTREE,
  CONSTRAINT `xt_role_ibfk_1` FOREIGN KEY (`role_type_id`) REFERENCES `xt_role_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_role_ibfk_2` FOREIGN KEY (`role_type_id`) REFERENCES `xt_role_type` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_role
-- ----------------------------
INSERT INTO `xt_role` VALUES ('002', '系统管理员', '001', NULL, NULL, NULL);
INSERT INTO `xt_role` VALUES ('003', '审查专家', '001', NULL, NULL, NULL);
INSERT INTO `xt_role` VALUES ('004', '市级管理员', '001', '2017-07-30 00:00:00', 'superadmin', NULL);
INSERT INTO `xt_role` VALUES ('role001', '角色一号', '002', '2020-04-03 09:52:41', 'admin', NULL);
INSERT INTO `xt_role` VALUES ('yc001', '市场管理员', '001', '2017-08-07 00:00:00', 'ycadmin', NULL);

-- ----------------------------
-- Table structure for xt_role_group
-- ----------------------------
DROP TABLE IF EXISTS `xt_role_group`;
CREATE TABLE `xt_role_group`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色ID',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `group_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户组ID',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_role_group_role_id_xt_role_`(`role_id`) USING BTREE,
  INDEX `xt_role_group_group_id_xt_grou`(`group_id`) USING BTREE,
  CONSTRAINT `xt_role_group_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `xt_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_role_group_ibfk_2` FOREIGN KEY (`group_id`) REFERENCES `xt_group` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_role_group_ibfk_3` FOREIGN KEY (`group_id`) REFERENCES `xt_group` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_role_group_ibfk_4` FOREIGN KEY (`role_id`) REFERENCES `xt_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色-用户组' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_role_group
-- ----------------------------
INSERT INTO `xt_role_group` VALUES ('29f8b9dde4224a8e836c6c6e2261927f', '002', '2020-08-24 16:57:03', NULL, '402880ea70382c5d0170382cb4190001');
INSERT INTO `xt_role_group` VALUES ('92d22ae628d3437f929c72ef2d907368', '002', '2020-08-24 16:57:03', NULL, 'f323fd3d44dc4b309600cdf58a873a8f');

-- ----------------------------
-- Table structure for xt_role_resources
-- ----------------------------
DROP TABLE IF EXISTS `xt_role_resources`;
CREATE TABLE `xt_role_resources`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色Id',
  `resources_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_role_resources_role_id_xt_r`(`role_id`) USING BTREE,
  INDEX `xt_role_resources_resources_id`(`resources_id`) USING BTREE,
  CONSTRAINT `xt_role_resources_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `xt_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_role_resources_ibfk_2` FOREIGN KEY (`role_id`) REFERENCES `xt_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色-资源' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_role_resources
-- ----------------------------
INSERT INTO `xt_role_resources` VALUES ('00802591aa794a848066040c49115dd1', '002', 'orgmultiOrgType', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('02d2393d41fe4c38aa68485981a6f299', '002', 'wechatManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('1d38711bc8eb4e958e8387ff5f8d8679', '002', 'resourceManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('23ef6306f7af4479b95b249ad3caaa0c', '002', 'weChatNumUserList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('394e06fcef81485a9fb40ac7a6b8e37f', '002', 'workflowManger', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('3abb6b990d894878ac484ba39a752ccf', '002', 'versionManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('3ca6a6d971904ba0b45d95e989c4a0a5', '002', 'USERBYPOSITION', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('3d4ec0315cf746169b29407cd22cee1e', '002', 'sendWechatNews', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('40fb06f861b440ef81268fcc810bdac3', '002', 'shareRecord-list', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('45505917175f4dd2be6b7494606af0fd', '002', 'MembersList-edit', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('471c834141c0455fb32b84d71827d2e8', '002', 'MembersList-del', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('496393c49aa94c40964f696565c31f12', 'role001', 'cellReportTemplate', '2020-06-10 09:51:18', NULL);
INSERT INTO `xt_role_resources` VALUES ('4f274e411b7743448cdb3289d9f6bb6a', '002', 'userGroup', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('5646568edba6492abd4bb6bccc27a57e', '002', 'autoReplyConf', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('57213bccb30b42fca0c21c2b7913792b', '002', 'system-manager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('57a81c13153d4b979657a4b7420446bc', '002', 'wxMenu', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('58a3c52ce15f47479dd6f2da58abf59a', '002', 'sss', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('5c1758dfe08243a298f717c1d30a643f', '002', 'SystemConfigList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('5e2a76520e394240a2d94311c1c083e8', '002', 'RegionList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('5eb4260ee5924d0bad3f09874c4ecd6c', '002', 'cellReportTemplate', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('634a94b3aa814bd6949496f790cd2b86', '002', 'wechatTemplateInput', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('652eef4083de4a5fb9dd97ebd98ed689', '002', 'workflowmanager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('6547803e95eb4ef2b606aee9660ed5dd', '002', 'innerMsgList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('68d76b3a3df041ebb8a46c0880868b5e', 'role001', 'wxInput', '2020-06-10 09:51:19', NULL);
INSERT INTO `xt_role_resources` VALUES ('73965b1978f54cab89db800208cb957a', '002', 'ToDealList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('7573d70a867d4ad3987703c32cebde0f', '002', 'dictManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('77fb5b6caa8347499ee277055a16beb0', '002', 'NewsManager01', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('79e3c1d10c2e4202a9befcff52cbeef2', '002', 'authMMaanger', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('8694f903ef094034bbfdba08d47d9eb0', 'role001', 'sendWechatNews', '2020-06-10 09:51:19', NULL);
INSERT INTO `xt_role_resources` VALUES ('8869cae3fe6f477bb441b3e7fef23ec9', '002', 'MembersList-add', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('97ffbe98616842919031ae4466e7bdfe', '002', 'welcomePage', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('9e53d3f49de54a2eb73e97d5991f6073', '002', 'multiOrgManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('a217735c0a92408da843ae1ae55063a0', '002', 'resList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('a711227a0d44402fbb546c678bac7694', 'role001', 'wxMenu', '2020-06-10 09:51:18', NULL);
INSERT INTO `xt_role_resources` VALUES ('a756fbc5fc0a4b84a43ae57f97d5663a', '002', 'qrCodeConfig', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('b0c4755d6ef34aec9eeae8eba9899d0d', '002', 'org-manager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('b393120b195943db99651938f7138e21', '002', 'myundoList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('b6a5bd40ba62443b99cd28cfcc5239cb', 'role001', 'autoReplyConf', '2020-06-10 09:51:18', NULL);
INSERT INTO `xt_role_resources` VALUES ('b90b5820d0a54d2da125419db1762810', 'role001', 'weChatNumUserList', '2020-06-10 09:51:20', NULL);
INSERT INTO `xt_role_resources` VALUES ('b9cb5e4ef0354cfe908f5c9dfc59e7cc', '002', 'userUndoList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('bc0e87b4cfb044fea438b35871a5a443', 'role001', 'weChatNumList', '2020-06-10 09:51:18', NULL);
INSERT INTO `xt_role_resources` VALUES ('c692ef8d32564d85b2499311461f3d14', '002', 'weChatNumList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('c74aba96f26f4465854f93ef7dc98e4d', 'role001', 'wechatTemplateInput', '2020-06-10 09:51:19', NULL);
INSERT INTO `xt_role_resources` VALUES ('c7b46baf1fe84321902587bbce3f7c2a', '002', 'exportTemplate', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('cb9d5217000d42d48ca9b87176a6eab2', '002', 'operateLogManager1', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('cbb3885b48d14033b0092423ad4c26c0', 'role001', 'wechatManager', '2020-06-10 09:51:18', NULL);
INSERT INTO `xt_role_resources` VALUES ('d06447bb29b34fcdb1b558a230e8d525', '002', 'flowInstance', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('d1d4bc98972b4da0996e171efb002378', '002', 'timingManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('d328fc948de3492da8929abcc7f2bc30', 'role001', 'shareRecord-list', '2020-06-10 09:51:20', NULL);
INSERT INTO `xt_role_resources` VALUES ('d5c1e5bd35f84028a27cc5af623d5c8e', '002', 'commonTypeManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('eab1659aff01412dbffe928766bcd5bf', '002', 'orgOrgmultiOrgType', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f430338', '004', 'checkTask', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f52033a', '004', 'checkMonitorList', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f62033b', '004', 'taskFinish', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f71033d', '004', 'staticsReport', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f71033e', '004', 'passPage', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f81033f', '004', 'enterprisedispatch', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59f910342', '004', 'typeCategoryManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fb00345', '004', 'newsManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fb00346', '004', 'system-manager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fc00347', '004', 'dictManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fc00348', '004', 'SystemConfigList', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fcf034a', '004', 'orgmultiOrgType', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fdf034b', '004', 'MembersList-del', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fee034c', '004', 'MembersList-edit', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59fee034d', '004', 'MembersList-add', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab59ffe034e', '004', 'resourceManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbab5a00e0350', '004', 'sss', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1502570383', '003', 'checkTask', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc63d0387', 'yc001', 'typeCategoryManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc64d038a', 'yc001', 'newsManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc65d038b', 'yc001', 'system-manager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc65d038c', 'yc001', 'dictManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc66c038d', 'yc001', 'SystemConfigList', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc67c038f', 'yc001', 'orgmultiOrgType', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc67c0390', 'yc001', 'MembersList-del', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc68c0391', 'yc001', 'MembersList-edit', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc68c0392', 'yc001', 'MembersList-add', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc69b0393', 'yc001', 'resourceManager', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('efcb52155d99613c015dbb1fc6ab0395', 'yc001', 'sss', '2017-08-07 00:00:00', NULL);
INSERT INTO `xt_role_resources` VALUES ('f751d1a6c11b4b91a70a560b184a4d7c', '002', 'wxInput', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('fab88c3c22b2492a967857b0707146f7', '002', 'MembersList', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('fb990d0bf8af4bc59208fd3f090a9877', '002', 'systemModuleManager', '2020-08-27 16:58:46', NULL);
INSERT INTO `xt_role_resources` VALUES ('fe65bd8a7a6f466ea21119512f1b6157', '002', 'messagesRecordList', '2020-08-27 16:58:46', NULL);

-- ----------------------------
-- Table structure for xt_role_type
-- ----------------------------
DROP TABLE IF EXISTS `xt_role_type`;
CREATE TABLE `xt_role_type`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分类名称',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `system_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所属系统ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_role_type
-- ----------------------------
INSERT INTO `xt_role_type` VALUES ('001', '默认分类', NULL, NULL, 'nowsystem');
INSERT INTO `xt_role_type` VALUES ('002', '消息中心', NULL, NULL, 'msgs');
INSERT INTO `xt_role_type` VALUES ('ess', 'ddd', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for xt_scan_record
-- ----------------------------
DROP TABLE IF EXISTS `xt_scan_record`;
CREATE TABLE `xt_scan_record`  (
  `ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL,
  `ACTUAL_ADDR` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `CREATE_TIME` datetime(0) DEFAULT NULL,
  `CREATE_USER` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `IP` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPER_PROCESS` varchar(4000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_ADDR` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_DEVICE` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_PHONE` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `OPERATE_TIME` datetime(0) DEFAULT NULL,
  `SORTED_NUM` int(11) DEFAULT NULL,
  `USER_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  `QRCODE_ID` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '扫描记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_share_record
-- ----------------------------
DROP TABLE IF EXISTS `xt_share_record`;
CREATE TABLE `xt_share_record`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `user_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `open_code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `attention_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `create_time` datetime(0) DEFAULT NULL,
  `view_url` varchar(1024) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_share_record
-- ----------------------------
INSERT INTO `xt_share_record` VALUES ('081d618a1b8d4410b829e1411a301c17', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-20 14:58:49', 'http://rdweixin.jxdevelop.com/workflow/flow/dailyTask/historyList?null');
INSERT INTO `xt_share_record` VALUES ('1358bf6aae044c9cadadde4bb135e033', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-04-30 15:24:05', 'https://oa.jxfxkj.com/wui/index.html?logintype=1&_key=3r6nk2');
INSERT INTO `xt_share_record` VALUES ('18973765986643ec9666686bc5964c6e', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-28 15:08:07', 'http://rdweixin.jxdevelop.com/wechat/xtGather/toDealList?null');
INSERT INTO `xt_share_record` VALUES ('1f5e9c1f6bd4495e8f9cd5df0e099128', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-04-30 15:24:24', 'http://rdweixin.jxdevelop.com/wechat/wechat-detail.do');
INSERT INTO `xt_share_record` VALUES ('4d0456270a964f8fa60d63860c15a36d', 'a22edfca51c341a8adf708fabc90af36', 'qyweixin2020token', 'ww0ab729640fbaad0dWuXiangWen', '2020-05-12 15:45:53', 'http://rdweixin.jxdevelop.com/wechat/wechat-detail.do?commonTypeCode=qyweixin2020token');
INSERT INTO `xt_share_record` VALUES ('5cbf771ab4a2417299caf5b167454a69', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-28 14:35:14', 'http://rdweixin.jxdevelop.com/wechat/xtGather/xtGatherInput?id=aa2e189ca76440ab9a6d7c9ea1c4bcb2');
INSERT INTO `xt_share_record` VALUES ('978ed63d052443f6a6059fe907c6b3ef', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-28 15:17:45', 'http://rdweixin.jxdevelop.com/wechat/xtGather/toDealList?userId=a22edfca51c341a8adf708fabc90af36');
INSERT INTO `xt_share_record` VALUES ('b5e729a23ff04417b276fc08a0cb6a53', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-06 09:01:35', 'http://rdweixin.jxdevelop.com/workflow/flow/dailyTask/taskApproval?processId=9026287ed5a049d498ce9eb3870f9ccd');
INSERT INTO `xt_share_record` VALUES ('b70a7e0fb163475fa955e57308639245', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-27 16:40:11', 'http://rdweixin.jxdevelop.com/wechat/xtGather/toDealList');
INSERT INTO `xt_share_record` VALUES ('bb40fd554dfc42e79831c68eeaf76211', 'a22edfca51c341a8adf708fabc90af36', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-08-05 16:06:18', 'http://rdweixin.jxdevelop.com/workflow/flow/dailyTask/taskList?null');

-- ----------------------------
-- Table structure for xt_spec_values
-- ----------------------------
DROP TABLE IF EXISTS `xt_spec_values`;
CREATE TABLE `xt_spec_values`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `attr_code` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '属性code',
  `attr_name` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '属性名',
  `attr_val` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '属性值',
  `version_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '品牌型号Id',
  `ext_config_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '扩展属性Id',
  `remarks` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '备注',
  `creator` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建日期',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_spec_values_version_id_xt_b`(`version_id`) USING BTREE,
  INDEX `xt_spec_values_ext_config_id_x`(`ext_config_id`) USING BTREE,
  CONSTRAINT `xt_spec_values_ibfk_1` FOREIGN KEY (`ext_config_id`) REFERENCES `xt_ext_config` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_spec_values_ibfk_2` FOREIGN KEY (`version_id`) REFERENCES `xt_brand_version` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_spec_values_ibfk_3` FOREIGN KEY (`ext_config_id`) REFERENCES `xt_ext_config` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_spec_values_ibfk_4` FOREIGN KEY (`version_id`) REFERENCES `xt_brand_version` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '型号规格值(常见默认值)' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_system
-- ----------------------------
DROP TABLE IF EXISTS `xt_system`;
CREATE TABLE `xt_system`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '系统编码',
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '系统名称',
  `url_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'HTTP路径',
  `context_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '上下文路径',
  `icon_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '图标路径',
  `description` varchar(1500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '系统描述',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `pid` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '父节点',
  `encrypt_way` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '加密类',
  `defaulted` int(11) DEFAULT NULL COMMENT '是否默认',
  `ip` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'IP',
  `ports` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '端口',
  `token` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '令牌',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '业务系统' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_system
-- ----------------------------
INSERT INTO `xt_system` VALUES ('msgs', '统一消息中心', 'eptExportTemplateAction-list.do', '', 'icon-moban', '', '2016-07-01 13:41:16', NULL, NULL, '', 'SYSENCRYPT_MD5DEFAULT', 0, '', '', '');
INSERT INTO `xt_system` VALUES ('nowsystem', '当前系统', '', '', '2', '当前系统', NULL, NULL, NULL, '', 'SYSENCRYPT_MD5DEFAULT', 1, '', '', NULL);

-- ----------------------------
-- Table structure for xt_task
-- ----------------------------
DROP TABLE IF EXISTS `xt_task`;
CREATE TABLE `xt_task`  (
  `ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '标题',
  `USER_ID` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '任务创建人id',
  `TASK_STATUS` varchar(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '任务审核状态 0待审核 1审核通过 2审核不通过',
  `TO_USER_ID` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '任务受理人',
  `TO_USER_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '任务受理人名称',
  `TEMPLATE_ID` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '模版id',
  `CREATE_DATE_TIME` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `CREATOR` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '创建人',
  `MODIFIER` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT ' 修改人',
  `MODIFY_DATE_TIME` datetime(0) DEFAULT NULL COMMENT ' 修改时间',
  `DEL_FLAG` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '逻辑删除 0正常 1删除',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_task
-- ----------------------------
INSERT INTO `xt_task` VALUES ('0303b3c52d4e45a78060d42bd3959f41', '工作任务-202007101053041', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:53:42', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('1bfeec4dacc54a178be7cb196f44b8b2', '工作任务-202007101435005', '40288193535929d2015359784df70006', '2', 'a22edfca51c341a8adf708fabc90af36', '向之礼', '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 14:35:06', 'admin', '123456', '2020-07-10 16:31:37', '0');
INSERT INTO `xt_task` VALUES ('1e6402be73d1447fa67a71accce070d1', '工作任务-202007101045035', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:45:36', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('202172f51b5a42b88272b640c29802af', '工作任务-202008251641053', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-08-25 16:41:53', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('24c2ccad0f79471682de76ff8164ac41', '工作任务-202007101033033', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:33:33', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('2861354000e4484d9c85af21d1aa321b', '工作任务-202008241459002', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-08-24 14:59:03', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('3811610336234ed28098b3f415fe79c0', '工作任务-202007101050007', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:50:08', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('435d670340e14d62961b5136ca0ecf2a', '工作任务-202007101047000', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:47:01', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('4b35b47a57f64f3ba01a4240620d9bd2', '工作任务-202007101636029', 'a22edfca51c341a8adf708fabc90af36', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 16:36:53', '123456', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('5d8c18c8147f4ca982b220250de70788', '工作任务-202007291405029', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-29 14:05:29', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('6129fef478204127b19f98d9a60d3936', '工作任务-202007101633042', 'a22edfca51c341a8adf708fabc90af36', '1', '10015230', '唐雪花', '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 16:33:43', '123456', '123456', '2020-07-10 16:35:38', '0');
INSERT INTO `xt_task` VALUES ('7bf67ca9edf44331a415e146bdfa453f', '工作任务-202007101059031', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:59:32', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('7c3b1ebbb9cb455cbe2f990ed8b00b6c', '工作任务-202007101045013', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:45:13', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('822568d801314039b2d3ebb3efd4b9c5', '工作任务-202007101045051', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:45:51', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('82b90e88909d402686e6b62abd890117', '工作任务-202007101415002', '40288193535929d2015359784df70006', '0', '10015228', NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 14:15:03', 'admin', 'admin', '2020-07-10 14:16:39', '1');
INSERT INTO `xt_task` VALUES ('8e4feeafd5f04b41b0161bb9e6e9aa4a', '工作任务-202008241456045', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-08-24 14:56:45', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('a1b7aa7f2661417d88977ff5657fc8cf', '工作任务-202007101045025', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:45:26', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('bd9fdd10b0224876935790494a7c8f72', '工作任务-202008241456021', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-08-24 14:56:21', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('bf8881d3f4b5447a9fb06672efb37bf0', '工作任务-202007101053001', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:53:01', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('cc5fa5da665f48d9a3a0bac5301984da', '工作任务-202008241458042', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-08-24 14:58:42', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('cd8d6207a2254621b6314bff0da5648e', '工作任务-202007101044019', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:44:20', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('d4e7365c358847e88836150c404d6a5c', '工作任务-202008241457034', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-08-24 14:57:34', '管理员', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('dc90d79cf55c42288d7e4219e719365d', '工作任务-202007101038035', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:38:35', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('de0b49666e504ab0a46cdcccd0f831da', '工作任务-202007101019013', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:19:14', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('f700e000a3784714abed195b8b4c3741', '工作任务-202007101046005', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:46:05', 'admin', NULL, NULL, '1');
INSERT INTO `xt_task` VALUES ('fb8adf327c2b4135b56fc29d0da62911', '工作任务-202007101020005', '40288193535929d2015359784df70006', '0', NULL, NULL, '16bc50a940024fd7ae66e65501c62dec', '2020-07-10 10:20:06', 'admin', NULL, NULL, '1');

-- ----------------------------
-- Table structure for xt_to_deal
-- ----------------------------
DROP TABLE IF EXISTS `xt_to_deal`;
CREATE TABLE `xt_to_deal`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `system_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '第三方系统id',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '待办事项名称',
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '待办事项描述',
  `url` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '第三方系统待办事项详情url',
  `user_id` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '待办用户id',
  `status` int(11) DEFAULT NULL COMMENT '待办状态 0 未处理 1 已处理',
  `deal_time` datetime(0) DEFAULT NULL COMMENT '处理时间',
  `dead_time` datetime(0) DEFAULT NULL COMMENT '截止时间 ',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '待办事项表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_to_deal
-- ----------------------------
INSERT INTO `xt_to_deal` VALUES ('466d642491fc4986b101555b883ae0b5', 'nowsystem', 'test', '111', 'http://localhost:8020/client/test', 'a22edfca51c341a8adf708fabc90af36', 2, '2020-05-25 12:27:55', '2020-05-20 09:09:28', '2020-05-19 16:49:16', 'admin');
INSERT INTO `xt_to_deal` VALUES ('98253a59452d4c41976670a5254f0623', 'msgs', '1111', '                        555', '222', '444', 2, '2020-05-25 12:27:59', '2020-05-20 09:15:26', '2020-05-19 16:50:16', 'admin');

-- ----------------------------
-- Table structure for xt_user
-- ----------------------------
DROP TABLE IF EXISTS `xt_user`;
CREATE TABLE `xt_user`  (
  `id` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '员工编码',
  `region_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在区划id',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '姓名',
  `nick_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '昵称',
  `login_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '登录名',
  `password` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '登录密码',
  `pingyin_name` varchar(150) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '姓名拼音',
  `head_icon` varchar(150) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '头像(附件的Id)',
  `native_place` varchar(150) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '籍贯',
  `national` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '民族(DICT)',
  `card_num` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '身份证',
  `mobile_num` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '手机号码',
  `office_tel_num` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '办公电话',
  `email` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '工作邮箱',
  `weixin` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '微信号',
  `qq` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'QQ号',
  `work_address` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '工作地址',
  `sex` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '性别(DICT)',
  `birthday` datetime(0) DEFAULT NULL COMMENT '出生年月',
  `logic_delete` int(11) DEFAULT NULL COMMENT '逻辑删除',
  `descriptions` text CHARACTER SET utf8 COLLATE utf8_general_ci COMMENT '个人介绍',
  `regist_way` varchar(150) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '注册方式(DICT)',
  `regist_time` datetime(0) DEFAULT NULL COMMENT '注册时间',
  `regist_device` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '注册设备',
  `last_login_time` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '上次登录时间',
  `user_state` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户状态(DICT)',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `system_id` varchar(150) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '业务ID',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序号',
  `app_token` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT 'AppToken',
  `org_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在机构ID',
  `last_login_device` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '上次登录设备',
  `point` int(11) DEFAULT NULL COMMENT '总积分',
  `strength` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '战斗力',
  `plaf_pay_pwd` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '平台支付密码',
  `total_income` float DEFAULT NULL COMMENT '收入总金额',
  `total_outcom` float DEFAULT NULL COMMENT '支出总金额',
  `has_sync` int(11) DEFAULT NULL COMMENT '是否同步到用户中心',
  `job_num` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '工号',
  `sign_pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '头像的图片路径',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_user_region_id_xt_region_id`(`region_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_user
-- ----------------------------
INSERT INTO `xt_user` VALUES ('4028818a702e3b8601702e5349140001', '36', 'ee', '', '443', '4475076764ace734800c9081ffcd631d', '', NULL, '', '', '', '13543432332', '', '', '', '', '', 'SEX_WUMAN', NULL, NULL, '', NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2020-02-10 00:00:00', NULL, NULL, NULL, NULL, '001', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'rr', NULL);
INSERT INTO `xt_user` VALUES ('40288193535929d2015359784df70006', '36', '管理员', '管理员', 'admin', 'e10adc3949ba59abbe56e057f20f883e', '', '4028838b55ba53360155ba55b2d30000', '', '', '362526199404050812', '18296116606', '', '429897971@qq.com', '', '154875445536', '江西南昌', 'SEX_MAN', '2016-06-09 00:00:00', NULL, '测试8', NULL, NULL, NULL, 'Fri Oct 21 16:36:56 CST 2016', NULL, NULL, NULL, NULL, 34, '6F9EBAE46D86DEBF88A11CEEAADBFC3B', '001', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '', '/upload/2008201351174128340.jpg');
INSERT INTO `xt_user` VALUES ('402882e658a486300158a5366e8a00d7', '360102', '东湖区管理员', NULL, 'ncdhadmin', '21218cca77804d2ba1922c33e0151105', NULL, NULL, NULL, '', '', '13870665241', NULL, '', NULL, NULL, '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, 'Thu Dec 08 21:03:38 CST 2016', 'USERSTATE_NORMAL', '2016-11-27 00:00:00', NULL, NULL, NULL, '3166249630DB09C21FF59AB0E9BFE3F2', '360102', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '6579', NULL);
INSERT INTO `xt_user` VALUES ('402882e85824e48d015824ebb7c30003', '360103', '南昌西湖', NULL, 'ncxhadmin', '21218cca77804d2ba1922c33e0151105', NULL, NULL, NULL, 'NATIONAL_HANZU', '', '13708761234', NULL, 'lizhiwei@163.com', NULL, NULL, '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2016-11-02 00:00:00', NULL, NULL, NULL, NULL, '360103', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3241', NULL);
INSERT INTO `xt_user` VALUES ('402882e8586293a0015862b22b3e000c', '36', '黄翔', NULL, 'huangxiang', '21218cca77804d2ba1922c33e0151105', NULL, NULL, NULL, '', '', '13425421234', NULL, 'huangxiang@yahoo.com', NULL, NULL, '', 'SEX_WUMAN', NULL, NULL, '', NULL, NULL, NULL, 'Mon Nov 14 20:37:52 CST 2016', 'USERSTATE_NORMAL', '2016-11-14 00:00:00', NULL, NULL, NULL, 'E7AC92EE283E902E1C99ECB72E28DD4D', '001', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '1234', NULL);
INSERT INTO `xt_user` VALUES ('402882e8586293a0015862b2eadf000d', '36', '杨涛', NULL, 'yangtao', '96e79218965eb72c92a549dd5a330112', NULL, NULL, NULL, '', '', '13613234232', NULL, 'yangtao@163.com', NULL, NULL, '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, 'Sat Apr 08 21:52:47 CST 2017', 'USERSTATE_NORMAL', '2016-11-14 00:00:00', NULL, NULL, NULL, '2664790ED5F9C84F822CDFB237981757', '020110020', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3243', NULL);
INSERT INTO `xt_user` VALUES ('4028861a581f2eec01581f432c290002', NULL, '张三', '', 'zhangs', '21218cca77804d2ba1922c33e0151105', '', NULL, '', '', '', '13443533432', '', '', '', '', '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2016-11-01 00:00:00', NULL, NULL, NULL, NULL, '020110020', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '322', NULL);
INSERT INTO `xt_user` VALUES ('5a99e7f634374a1d9a26673df7a26d16', '', '', '', 'admin11', 'd9f22c1e695fd269c531f5716327a4ae', '', NULL, '', '', '', '15179133065', '', '', '', '', '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2020-07-17 10:07:44', NULL, NULL, NULL, NULL, '020110020', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '', '/upload/2007171007435708243.gif');
INSERT INTO `xt_user` VALUES ('5e4c83c55a45d412015a45efb95e0003', '36', '超级管理员', NULL, 'superadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, '', '', '13607002321', NULL, '', NULL, NULL, '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, 'Thu Feb 16 16:02:49 CST 2017', 'USERSTATE_NORMAL', '2017-02-16 00:00:00', NULL, NULL, NULL, 'F018F9C738B244826B7E9F59728BE21F', '001', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '1001', NULL);
INSERT INTO `xt_user` VALUES ('5e4c83c55a45d412015a4af07dd700b4', '36', '刘波平', NULL, 'liubp', '21218cca77804d2ba1922c33e0151105', NULL, NULL, NULL, '', '', '13979182358', NULL, '', NULL, NULL, '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, 'Mon Feb 27 19:07:02 CST 2017', 'USERSTATE_NORMAL', '2017-02-17 00:00:00', NULL, NULL, NULL, '274DC34E01D076144DAD9789B19CE2BF', '002', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '001', NULL);
INSERT INTO `xt_user` VALUES ('a22edfca51c341a8adf708fabc90af36', '', '向之礼', '向之礼', '123456', '96e79218965eb72c92a549dd5a330112', '', 'https://wx.qlogo.cn/mmopen/vi_32/DYAIOgq83eoHibcTjtJ60NFbFQAUG4bCl5Fk9giaAUXmYBfsuiaobAV60sY0NaF6XLIicazzl5zQ74EJzhlbDuFtNQ/132', '', '', '', '15179133068', '', '', 'oQjsa49_2wZ26CTKRgsbuqF1wdEo', '', '', 'SEX_MAN', NULL, NULL, '', NULL, NULL, NULL, NULL, NULL, '2020-04-29 16:47:01', NULL, NULL, NULL, NULL, '020110020', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '', '/upload/2008201511504272638.jpg');
INSERT INTO `xt_user` VALUES ('efcb52155d93ee86015d9406e3670001', '3604', '九江管理员', NULL, 'jjadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13612345678', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Tue Aug 01 00:00:22 CST 2017', 'USERSTATE_NORMAL', '2017-07-30 00:00:00', NULL, NULL, NULL, 'CD7BD661FDB2F3602BFB08BB2B5D802A', '360400', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3604001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d93ee86015d94082bd30002', '3610', '抚州管理员', NULL, 'fzadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13645631234', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-07-30 00:00:00', NULL, NULL, NULL, NULL, '361000', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d93ee86015d9408c49f0003', '3609', '宜春管理员', NULL, 'ycadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13678902345', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Sat Aug 05 18:01:18 CST 2017', 'USERSTATE_NORMAL', '2017-07-30 00:00:00', NULL, NULL, NULL, '0B1CA941389C400103CCAB7814A83956', '360900', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3605001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d93ee86015d9409a6240004', '3601', '南昌市管理员', NULL, 'ncadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13623455432', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Sun Jul 30 23:09:18 CST 2017', 'USERSTATE_NORMAL', '2017-07-30 00:00:00', NULL, NULL, NULL, '0C858DF702032F156A3DD35BBA00B8DC', '360100', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3601001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d93ee86015d993180da0063', '3602', '景德镇市管理员', NULL, 'jdzadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13412342345', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Mon Jul 31 23:33:59 CST 2017', 'USERSTATE_NORMAL', '2017-07-31 00:00:00', NULL, NULL, NULL, NULL, '360200', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3608001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dabc2b42900f3', '3607', '赣州市管理员', NULL, 'gzadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13544154012', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Fri Aug 04 16:08:45 CST 2017', 'USERSTATE_NORMAL', '2017-08-04 00:00:00', NULL, NULL, NULL, '3AA6246C75B7544F6950363DFAAC4829', '360700', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '36070001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dac2c65240110', '3608', '吉安市管理员', NULL, 'jaadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13456789110', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Fri Aug 04 16:00:56 CST 2017', 'USERSTATE_NORMAL', '2017-08-04 00:00:00', NULL, NULL, NULL, NULL, '360800', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '36080001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbab7c5610351', '3603', '萍乡市管理员', NULL, 'pxadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13303333331', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360300', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3603001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbab8d7320352', '360431', '共青城市管理员', NULL, 'gqcadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13111311030', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360482', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3604821', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbabd025b0353', '3605', '新余市管理员', NULL, 'xyadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13301001003', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360500', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3605002', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbabe49a30354', '3606', '鹰潭市管理员', NULL, 'ytadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '18010030001', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360600', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3606001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbabf421e0355', '360781', '瑞金市管理员', NULL, 'rjadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13901003001', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360781', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3607811', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbac044010356', '360829', '安福县管理员', NULL, 'afadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13112345678', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360829', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3608291', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbac152f40357', '360981', '丰城市管理员', NULL, 'fcadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13831112345', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Mon Aug 07 11:40:58 CST 2017', 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '360981', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3609811', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbac275230358', '361021', '南城县管理员', NULL, 'ncxadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13511001234', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, 'Mon Aug 07 11:39:21 CST 2017', 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '361021', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3610211', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbac331b10359', '3611', '上饶市管理员', NULL, 'sradmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13911131234', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '361100', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3611001', NULL);
INSERT INTO `xt_user` VALUES ('efcb52155d99613c015dbac41a5d035a', '361128', '鄱阳县管理员', NULL, 'pyadmin', '4475076764ace734800c9081ffcd631d', NULL, NULL, NULL, NULL, NULL, '13011031234', NULL, '', NULL, NULL, NULL, 'SEX_MAN', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'USERSTATE_NORMAL', '2017-08-07 00:00:00', NULL, NULL, NULL, NULL, '361128', NULL, NULL, NULL, NULL, NULL, NULL, NULL, '3611281', NULL);
INSERT INTO `xt_user` VALUES ('f65cd25513b64938a847cf24a7e4a994', NULL, NULL, 'admin', 'admin', '21218cca77804d2ba1922c33e0151105', NULL, NULL, NULL, NULL, NULL, '151791330678', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, '2020-05-25 17:28:57', NULL, '', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for xt_user_dispatch
-- ----------------------------
DROP TABLE IF EXISTS `xt_user_dispatch`;
CREATE TABLE `xt_user_dispatch`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `dispatch_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分发人ID',
  `system_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分发系统ID',
  `user_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分发用户ID',
  `dispatch_time` int(11) DEFAULT NULL COMMENT '分发时间',
  `state` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '分发状态(DICT)',
  `send_time` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '实际传送时间',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `country_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在国家Id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '分发记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_user_interesting
-- ----------------------------
DROP TABLE IF EXISTS `xt_user_interesting`;
CREATE TABLE `xt_user_interesting`  (
  `id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'id',
  `user_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户ID',
  `interest_id` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '兴趣ID',
  `interest_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '兴趣名称',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `country_id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '所在国家Id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '兴趣爱好关联' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_user_resources
-- ----------------------------
DROP TABLE IF EXISTS `xt_user_resources`;
CREATE TABLE `xt_user_resources`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编号',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户Id',
  `resource_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '资源Id',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_user_resources_user_id_xt_u`(`user_id`) USING BTREE,
  INDEX `xt_user_resources_resource_id_`(`resource_id`) USING BTREE,
  CONSTRAINT `xt_user_resources_ibfk_1` FOREIGN KEY (`resource_id`) REFERENCES `xt_resources` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_user_resources_ibfk_2` FOREIGN KEY (`resource_id`) REFERENCES `xt_resources` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_user_resources_ibfk_3` FOREIGN KEY (`user_id`) REFERENCES `xt_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户-资源' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for xt_user_role
-- ----------------------------
DROP TABLE IF EXISTS `xt_user_role`;
CREATE TABLE `xt_user_role`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '编码',
  `role_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色ID',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户Id',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `xt_user_role_role_id_xt_role_i`(`role_id`) USING BTREE,
  INDEX `xt_user_role_user_id_xt_user_i`(`user_id`) USING BTREE,
  CONSTRAINT `xt_user_role_ibfk_1` FOREIGN KEY (`role_id`) REFERENCES `xt_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_user_role_ibfk_2` FOREIGN KEY (`role_id`) REFERENCES `xt_role` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `xt_user_role_ibfk_3` FOREIGN KEY (`user_id`) REFERENCES `xt_user` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户-角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_user_role
-- ----------------------------
INSERT INTO `xt_user_role` VALUES ('0fb798584a1c421791e3839b9e813072', '002', '2020-07-29 16:41:51', NULL, '402882e8586293a0015862b2eadf000d');
INSERT INTO `xt_user_role` VALUES ('2b389ea601a34f928fbf8a18bbdfa993', '002', '2020-04-02 16:44:59', NULL, '4028818a702e3b8601702e5349140001');
INSERT INTO `xt_user_role` VALUES ('5e4c83c55a45d412015a45f029680004', '002', '2017-02-16 00:00:00', NULL, '5e4c83c55a45d412015a45efb95e0003');
INSERT INTO `xt_user_role` VALUES ('5e4c83c55a45d412015a4af403f00185', '003', '2017-02-17 00:00:00', NULL, '5e4c83c55a45d412015a4af07dd700b4');
INSERT INTO `xt_user_role` VALUES ('95db3fa6258c4a9a8a97c3580a54365d', 'role001', '2020-05-14 09:44:26', NULL, '402882e8586293a0015862b2eadf000d');
INSERT INTO `xt_user_role` VALUES ('abe22facd1d04933a37f235d0d7874fb', '002', '2020-07-08 09:53:09', NULL, 'a22edfca51c341a8adf708fabc90af36');
INSERT INTO `xt_user_role` VALUES ('d961e8ba16684451b02d80f0fb72931d', 'role001', '2020-04-03 09:52:48', NULL, '4028818a702e3b8601702e5349140001');
INSERT INTO `xt_user_role` VALUES ('efcb52155d93ee86015d940a6daa0005', '004', '2017-07-30 00:00:00', NULL, 'efcb52155d93ee86015d9406e3670001');
INSERT INTO `xt_user_role` VALUES ('efcb52155d93ee86015d940a6dbc0006', '004', '2017-07-30 00:00:00', NULL, 'efcb52155d93ee86015d94082bd30002');
INSERT INTO `xt_user_role` VALUES ('efcb52155d93ee86015d940a6dce0007', '004', '2017-07-30 00:00:00', NULL, 'efcb52155d93ee86015d9408c49f0003');
INSERT INTO `xt_user_role` VALUES ('efcb52155d93ee86015d940a6ddf0008', '004', '2017-07-30 00:00:00', NULL, 'efcb52155d93ee86015d9409a6240004');
INSERT INTO `xt_user_role` VALUES ('efcb52155d93ee86015d98e7c9c3005b', '002', '2017-07-31 00:00:00', NULL, '40288193535929d2015359784df70006');
INSERT INTO `xt_user_role` VALUES ('efcb52155d93ee86015d994541620065', '004', '2017-07-31 00:00:00', NULL, 'efcb52155d93ee86015d993180da0063');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dac19f19f0103', '004', '2017-08-04 00:00:00', NULL, 'efcb52155d99613c015dabc2b42900f3');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dac2cbde30112', '004', '2017-08-04 00:00:00', NULL, 'efcb52155d99613c015dac2c65240110');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac4e6a7035b', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbab7c5610351');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac4e6b7035c', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbab8d7320352');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac4e6c6035d', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbabd025b0353');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac4e6d6035e', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbabe49a30354');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac4e6e6035f', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbabf421e0355');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac4e6f50360', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbac044010356');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac523720361', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbac152f40357');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac523810362', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbac275230358');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac523910363', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbac331b10359');
INSERT INTO `xt_user_role` VALUES ('efcb52155d99613c015dbac523a00364', '004', '2017-08-07 00:00:00', NULL, 'efcb52155d99613c015dbac41a5d035a');
INSERT INTO `xt_user_role` VALUES ('f70fdc36da1d49048fcb33d2d6e59e9c', '002', '2020-05-19 10:27:07', NULL, '40288193535929d2015359784df70006');

-- ----------------------------
-- Table structure for xt_user_wechat
-- ----------------------------
DROP TABLE IF EXISTS `xt_user_wechat`;
CREATE TABLE `xt_user_wechat`  (
  `id` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT 'Id',
  `user_id` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户id',
  `wechat_code` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户公众号微信Code',
  `open_code` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '公众号编码',
  `attentionid` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '微信关注ID',
  `login_time` datetime(0) DEFAULT NULL COMMENT '登录时间',
  `sorted_num` int(11) DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) DEFAULT NULL COMMENT '创建时间',
  `create_user` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '创建人',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户-微信公众号关联' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of xt_user_wechat
-- ----------------------------
INSERT INTO `xt_user_wechat` VALUES ('2207c74197844bbcaaf2c65a3467c6e2', 'a22edfca51c341a8adf708fabc90af36', 'ww0ab729640fbaad0d', 'qyweixin2020token', 'ww0ab729640fbaad0dWuXiangWen', '2020-05-12 16:02:22', NULL, '2020-05-12 16:02:22', NULL);
INSERT INTO `xt_user_wechat` VALUES ('30e045bfcb1f4a22b9de654e7f5beba6', 'a22edfca51c341a8adf708fabc90af36', 'wxd6b5d58fd410d7fc', 'fxkj2017token', 'o7FMV1Fgd13EhMs5BiIM5RLW-7ow', '2020-04-30 15:18:23', NULL, '2020-04-30 15:18:23', NULL);
INSERT INTO `xt_user_wechat` VALUES ('934c8eec91fd40ed9db5d16a96e15574', 'a22edfca51c341a8adf708fabc90af36', 'wxdbc55143266e6950', 'fxkj_miniprogram', 'oQjsa49_2wZ26CTKRgsbuqF1wdEo', '2020-04-30 08:37:55', NULL, '2020-04-30 08:37:55', NULL);

-- ----------------------------
-- Function structure for fn_ORG_ORG
-- ----------------------------
DROP FUNCTION IF EXISTS `fn_ORG_ORG`;
delimiter ;;
CREATE DEFINER=`root`@`localhost` FUNCTION `fn_ORG_ORG`(pidval VARCHAR(2000)) RETURNS varchar(4000) CHARSET utf8mb4 COLLATE utf8mb4_bin
BEGIN     DECLARE sTemp VARCHAR(4000);     DECLARE sTempChd VARCHAR(4000);     SET sTemp = '$';     SET sTempChd = pidval;     WHILE sTempChd is not NULL DO     SET sTemp = CONCAT(sTemp,',',sTempChd);     SELECT group_concat(ID) INTO sTempChd FROM org_org where     FIND_IN_SET(PARENT_ID,sTempChd)>0;     END WHILE;    	 return sTemp;    	 END
;;
delimiter ;

-- ----------------------------
-- Function structure for fn_xt_common_type
-- ----------------------------
DROP FUNCTION IF EXISTS `fn_xt_common_type`;
delimiter ;;
CREATE DEFINER=`root`@`localhost` FUNCTION `fn_xt_common_type`(pidval VARCHAR(2000)) RETURNS varchar(4000) CHARSET utf8mb4 COLLATE utf8mb4_bin
BEGIN     DECLARE sTemp VARCHAR(4000);     DECLARE sTempChd VARCHAR(4000);     SET sTemp = '$';     SET sTempChd = pidval;     WHILE sTempChd is not NULL DO     SET sTemp = CONCAT(sTemp,',',sTempChd);     SELECT group_concat(id) INTO sTempChd FROM xt_common_type where     FIND_IN_SET(pid,sTempChd)>0;     END WHILE;    	 return sTemp;    	 END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
