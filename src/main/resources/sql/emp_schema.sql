/*
 Navicat Premium Data Transfer

 Source Server         : 8wwn62tt
 Source Server Type    : MySQL
 Source Server Version : 80030
 Source Host           : dbconn.sealoshzh.site:41193
 Source Schema         : zxyf

 Target Server Type    : MySQL
 Target Server Version : 80030
 File Encoding         : 65001

 Date: 01/08/2025 23:33:36
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dept
-- ----------------------------
DROP TABLE IF EXISTS `dept`;
CREATE TABLE `dept`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '序号，自增主键，唯一标识部门记录',
  `dept_name` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '部门名称，如学工部、教研部等',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '部门创建时间，默认值为记录插入时的当前时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '部门信息最后修改时间，记录更新时自动刷新为当前时间',
  `is_deleted` tinyint(1) NULL DEFAULT 1 COMMENT '删除状态标识：1表示可用，0表示已删除（逻辑删除），默认值为1',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '部门信息表，存储tlias系统中所有部门的基本信息及状态' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dept
-- ----------------------------
INSERT INTO `dept` VALUES (1, '技术部111', '2025-08-01 03:48:24', '2025-08-01 12:22:43', 0);
INSERT INTO `dept` VALUES (2, '教研部', '2025-08-01 03:48:24', '2025-08-01 12:24:48', 0);
INSERT INTO `dept` VALUES (3, '行政部', '2025-08-01 03:48:24', '2025-08-01 12:45:04', 0);
INSERT INTO `dept` VALUES (4, '人力资源部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (5, '财务部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (6, '市场部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (7, '技术部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (8, '客服部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (9, '销售部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (10, '法务部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (11, '运营部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (12, '研发部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (13, '设计部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (14, '采购部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (15, '后勤部', '2025-08-01 03:48:24', '2025-08-01 03:48:24', 1);
INSERT INTO `dept` VALUES (16, '技术部', '2025-08-01 12:20:42', '2025-08-01 12:20:42', 1);

-- ----------------------------
-- Table structure for emp
-- ----------------------------
DROP TABLE IF EXISTS `emp`;
CREATE TABLE `emp`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '员工编号，自增主键',
  `username` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名，2-20个字符',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '登录密码，存储加密后的密码字符串',
  `realname` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '真实姓名，2-10个字符',
  `gender` tinyint(1) NULL DEFAULT NULL COMMENT '性别，1男/2女',
  `phone` char(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `id_number` char(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证号',
  `dept_id` int(0) NULL DEFAULT NULL COMMENT '所属部门ID，关联dept表的id',
  `position` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '职位',
  `entry_date` date NULL DEFAULT NULL COMMENT '入职日期',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像路径',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '修改时间',
  `is_deleted` tinyint(1) NULL DEFAULT 1 COMMENT '删除状态，1可用/0删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '员工信息表，存储员工基础数据及登录信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of emp
-- ----------------------------
INSERT INTO `emp` VALUES (1, 'zhangwei', 'password123', '张伟', 1, '13800138000', '110101199001011234', 1, '部长', '2018-03-15', '/avatars/zhangwei.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (2, 'liming', 'liming123', '李明', 1, '13900139000', '110101199202022345', 2, '研究员', '2019-05-20', '/avatars/liming.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (3, 'wangfang', 'wangfang456', '王芳', 2, '13700137000', '110101199303033456', 3, '行政专员', '2020-01-10', '/avatars/wangfang.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (4, 'zhaoli', 'zhaoli789', '赵丽', 2, '13600136000', '110101199104044567', 4, '招聘主管', '2017-09-05', '/avatars/zhaoli.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (5, 'qianxin', 'qianxin000', '钱鑫', 1, '13500135000', '110101198905055678', 5, '会计', '2016-11-20', '/avatars/qianxin.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (6, 'sunli', 'sunliabc', '孙丽', 2, '13400134000', '110101199406066789', 6, '市场专员', '2021-02-18', '/avatars/sunli.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (7, 'zhoujie', 'zhoujie123', '周杰', 1, '13300133000', '110101199007077890', 7, '程序员', '2018-08-30', '/avatars/zhoujie.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (8, 'wuyang', 'wuyangxyz', '吴阳', 1, '13200132000', '110101199508088901', 8, '客服代表', '2022-04-12', '/avatars/wuyang.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (9, 'chengang', 'chengang456', '陈刚', 1, '13100131000', '110101198809099012', 9, '销售经理', '2015-07-01', '/avatars/chengang.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (10, 'zhengyan', 'zhengyan789', '郑燕', 2, '13000130000', '110101199210100123', 10, '法务专员', '2019-11-15', '/avatars/zhengyan.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (11, 'hujun', 'hujunabc', '胡军', 1, '18900189000', '110101198711111234', 11, '运营主管', '2016-03-22', '/avatars/hujun.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (12, 'huangying', 'huangying123', '黄颖', 2, '18800188000', '110101199312122345', 12, '测试工程师', '2020-08-05', '/avatars/huangying.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (13, 'wuxin', 'wuxin456', '吴鑫', 1, '18700187000', '110101199101133456', 13, 'UI设计师', '2019-04-18', '/avatars/wuxin.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (14, 'zhengfei', 'zhengfei789', '郑飞', 1, '18600186000', '110101198902144567', 14, '采购专员', '2017-12-10', '/avatars/zhengfei.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (15, 'wangjun', 'wangjunxyz', '王军', 1, '18500185000', '110101198603155678', 15, '后勤主管', '2014-09-01', '/avatars/wangjun.jpg', '2025-08-01 03:58:03', '2025-08-01 03:58:03', 1);
INSERT INTO `emp` VALUES (16, 'zhangsan', '123456', '张三', 1, '13800138002', '110101199001011234', 1, '1', '2020-01-01', 'https://example.com/avatar.jpg', '2025-08-01 13:09:53', '2025-08-01 13:12:02', 1);

-- ----------------------------
-- Table structure for emp_expr
-- ----------------------------
DROP TABLE IF EXISTS `emp_expr`;
CREATE TABLE `emp_expr`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '经历ID，自增主键',
  `emp_id` int(0) NOT NULL COMMENT '员工ID，关联emp表的id',
  `company_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公司名称',
  `position` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '职位',
  `start_date` date NOT NULL COMMENT '开始时间',
  `end_date` date NULL DEFAULT NULL COMMENT '结束时间（NULL表示至今）',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '工作描述',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '记录创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '记录修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '员工工作经历表，存储员工的多段工作经历信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of emp_expr
-- ----------------------------
INSERT INTO `emp_expr` VALUES (1, 1, '北京师范大学', '辅导员', '2015-07-01', '2018-03-14', '负责学生日常管理及思想教育工作', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (2, 1, '清华大学', '助教', '2013-09-01', '2015-06-30', '协助教授完成课程教学及论文指导', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (3, 2, '中科院研究所', '助理研究员', '2016-08-01', '2019-05-19', '参与多项国家级科研项目研究', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (4, 3, '北京某科技公司', '行政助理', '2018-02-01', '2020-01-09', '负责公司日常行政事务处理', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (5, 4, '某人力资源咨询公司', '招聘顾问', '2014-10-01', '2017-09-04', '为多家企业提供招聘解决方案', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (6, 5, '某会计师事务所', '审计助理', '2013-06-01', '2016-11-19', '参与企业财务审计及税务筹划', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (7, 6, '某广告公司', '市场策划', '2019-03-01', '2021-02-17', '负责品牌推广及市场活动策划', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (8, 7, '某互联网公司', '开发工程师', '2016-05-01', '2018-08-29', '参与电商平台后端开发', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (9, 8, '某客服外包公司', '客服专员', '2020-06-01', '2022-04-11', '处理客户咨询及投诉', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (10, 9, '某贸易公司', '销售代表', '2012-03-01', '2015-06-30', '负责区域市场开拓及客户维护', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (11, 10, '某律师事务所', '律师助理', '2017-08-01', '2019-11-14', '协助律师处理案件及法律文书撰写', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (12, 11, '某新媒体公司', '运营专员', '2014-05-01', '2016-03-21', '负责社交媒体账号日常运营', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (13, 12, '某软件公司', '实习生', '2019-07-01', '2020-02-28', '参与软件测试及bug修复', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (14, 12, '某科技创业公司', '测试工程师', '2020-03-01', '2020-08-04', '负责产品功能测试及自动化脚本编写', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (15, 13, '某设计工作室', '设计师助理', '2017-06-01', '2019-04-17', '协助完成品牌及UI设计项目', '2025-08-01 03:48:24', '2025-08-01 03:48:24');
INSERT INTO `emp_expr` VALUES (17, 16, '百度科技有限公司', 'Java开发工程师', '2015-07-01', '2018-12-31', '负责核心业务系统开发', '2025-08-01 13:12:02', '2025-08-01 13:12:02');

SET FOREIGN_KEY_CHECKS = 1;
