/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 80044
 Source Host           : localhost:3306
 Source Schema         : smartlibdb

 Target Server Type    : MySQL
 Target Server Version : 80044
 File Encoding         : 65001

 Date: 13/03/2026 23:06:13
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin_tb
-- ----------------------------
DROP TABLE IF EXISTS `admin_tb`;
CREATE TABLE `admin_tb`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `userpass` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin_tb
-- ----------------------------
INSERT INTO `admin_tb` VALUES (1, 'admin', 'admin888');

-- ----------------------------
-- Table structure for ai_chat_log
-- ----------------------------
DROP TABLE IF EXISTS `ai_chat_log`;
CREATE TABLE `ai_chat_log`  (
  `chat_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NOT NULL,
  `question` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `answer` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `intent_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `response_time` int(0) NULL DEFAULT NULL,
  `created_at` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`chat_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_created_at`(`created_at`) USING BTREE,
  INDEX `idx_intent_type`(`intent_type`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ai_recommendation_hit
-- ----------------------------
DROP TABLE IF EXISTS `ai_recommendation_hit`;
CREATE TABLE `ai_recommendation_hit`  (
  `hit_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `log_id` bigint(0) NOT NULL,
  `book_id` bigint(0) NOT NULL,
  `user_id` bigint(0) NOT NULL,
  `borrowed_at` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`hit_id`) USING BTREE,
  INDEX `idx_log_id`(`log_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_borrowed_at`(`borrowed_at`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for ai_recommendation_log
-- ----------------------------
DROP TABLE IF EXISTS `ai_recommendation_log`;
CREATE TABLE `ai_recommendation_log`  (
  `log_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `recommend_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '推荐类型',
  `book_ids` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '推荐的图书ID列表',
  `created_at` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  PRIMARY KEY (`log_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_created_at`(`created_at`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ai_recommendation_log
-- ----------------------------
INSERT INTO `ai_recommendation_log` VALUES (1, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:11:37');
INSERT INTO `ai_recommendation_log` VALUES (2, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:13:33');
INSERT INTO `ai_recommendation_log` VALUES (3, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:15:14');
INSERT INTO `ai_recommendation_log` VALUES (4, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:18:45');
INSERT INTO `ai_recommendation_log` VALUES (5, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:29:50');
INSERT INTO `ai_recommendation_log` VALUES (6, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:31:16');
INSERT INTO `ai_recommendation_log` VALUES (7, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:31:59');
INSERT INTO `ai_recommendation_log` VALUES (8, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:40:21');
INSERT INTO `ai_recommendation_log` VALUES (9, 1001, 'personal', '13,16,15,8,12', '2026-03-08 22:40:56');

-- ----------------------------
-- Table structure for book_category
-- ----------------------------
DROP TABLE IF EXISTS `book_category`;
CREATE TABLE `book_category`  (
  `category_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `category_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `parent_id` int(0) NULL DEFAULT NULL,
  `sort_order` int(0) NULL DEFAULT NULL,
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`category_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 40 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of book_category
-- ----------------------------
INSERT INTO `book_category` VALUES (1, '文学', 0, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (2, '科技', 0, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (3, '教育', 0, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (4, '生活', 0, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (5, '经济', 0, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (6, '艺术', 0, 6, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (7, '中国文学', 1, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (8, '外国文学', 1, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (9, '古典文学', 1, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (10, '现代文学', 1, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (11, '网络文学', 1, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (12, '计算机', 2, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (13, '医学', 2, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (14, '工程', 2, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (15, '自然科学', 2, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (16, '农业科学', 2, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (17, '教材', 3, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (18, '考试', 3, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (19, '外语学习', 3, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (20, '教育理论', 3, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (21, '家庭教育', 3, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (22, '美食', 4, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (23, '旅游', 4, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (24, '健康', 4, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (25, '家居', 4, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (26, '时尚', 4, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (27, '小说', 7, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (28, '散文', 7, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (29, '诗歌', 7, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (30, '戏剧', 7, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (31, '传记', 7, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (32, '编程语言', 12, 1, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (33, '人工智能', 12, 2, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (34, '数据库', 12, 3, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (35, '网络安全', 12, 4, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (36, '图形图像', 12, 5, '2025-04-14 09:10:43');
INSERT INTO `book_category` VALUES (37, '护理学', 13, 1, '2025-04-14 11:03:21');
INSERT INTO `book_category` VALUES (38, '药理学', 13, 2, '2025-04-14 11:24:48');
INSERT INTO `book_category` VALUES (39, '伤痕文学', 8, 1, '2025-04-14 14:03:16');
INSERT INTO `book_category` VALUES (40, '文言文', 7, 6, '2025-04-15 16:53:52');

-- ----------------------------
-- Table structure for book_info
-- ----------------------------
DROP TABLE IF EXISTS `book_info`;
CREATE TABLE `book_info`  (
  `book_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `book_cover` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `isbn` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL,
  `author` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `category_id` bigint(0) NULL DEFAULT NULL,
  `publisher` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `publish_date` datetime(0) NULL DEFAULT NULL,
  `total_copies` int(0) NULL DEFAULT NULL,
  `available_copies` int(0) NULL DEFAULT NULL,
  `borrow_copies` int(0) NULL DEFAULT 0,
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `book_status` int(0) NULL DEFAULT NULL,
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`book_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 124 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of book_info
-- ----------------------------
INSERT INTO `book_info` VALUES (1, 'http://localhost:8080/img/book/2025-04-14/9aad626d-605a-4327-bb71-9b58595e3450.png', '9787577109930', '你还在背六级单词吗', '快速提高英语六级成绩，帮助你通过考试的学习书籍', '王晓晓', 19, '工业出版社', '2025-04-09 00:00:00', 4, 2, 2, '18-2', 0, '2025-04-14 15:33:48');
INSERT INTO `book_info` VALUES (2, 'http://localhost:8080/img/book/2025-04-15/ff551968-c79f-4465-8da1-1bbc0c6a273d.jpg', '9787302599883', '计算机组成与系统结构(第3版）', '计算机组成原理，考研计算机专业课。考研复习。', '唐杰，杨若瑜，李俊', 32, '清华大学出版社', '2023-02-15 00:00:00', 2, 1, 1, '18-1', 0, '2025-04-15 08:54:40');
INSERT INTO `book_info` VALUES (3, 'http://localhost:8080/img/book/2025-04-15/1672ea06-2341-4eb4-b85d-67ab28ebb6d0.jpg', '9787301053669', '离散数学教程', '离散数学', '狄素云', 17, '北京大学出版社', '2022-05-01 00:00:00', 2, 2, 0, '17-3', 0, '2025-04-15 09:08:33');
INSERT INTO `book_info` VALUES (4, 'http://localhost:8080/img/book/2025-04-15/b81d237c-25d0-4570-b809-0f6a2735ddbd.jpg', '9787302628804', 'MATLAB与机器学习应用', '机器学习', '史明仁', 33, '清华大学出版社', '2023-07-01 00:00:00', 2, 2, 0, '18-1', 0, '2025-04-15 09:10:46');
INSERT INTO `book_info` VALUES (5, 'http://localhost:8080/img/book/2025-04-15/4c133e04-c63d-44a5-b828-d142aac324ea.png', '12233555', '独自长大', '休闲书籍，谈人生话题的课余读物。', '王某某', 26, '儿童出版社', '2022-04-04 00:00:00', 1, 1, 0, '1-1', 0, '2025-04-15 16:56:20');
INSERT INTO `book_info` VALUES (6, NULL, '9787302596769', '考研英语', '学英语就看它，考研英语，复习资料宝典。', '薛大牛', 19, '清华大学出版社', '2024-04-24 00:00:00', 100, 100, 0, '1-1-100', 0, '2025-04-16 14:14:19');
INSERT INTO `book_info` VALUES (7, 'default.jpg', '9787506365437', '活着', NULL, '余华', 1, '作家出版社', '2020-01-01 00:00:00', 10, 8, 2, '18-3', 1, '2026-03-08 14:35:15');
INSERT INTO `book_info` VALUES (8, 'default.jpg', '9787536692930', '三体', NULL, '刘慈欣', 2, '重庆出版社', '2020-02-01 00:00:00', 15, 12, 3, '17-1', 1, '2026-03-08 14:35:15');
INSERT INTO `book_info` VALUES (9, 'default.jpg', '9787530216781', '平凡的世界', NULL, '路遥', 3, '北京十月文艺出版社', '2020-03-01 00:00:00', 12, 10, 2, '18-2', 1, '2026-03-08 14:35:15');
INSERT INTO `book_info` VALUES (10, 'default.jpg', '9787544253994', '百年孤独', NULL, '加西亚·马尔克斯', 4, '南海出版公司', '2020-04-01 00:00:00', 8, 6, 2, '17-2', 1, '2026-03-08 14:35:15');
INSERT INTO `book_info` VALUES (11, 'default.jpg', '9787508647357', '人类简史', NULL, '尤瓦尔·赫拉利', 5, '中信出版社', '2020-05-01 00:00:00', 10, 8, 2, '16-1', 1, '2026-03-08 14:35:15');
INSERT INTO `book_info` VALUES (12, 'default.jpg', '9787111544968', 'Java核心技术卷I', NULL, '凯·S·霍斯特曼', 6, '机械工业出版社', '2020-06-01 00:00:00', 10, 7, 3, '15-1', 1, '2026-03-08 14:35:27');
INSERT INTO `book_info` VALUES (13, 'default.jpg', '9787115428028', 'Python编程从入门到实践', NULL, '埃里克·马瑟斯', 7, '人民邮电出版社', '2020-07-01 00:00:00', 15, 10, 5, '15-2', 1, '2026-03-08 14:35:27');
INSERT INTO `book_info` VALUES (14, 'default.jpg', '9787111407010', '算法导论', NULL, '托马斯·科尔曼', 8, '机械工业出版社', '2020-08-01 00:00:00', 8, 5, 3, '15-3', 1, '2026-03-08 14:35:27');
INSERT INTO `book_info` VALUES (15, 'default.jpg', '9787111544937', '深入理解计算机系统', NULL, '兰德尔·E·布莱恩特', 1, '机械工业出版社', '2020-09-01 00:00:00', 12, 8, 4, '16-2', 1, '2026-03-08 14:35:27');
INSERT INTO `book_info` VALUES (16, 'default.jpg', '9787111528395', '数据结构与算法分析', NULL, '马克·艾伦·维斯', 2, '机械工业出版社', '2020-10-01 00:00:00', 10, 6, 4, '16-3', 1, '2026-03-08 14:35:27');
INSERT INTO `book_info` VALUES (17, 'default.jpg', '9787020002207', '红楼梦', NULL, '曹雪芹', 1, '人民文学出版社', '2021-01-01 00:00:00', 10, 7, 3, '19-1', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (18, 'default.jpg', '9787020008735', '西游记', NULL, '吴承恩', 2, '人民文学出版社', '2021-02-01 00:00:00', 12, 9, 3, '19-2', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (19, 'default.jpg', '9787020015498', '水浒传', NULL, '施耐庵', 3, '人民文学出版社', '2021-03-01 00:00:00', 8, 6, 2, '19-3', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (20, 'default.jpg', '9787020002191', '三国演义', NULL, '罗贯中', 4, '人民文学出版社', '2021-04-01 00:00:00', 15, 12, 3, '20-1', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (21, 'default.jpg', '9787020024759', '围城', NULL, '钱钟书', 5, '人民文学出版社', '2021-05-01 00:00:00', 10, 8, 2, '20-2', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (22, 'default.jpg', '9787544242516', '白夜行', NULL, '东野圭吾', 6, '南海出版公司', '2021-06-01 00:00:00', 12, 10, 2, '20-3', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (23, 'default.jpg', '9787544270878', '解忧杂货店', NULL, '东野圭吾', 7, '南海出版公司', '2021-07-01 00:00:00', 8, 6, 2, '21-1', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (24, 'default.jpg', '9787020042494', '小王子', NULL, '圣埃克苏佩里', 8, '人民文学出版社', '2021-08-01 00:00:00', 10, 8, 2, '21-2', 1, '2026-03-08 14:38:08');
INSERT INTO `book_info` VALUES (25, NULL, '9787020008735', '围城', '钱钟书先生的代表作，被誉为\"新儒林外史\"', '钱钟书', 1, '人民文学出版社', '2007-05-01 00:00:00', 5, 5, 0, '15-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (26, NULL, '9787020033690', '边城', '沈从文的代表作，描写湘西边城的风土人情', '沈从文', 1, '人民文学出版社', '2002-01-01 00:00:00', 4, 4, 0, '15-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (27, NULL, '9787020002207', '骆驼祥子', '老舍的代表作，讲述人力车夫祥子的悲剧人生', '老舍', 1, '人民文学出版社', '1999-03-01 00:00:00', 6, 6, 0, '15-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (28, NULL, '9787020015016', '家', '巴金激流三部曲之一，描写封建大家庭的没落', '巴金', 1, '人民文学出版社', '2000-01-01 00:00:00', 5, 5, 0, '15-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (29, NULL, '9787020033706', '春', '巴金激流三部曲之二', '巴金', 1, '人民文学出版社', '2002-01-01 00:00:00', 4, 4, 0, '15-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (30, NULL, '9787020033713', '秋', '巴金激流三部曲之三', '巴金', 1, '人民文学出版社', '2002-01-01 00:00:00', 4, 4, 0, '15-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (31, NULL, '9787020008742', '子夜', '茅盾的代表作，描写民族资本家的命运', '茅盾', 1, '人民文学出版社', '2007-05-01 00:00:00', 5, 5, 0, '16-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (32, NULL, '9787020002214', '雷雨', '曹禺的代表作，中国话剧的经典之作', '曹禺', 1, '人民文学出版社', '1999-03-01 00:00:00', 4, 4, 0, '16-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (33, NULL, '9787020008759', '日出', '曹禺的又一力作', '曹禺', 1, '人民文学出版社', '2007-05-01 00:00:00', 3, 3, 0, '16-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (34, NULL, '9787020002221', '原野', '曹禺的代表作之一', '曹禺', 1, '人民文学出版社', '1999-03-01 00:00:00', 3, 3, 0, '16-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (35, NULL, '9787020008766', '北京人', '曹禺晚期的代表作', '曹禺', 1, '人民文学出版社', '2007-05-01 00:00:00', 3, 3, 0, '16-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (36, NULL, '9787020002238', '白鹿原', '茅盾文学奖获奖作品，描写关中平原的历史变迁', '陈忠实', 1, '人民文学出版社', '1999-03-01 00:00:00', 6, 6, 0, '16-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (37, NULL, '9787020008773', '废都', '贾平凹的代表作', '贾平凹', 1, '人民文学出版社', '2007-05-01 00:00:00', 4, 4, 0, '17-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (38, NULL, '9787020002245', '秦腔', '茅盾文学奖获奖作品', '贾平凹', 1, '人民文学出版社', '1999-03-01 00:00:00', 4, 4, 0, '17-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (39, NULL, '9787020008780', '许三观卖血记', '余华的代表作之一', '余华', 1, '人民文学出版社', '2007-05-01 00:00:00', 5, 5, 0, '17-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (40, NULL, '9787020002252', '兄弟', '余华的长篇小说代表作', '余华', 1, '人民文学出版社', '1999-03-01 00:00:00', 5, 5, 0, '17-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (41, NULL, '9787020008797', '长恨歌', '茅盾文学奖获奖作品，描写上海女性的命运', '王安忆', 1, '人民文学出版社', '2007-05-01 00:00:00', 4, 4, 0, '17-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (42, NULL, '9787020002269', '尘埃落定', '茅盾文学奖获奖作品，描写藏族土司制度的兴衰', '阿来', 1, '人民文学出版社', '1999-03-01 00:00:00', 5, 5, 0, '17-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (43, NULL, '9787020008803', '狼图腾', '描写草原狼的生存智慧', '姜戎', 1, '人民文学出版社', '2007-05-01 00:00:00', 6, 6, 0, '17-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (44, NULL, '9787020002276', '解忧杂货店', '东野圭吾的温情之作', '东野圭吾', 1, '南海出版公司', '2014-05-01 00:00:00', 8, 8, 0, '17-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (45, NULL, '9787111421900', 'Java核心技术卷I', 'Java编程经典教材', 'Cay S. Horstmann', 2, '机械工业出版社', '2013-08-01 00:00:00', 10, 10, 0, '18-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (46, NULL, '9787111421917', 'Java核心技术卷II', 'Java高级特性详解', 'Cay S. Horstmann', 2, '机械工业出版社', '2013-12-01 00:00:00', 8, 8, 0, '18-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (47, NULL, '9787115428028', 'Python编程从入门到实践', 'Python入门经典教材', 'Eric Matthes', 2, '人民邮电出版社', '2016-07-01 00:00:00', 12, 12, 0, '18-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (48, NULL, '9787115404831', 'Python核心编程', 'Python进阶必读', 'Wesley Chun', 2, '人民邮电出版社', '2015-09-01 00:00:00', 8, 8, 0, '18-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (49, NULL, '9787111547426', '深入理解计算机系统', '计算机系统经典教材', 'Randal E. Bryant', 2, '机械工业出版社', '2016-11-01 00:00:00', 10, 10, 0, '18-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (50, NULL, '9787111213826', '算法导论', '算法领域的圣经', 'Thomas H. Cormen', 2, '机械工业出版社', '2012-12-01 00:00:00', 8, 8, 0, '18-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (51, NULL, '9787115428035', '数据结构与算法分析', '数据结构经典教材', 'Mark Allen Weiss', 2, '人民邮电出版社', '2016-07-01 00:00:00', 10, 10, 0, '19-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (52, NULL, '9787111421924', '计算机网络', '计算机网络权威教材', 'Andrew S. Tanenbaum', 2, '机械工业出版社', '2013-08-01 00:00:00', 8, 8, 0, '19-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (53, NULL, '9787115404848', '操作系统概念', '操作系统经典教材', 'Abraham Silberschatz', 2, '人民邮电出版社', '2015-09-01 00:00:00', 8, 8, 0, '19-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (54, NULL, '9787111547433', '数据库系统概念', '数据库领域权威教材', 'Abraham Silberschatz', 2, '机械工业出版社', '2016-11-01 00:00:00', 8, 8, 0, '19-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (55, NULL, '9787111213833', '编译原理', '编译器设计经典教材', 'Alfred V. Aho', 2, '机械工业出版社', '2012-12-01 00:00:00', 6, 6, 0, '19-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (56, NULL, '9787115428042', '软件工程', '软件工程权威教材', 'Ian Sommerville', 2, '人民邮电出版社', '2016-07-01 00:00:00', 8, 8, 0, '19-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (57, NULL, '9787111421931', '人工智能：一种现代方法', '人工智能领域经典教材', 'Stuart Russell', 2, '机械工业出版社', '2013-08-01 00:00:00', 10, 10, 0, '19-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (58, NULL, '9787115404855', '机器学习', '机器学习入门经典', '周志华', 2, '清华大学出版社', '2016-01-01 00:00:00', 12, 12, 0, '19-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (59, NULL, '9787111547440', '深度学习', '深度学习权威教材', 'Ian Goodfellow', 2, '人民邮电出版社', '2017-08-01 00:00:00', 10, 10, 0, '19-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (60, NULL, '9787111213840', '统计学习方法', '统计学习经典教材', '李航', 2, '清华大学出版社', '2012-03-01 00:00:00', 10, 10, 0, '20-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (61, NULL, '9787115428059', 'C++ Primer', 'C++编程经典教材', 'Stanley B. Lippman', 2, '人民邮电出版社', '2013-09-01 00:00:00', 8, 8, 0, '20-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (62, NULL, '9787111421948', 'Effective C++', 'C++进阶必读', 'Scott Meyers', 2, '机械工业出版社', '2011-01-01 00:00:00', 6, 6, 0, '20-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (63, NULL, '9787115404862', 'JavaScript高级程序设计', 'JavaScript权威指南', 'Nicholas C. Zakas', 2, '人民邮电出版社', '2012-03-01 00:00:00', 10, 10, 0, '20-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (64, NULL, '9787111547457', 'Vue.js设计与实现', 'Vue.js框架深度解析', '霍春阳', 2, '人民邮电出版社', '2022-04-01 00:00:00', 12, 12, 0, '20-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (65, NULL, '9787101003048', '史记', '中国历史上第一部纪传体通史', '司马迁', 3, '中华书局', '2006-08-01 00:00:00', 8, 8, 0, '21-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (66, NULL, '9787101003055', '资治通鉴', '中国历史上最大的编年体通史', '司马光', 3, '中华书局', '2007-01-01 00:00:00', 6, 6, 0, '21-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (67, NULL, '9787101003062', '汉书', '中国第一部纪传体断代史', '班固', 3, '中华书局', '2006-08-01 00:00:00', 5, 5, 0, '21-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (68, NULL, '9787101003079', '后汉书', '记载东汉历史的纪传体史书', '范晔', 3, '中华书局', '2006-08-01 00:00:00', 5, 5, 0, '21-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (69, NULL, '9787101003086', '三国志', '记载三国时期历史的纪传体史书', '陈寿', 3, '中华书局', '2006-08-01 00:00:00', 6, 6, 0, '21-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (70, NULL, '9787101003093', '晋书', '记载晋朝历史的纪传体史书', '房玄龄', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '21-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (71, NULL, '9787101003109', '宋书', '记载南朝宋历史的纪传体史书', '沈约', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '21-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (72, NULL, '9787101003116', '南齐书', '记载南朝齐历史的纪传体史书', '萧子显', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '21-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (73, NULL, '9787101003123', '梁书', '记载南朝梁历史的纪传体史书', '姚思廉', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '21-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (74, NULL, '9787101003130', '陈书', '记载南朝陈历史的纪传体史书', '姚思廉', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '22-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (75, NULL, '9787101003147', '魏书', '记载北魏历史的纪传体史书', '魏收', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '22-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (76, NULL, '9787101003154', '北齐书', '记载北齐历史的纪传体史书', '李百药', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '22-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (77, NULL, '9787101003161', '周书', '记载北周历史的纪传体史书', '令狐德棻', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '22-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (78, NULL, '9787101003178', '隋书', '记载隋朝历史的纪传体史书', '魏征', 3, '中华书局', '2006-08-01 00:00:00', 5, 5, 0, '22-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (79, NULL, '9787101003185', '旧唐书', '记载唐朝历史的纪传体史书', '刘昫', 3, '中华书局', '2006-08-01 00:00:00', 5, 5, 0, '22-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (80, NULL, '9787101003192', '新唐书', '记载唐朝历史的纪传体史书', '欧阳修', 3, '中华书局', '2006-08-01 00:00:00', 5, 5, 0, '22-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (81, NULL, '9787101003208', '旧五代史', '记载五代历史的纪传体史书', '薛居正', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '22-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (82, NULL, '9787101003215', '新五代史', '记载五代历史的纪传体史书', '欧阳修', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '22-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (83, NULL, '9787101003222', '宋史', '记载宋朝历史的纪传体史书', '脱脱', 3, '中华书局', '2006-08-01 00:00:00', 6, 6, 0, '23-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (84, NULL, '9787101003239', '辽史', '记载辽朝历史的纪传体史书', '脱脱', 3, '中华书局', '2006-08-01 00:00:00', 4, 4, 0, '23-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (85, NULL, '9787102041407', '中国美术史', '中国美术发展史权威教材', '洪再新', 4, '人民美术出版社', '2008-01-01 00:00:00', 6, 6, 0, '23-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (86, NULL, '9787102041414', '西方美术史', '西方美术发展史经典教材', '李建群', 4, '人民美术出版社', '2008-01-01 00:00:00', 6, 6, 0, '23-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (87, NULL, '9787102041421', '艺术概论', '艺术理论入门教材', '彭吉象', 4, '北京大学出版社', '2006-08-01 00:00:00', 8, 8, 0, '23-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (88, NULL, '9787102041438', '美学原理', '美学理论经典教材', '叶朗', 4, '北京大学出版社', '2009-03-01 00:00:00', 6, 6, 0, '23-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (89, NULL, '9787102041445', '中国书法史', '中国书法发展史', '丛文俊', 4, '江苏教育出版社', '2007-01-01 00:00:00', 5, 5, 0, '23-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (90, NULL, '9787102041452', '中国画论', '中国画理论研究', '陈传席', 4, '人民美术出版社', '2008-01-01 00:00:00', 5, 5, 0, '23-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (91, NULL, '9787102041469', '音乐欣赏', '音乐欣赏入门教材', '周海宏', 4, '高等教育出版社', '2007-08-01 00:00:00', 8, 8, 0, '23-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (92, NULL, '9787102041476', '西方音乐史', '西方音乐发展史', '于润洋', 4, '上海音乐出版社', '2003-12-01 00:00:00', 6, 6, 0, '24-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (93, NULL, '9787102041483', '中国音乐史', '中国音乐发展史', '金文达', 4, '人民音乐出版社', '2005-09-01 00:00:00', 6, 6, 0, '24-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (94, NULL, '9787102041490', '电影艺术', '电影艺术理论与实践', '李少白', 4, '北京大学出版社', '2006-01-01 00:00:00', 8, 8, 0, '24-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (95, NULL, '9787102041506', '戏剧艺术', '戏剧艺术理论与实践', '董健', 4, '高等教育出版社', '2007-03-01 00:00:00', 6, 6, 0, '24-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (96, NULL, '9787102041513', '舞蹈艺术', '舞蹈艺术理论与实践', '隆荫培', 4, '上海音乐出版社', '2005-06-01 00:00:00', 6, 6, 0, '24-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (97, NULL, '9787102041520', '摄影艺术', '摄影艺术理论与技巧', '颜长江', 4, '浙江摄影出版社', '2008-05-01 00:00:00', 8, 8, 0, '24-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (98, NULL, '9787102041537', '设计艺术', '设计艺术理论与实践', '尹定邦', 4, '湖南科学技术出版社', '2006-09-01 00:00:00', 8, 8, 0, '24-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (99, NULL, '9787102041544', '建筑艺术', '建筑艺术理论与鉴赏', '陈志华', 4, '清华大学出版社', '2007-04-01 00:00:00', 6, 6, 0, '24-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (100, NULL, '9787102041551', '雕塑艺术', '雕塑艺术理论与实践', '孙振华', 4, '人民美术出版社', '2008-02-01 00:00:00', 5, 5, 0, '24-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (101, NULL, '9787102041568', '工艺美术', '工艺美术发展史', '田自秉', 4, '东方出版中心', '2005-01-01 00:00:00', 5, 5, 0, '25-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (102, NULL, '9787102041575', '民间美术', '中国民间美术研究', '左汉中', 4, '湖南美术出版社', '2006-03-01 00:00:00', 5, 5, 0, '25-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (103, NULL, '9787102041582', '服装设计', '服装设计理论与实践', '李当岐', 4, '高等教育出版社', '2007-09-01 00:00:00', 8, 8, 0, '25-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (104, NULL, '9787102041599', '平面设计', '平面设计理论与实践', '王受之', 4, '中国青年出版社', '2008-06-01 00:00:00', 8, 8, 0, '25-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (105, NULL, '9787100004725', '论语', '儒家经典著作', '孔子', 5, '商务印书馆', '2006-01-01 00:00:00', 10, 10, 0, '25-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (106, NULL, '9787100004732', '孟子', '儒家经典著作', '孟子', 5, '商务印书馆', '2006-01-01 00:00:00', 8, 8, 0, '25-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (107, NULL, '9787100004749', '大学·中庸', '儒家经典著作', '曾子', 5, '商务印书馆', '2006-01-01 00:00:00', 8, 8, 0, '25-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (108, NULL, '9787100004756', '老子', '道家经典著作', '老子', 5, '商务印书馆', '2006-01-01 00:00:00', 10, 10, 0, '25-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (109, NULL, '9787100004763', '庄子', '道家经典著作', '庄子', 5, '商务印书馆', '2006-01-01 00:00:00', 8, 8, 0, '25-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (110, NULL, '9787100004770', '墨子', '墨家经典著作', '墨子', 5, '商务印书馆', '2006-01-01 00:00:00', 6, 6, 0, '26-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (111, NULL, '9787100004787', '荀子', '儒家经典著作', '荀子', 5, '商务印书馆', '2006-01-01 00:00:00', 6, 6, 0, '26-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (112, NULL, '9787100004794', '韩非子', '法家经典著作', '韩非', 5, '商务印书馆', '2006-01-01 00:00:00', 6, 6, 0, '26-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (113, NULL, '9787100004800', '孙子兵法', '兵家经典著作', '孙武', 5, '商务印书馆', '2006-01-01 00:00:00', 10, 10, 0, '26-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (114, NULL, '9787100004817', '周易', '易学经典著作', '周文王', 5, '商务印书馆', '2006-01-01 00:00:00', 8, 8, 0, '26-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (115, NULL, '9787100004824', '理想国', '西方哲学经典著作', '柏拉图', 5, '商务印书馆', '2002-08-01 00:00:00', 8, 8, 0, '26-6', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (116, NULL, '9787100004831', '形而上学', '西方哲学经典著作', '亚里士多德', 5, '商务印书馆', '2003-03-01 00:00:00', 6, 6, 0, '26-7', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (117, NULL, '9787100004848', '沉思录', '斯多葛派哲学经典', '马可·奥勒留', 5, '商务印书馆', '2004-01-01 00:00:00', 8, 8, 0, '26-8', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (118, NULL, '9787100004855', '纯粹理性批判', '德国古典哲学经典', '康德', 5, '商务印书馆', '2004-04-01 00:00:00', 6, 6, 0, '26-9', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (119, NULL, '9787100004862', '精神现象学', '德国古典哲学经典', '黑格尔', 5, '商务印书馆', '2005-05-01 00:00:00', 6, 6, 0, '27-1', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (120, NULL, '9787100004879', '存在与时间', '存在主义哲学经典', '海德格尔', 5, '商务印书馆', '2006-06-01 00:00:00', 6, 6, 0, '27-2', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (121, NULL, '9787100004886', '存在与虚无', '存在主义哲学经典', '萨特', 5, '商务印书馆', '2007-01-01 00:00:00', 6, 6, 0, '27-3', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (122, NULL, '9787100004893', '查拉图斯特拉如是说', '尼采哲学代表作', '尼采', 5, '商务印书馆', '2007-08-01 00:00:00', 8, 8, 0, '27-4', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (123, NULL, '9787100004909', '作为意志和表象的世界', '叔本华哲学代表作', '叔本华', 5, '商务印书馆', '2008-03-01 00:00:00', 6, 6, 0, '27-5', 0, '2026-03-08 15:34:57');
INSERT INTO `book_info` VALUES (124, NULL, '9787100004916', '西方哲学史', '西方哲学史经典教材', '罗素', 5, '商务印书馆', '2009-01-01 00:00:00', 10, 10, 0, '27-6', 0, '2026-03-08 15:34:57');

-- ----------------------------
-- Table structure for borrow_order
-- ----------------------------
DROP TABLE IF EXISTS `borrow_order`;
CREATE TABLE `borrow_order`  (
  `order_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NULL DEFAULT NULL,
  `book_id` bigint(0) NULL DEFAULT NULL,
  `borrow_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `due_time` datetime(0) NULL DEFAULT '(now() + interval 30 day)',
  `return_time` datetime(0) NULL DEFAULT NULL,
  `borrow_status` int(0) NULL DEFAULT 0,
  `operator_id` bigint(0) NULL DEFAULT 0,
  PRIMARY KEY (`order_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 175 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of borrow_order
-- ----------------------------
INSERT INTO `borrow_order` VALUES (1, 31, 1, '2026-03-01 10:30:00', '2026-03-31 10:30:00', '2026-03-05 14:20:00', 1, 0);
INSERT INTO `borrow_order` VALUES (2, 31, 2, '2026-03-02 14:15:00', '2026-04-01 14:15:00', NULL, 1, 0);
INSERT INTO `borrow_order` VALUES (3, 31, 1, '2026-03-03 09:45:00', '2026-04-02 09:45:00', '2026-03-07 16:30:00', 1, 0);
INSERT INTO `borrow_order` VALUES (4, 31, 2, '2026-03-01 11:20:00', '2026-03-31 11:20:00', NULL, 1, 0);
INSERT INTO `borrow_order` VALUES (5, 31, 1, '2026-03-04 15:00:00', '2026-04-03 15:00:00', '2026-03-06 10:15:00', 0, 0);
INSERT INTO `borrow_order` VALUES (6, 32, 1, '2026-03-02 08:30:00', '2026-04-01 08:30:00', NULL, 1, 0);
INSERT INTO `borrow_order` VALUES (7, 32, 2, '2026-03-05 13:45:00', '2026-04-04 13:45:00', '2026-03-08 09:20:00', 0, 0);
INSERT INTO `borrow_order` VALUES (8, 32, 6, '2026-03-03 16:10:00', '2026-04-02 16:10:00', NULL, 1, 0);
INSERT INTO `borrow_order` VALUES (9, 32, 1, '2026-03-06 10:00:00', '2026-04-05 10:00:00', '2026-03-07 14:45:00', 0, 0);
INSERT INTO `borrow_order` VALUES (10, 1, 11, '2026-03-02 01:39:00', '2026-04-01 01:39:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (11, 2, 6, '2026-03-01 14:09:00', '2026-03-31 14:09:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (12, 1, 4, '2026-03-07 08:48:00', '2026-04-06 08:48:00', '2026-03-08 08:48:00', 1, 1);
INSERT INTO `borrow_order` VALUES (13, 1, 2, '2026-03-03 23:26:00', '2026-04-02 23:26:00', '2026-03-05 23:26:00', 1, 1);
INSERT INTO `borrow_order` VALUES (14, 1, 4, '2026-03-03 21:08:00', '2026-04-02 21:08:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (15, 3, 6, '2026-03-07 17:13:00', '2026-04-06 17:13:00', '2026-03-10 17:13:00', 1, 1);
INSERT INTO `borrow_order` VALUES (16, 1, 8, '2026-03-05 07:45:00', '2026-04-04 07:45:00', '2026-03-08 07:45:00', 1, 1);
INSERT INTO `borrow_order` VALUES (17, 1, 8, '2026-03-05 07:25:00', '2026-04-04 07:25:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (18, 2, 1, '2026-03-04 13:53:00', '2026-04-03 13:53:00', '2026-03-08 13:53:00', 1, 1);
INSERT INTO `borrow_order` VALUES (19, 3, 14, '2026-03-05 20:22:00', '2026-04-04 20:22:00', '2026-03-07 20:22:00', 1, 1);
INSERT INTO `borrow_order` VALUES (20, 3, 15, '2026-03-01 12:55:00', '2026-03-31 12:55:00', '2026-03-07 12:55:00', 1, 1);
INSERT INTO `borrow_order` VALUES (21, 3, 1, '2026-03-06 05:22:00', '2026-04-05 05:22:00', '2026-03-10 05:22:00', 1, 1);
INSERT INTO `borrow_order` VALUES (22, 2, 9, '2026-03-08 00:40:00', '2026-04-07 00:40:00', '2026-03-14 00:40:00', 1, 1);
INSERT INTO `borrow_order` VALUES (23, 2, 6, '2026-03-07 03:30:00', '2026-04-06 03:30:00', '2026-03-09 03:30:00', 1, 1);
INSERT INTO `borrow_order` VALUES (24, 3, 5, '2026-03-02 03:28:00', '2026-04-01 03:28:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (25, 2, 8, '2026-03-05 13:45:00', '2026-04-04 13:45:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (26, 2, 6, '2026-03-06 01:23:00', '2026-04-05 01:23:00', '2026-03-09 01:23:00', 1, 1);
INSERT INTO `borrow_order` VALUES (27, 1, 10, '2026-03-06 10:15:00', '2026-04-05 10:15:00', '2026-03-12 10:15:00', 1, 1);
INSERT INTO `borrow_order` VALUES (28, 3, 16, '2026-03-06 05:17:00', '2026-04-05 05:17:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (29, 2, 1, '2026-03-05 04:51:00', '2026-04-04 04:51:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (30, 2, 7, '2026-03-05 23:21:00', '2026-04-04 23:21:00', '2026-03-09 23:21:00', 1, 1);
INSERT INTO `borrow_order` VALUES (31, 3, 12, '2026-03-03 03:15:00', '2026-04-02 03:15:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (32, 2, 3, '2026-03-03 15:29:00', '2026-04-02 15:29:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (33, 2, 1, '2026-03-07 10:41:00', '2026-04-06 10:41:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (34, 2, 10, '2026-03-03 21:59:00', '2026-04-02 21:59:00', '2026-03-04 21:59:00', 1, 1);
INSERT INTO `borrow_order` VALUES (35, 1, 11, '2026-03-08 05:27:00', '2026-04-07 05:27:00', '2026-03-09 05:27:00', 1, 1);
INSERT INTO `borrow_order` VALUES (36, 2, 6, '2026-03-03 16:47:00', '2026-04-02 16:47:00', '2026-03-09 16:47:00', 1, 1);
INSERT INTO `borrow_order` VALUES (37, 3, 8, '2026-03-04 20:50:00', '2026-04-03 20:50:00', '2026-03-09 20:50:00', 1, 1);
INSERT INTO `borrow_order` VALUES (38, 2, 3, '2026-03-04 19:57:00', '2026-04-03 19:57:00', '2026-03-04 19:57:00', 1, 1);
INSERT INTO `borrow_order` VALUES (39, 2, 10, '2026-03-07 14:40:00', '2026-04-06 14:40:00', '2026-03-08 14:40:00', 1, 1);
INSERT INTO `borrow_order` VALUES (40, 3, 4, '2026-03-04 18:11:00', '2026-04-03 18:11:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (41, 3, 10, '2026-03-06 10:26:00', '2026-04-05 10:26:00', '2026-03-07 10:26:00', 1, 1);
INSERT INTO `borrow_order` VALUES (42, 3, 15, '2026-03-05 22:49:00', '2026-04-04 22:49:00', '2026-03-10 22:49:00', 1, 1);
INSERT INTO `borrow_order` VALUES (43, 3, 8, '2026-03-07 18:40:00', '2026-04-06 18:40:00', '2026-03-08 18:40:00', 1, 1);
INSERT INTO `borrow_order` VALUES (44, 2, 4, '2026-03-04 20:16:00', '2026-04-03 20:16:00', '2026-03-09 20:16:00', 1, 1);
INSERT INTO `borrow_order` VALUES (45, 2, 2, '2026-03-02 16:19:00', '2026-04-01 16:19:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (46, 1, 14, '2026-03-06 11:20:00', '2026-04-05 11:20:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (47, 2, 4, '2026-03-01 22:41:00', '2026-03-31 22:41:00', '2026-03-02 22:41:00', 1, 1);
INSERT INTO `borrow_order` VALUES (48, 2, 10, '2026-03-07 11:18:00', '2026-04-06 11:18:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (49, 1, 14, '2026-03-06 04:07:00', '2026-04-05 04:07:00', '2026-03-11 04:07:00', 1, 1);
INSERT INTO `borrow_order` VALUES (50, 1, 11, '2026-03-01 10:58:00', '2026-03-31 10:58:00', '2026-03-05 10:58:00', 1, 1);
INSERT INTO `borrow_order` VALUES (51, 1, 2, '2026-03-01 18:29:00', '2026-03-31 18:29:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (52, 1, 10, '2026-03-04 08:49:00', '2026-04-03 08:49:00', '2026-03-10 08:49:00', 1, 1);
INSERT INTO `borrow_order` VALUES (53, 2, 7, '2026-03-05 06:34:00', '2026-04-04 06:34:00', '2026-03-11 06:34:00', 1, 1);
INSERT INTO `borrow_order` VALUES (54, 2, 10, '2026-03-06 12:31:00', '2026-04-05 12:31:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (55, 2, 6, '2026-03-01 14:27:00', '2026-03-31 14:27:00', '2026-03-07 14:27:00', 1, 1);
INSERT INTO `borrow_order` VALUES (56, 2, 8, '2026-03-06 04:24:00', '2026-04-05 04:24:00', '2026-03-09 04:24:00', 1, 1);
INSERT INTO `borrow_order` VALUES (57, 1, 13, '2026-03-06 16:31:00', '2026-04-05 16:31:00', '2026-03-06 16:31:00', 1, 1);
INSERT INTO `borrow_order` VALUES (58, 2, 13, '2026-03-03 01:11:00', '2026-04-02 01:11:00', '2026-03-09 01:11:00', 1, 1);
INSERT INTO `borrow_order` VALUES (59, 3, 11, '2026-03-06 09:02:00', '2026-04-05 09:02:00', '2026-03-12 09:02:00', 1, 1);
INSERT INTO `borrow_order` VALUES (73, 2, 13, '2026-03-04 08:09:00', '2026-04-03 08:09:00', '2026-03-06 08:09:00', 1, 1);
INSERT INTO `borrow_order` VALUES (74, 2, 11, '2026-03-05 16:29:00', '2026-04-04 16:29:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (75, 1, 2, '2026-03-08 00:18:00', '2026-04-07 00:18:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (76, 1, 3, '2026-03-07 15:01:00', '2026-04-06 15:01:00', '2026-03-11 15:01:00', 1, 1);
INSERT INTO `borrow_order` VALUES (77, 1, 16, '2026-03-04 08:03:00', '2026-04-03 08:03:00', '2026-03-05 08:03:00', 1, 1);
INSERT INTO `borrow_order` VALUES (78, 2, 2, '2026-03-08 08:44:00', '2026-04-07 08:44:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (79, 3, 6, '2026-03-02 23:59:00', '2026-04-01 23:59:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (80, 2, 12, '2026-03-02 12:44:00', '2026-04-01 12:44:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (81, 2, 8, '2026-03-02 06:41:00', '2026-04-01 06:41:00', '2026-03-03 06:41:00', 1, 1);
INSERT INTO `borrow_order` VALUES (82, 3, 3, '2026-03-03 22:08:00', '2026-04-02 22:08:00', '2026-03-05 22:08:00', 1, 1);
INSERT INTO `borrow_order` VALUES (83, 1, 8, '2026-03-06 15:23:00', '2026-04-05 15:23:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (84, 2, 5, '2026-03-05 23:03:00', '2026-04-04 23:03:00', '2026-03-05 23:03:00', 1, 1);
INSERT INTO `borrow_order` VALUES (85, 2, 13, '2026-03-02 06:36:00', '2026-04-01 06:36:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (86, 2, 13, '2026-03-05 11:33:00', '2026-04-04 11:33:00', '2026-03-08 11:33:00', 1, 1);
INSERT INTO `borrow_order` VALUES (87, 1, 1, '2026-03-08 05:09:00', '2026-04-07 05:09:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (88, 3, 14, '2026-03-03 01:54:00', '2026-04-02 01:54:00', '2026-03-05 01:54:00', 1, 1);
INSERT INTO `borrow_order` VALUES (89, 2, 4, '2026-03-06 06:25:00', '2026-04-05 06:25:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (90, 1, 14, '2026-03-05 20:02:00', '2026-04-04 20:02:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (91, 2, 15, '2026-03-01 23:57:00', '2026-03-31 23:57:00', '2026-03-04 23:57:00', 1, 1);
INSERT INTO `borrow_order` VALUES (92, 2, 11, '2026-03-04 04:23:00', '2026-04-03 04:23:00', '2026-03-06 04:23:00', 1, 1);
INSERT INTO `borrow_order` VALUES (93, 2, 2, '2026-03-07 02:48:00', '2026-04-06 02:48:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (94, 2, 11, '2026-03-07 14:02:00', '2026-04-06 14:02:00', '2026-03-13 14:02:00', 1, 1);
INSERT INTO `borrow_order` VALUES (95, 1, 1, '2026-03-02 20:44:00', '2026-04-01 20:44:00', '2026-03-02 20:44:00', 1, 1);
INSERT INTO `borrow_order` VALUES (96, 2, 16, '2026-03-01 18:52:00', '2026-03-31 18:52:00', '2026-03-07 18:52:00', 1, 1);
INSERT INTO `borrow_order` VALUES (97, 3, 9, '2026-03-02 19:00:00', '2026-04-01 19:00:00', '2026-03-04 19:00:00', 1, 1);
INSERT INTO `borrow_order` VALUES (98, 1, 10, '2026-03-03 14:07:00', '2026-04-02 14:07:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (99, 3, 16, '2026-03-04 08:44:00', '2026-04-03 08:44:00', '2026-03-05 08:44:00', 1, 1);
INSERT INTO `borrow_order` VALUES (100, 3, 4, '2026-03-05 22:19:00', '2026-04-04 22:19:00', '2026-03-09 22:19:00', 1, 1);
INSERT INTO `borrow_order` VALUES (101, 2, 2, '2026-03-05 00:30:00', '2026-04-04 00:30:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (102, 2, 13, '2026-03-05 00:28:00', '2026-04-04 00:28:00', '2026-03-05 00:28:00', 1, 1);
INSERT INTO `borrow_order` VALUES (103, 2, 3, '2026-03-05 20:45:00', '2026-04-04 20:45:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (104, 2, 1, '2026-03-01 23:17:00', '2026-03-31 23:17:00', '2026-03-04 23:17:00', 1, 1);
INSERT INTO `borrow_order` VALUES (105, 2, 16, '2026-03-03 02:59:00', '2026-04-02 02:59:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (106, 2, 2, '2026-03-06 14:24:00', '2026-04-05 14:24:00', '2026-03-12 14:24:00', 1, 1);
INSERT INTO `borrow_order` VALUES (107, 1, 1, '2026-03-06 02:20:00', '2026-04-05 02:20:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (108, 2, 10, '2026-03-04 08:19:00', '2026-04-03 08:19:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (109, 2, 3, '2026-03-02 01:38:00', '2026-04-01 01:38:00', '2026-03-03 01:38:00', 1, 1);
INSERT INTO `borrow_order` VALUES (110, 2, 9, '2026-03-07 01:13:00', '2026-04-06 01:13:00', '2026-03-09 01:13:00', 1, 1);
INSERT INTO `borrow_order` VALUES (111, 3, 15, '2026-03-04 23:24:00', '2026-04-03 23:24:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (112, 2, 10, '2026-03-04 04:49:00', '2026-04-03 04:49:00', '2026-03-07 04:49:00', 1, 1);
INSERT INTO `borrow_order` VALUES (113, 3, 9, '2026-03-02 12:49:00', '2026-04-01 12:49:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (114, 2, 10, '2026-03-04 04:33:00', '2026-04-03 04:33:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (115, 1, 7, '2026-03-04 23:19:00', '2026-04-03 23:19:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (116, 1, 12, '2026-03-03 21:54:00', '2026-04-02 21:54:00', '2026-03-04 21:54:00', 1, 1);
INSERT INTO `borrow_order` VALUES (117, 3, 12, '2026-03-03 06:13:00', '2026-04-02 06:13:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (118, 2, 12, '2026-03-05 02:19:00', '2026-04-04 02:19:00', '2026-03-10 02:19:00', 1, 1);
INSERT INTO `borrow_order` VALUES (119, 1, 11, '2026-03-05 23:49:00', '2026-04-04 23:49:00', '2026-03-10 23:49:00', 1, 1);
INSERT INTO `borrow_order` VALUES (120, 1, 2, '2026-03-06 14:39:00', '2026-04-05 14:39:00', '2026-03-09 14:39:00', 1, 1);
INSERT INTO `borrow_order` VALUES (121, 3, 7, '2026-03-03 07:05:00', '2026-04-02 07:05:00', '2026-03-09 07:05:00', 1, 1);
INSERT INTO `borrow_order` VALUES (122, 1, 11, '2026-03-04 17:57:00', '2026-04-03 17:57:00', '2026-03-09 17:57:00', 1, 1);
INSERT INTO `borrow_order` VALUES (136, 2, 17, '2026-03-06 04:26:00', '2026-04-05 04:26:00', '2026-03-12 04:26:00', 1, 1);
INSERT INTO `borrow_order` VALUES (137, 2, 4, '2026-03-06 09:42:00', '2026-04-05 09:42:00', '2026-03-11 09:42:00', 1, 1);
INSERT INTO `borrow_order` VALUES (138, 2, 12, '2026-03-04 15:24:00', '2026-04-03 15:24:00', '2026-03-05 15:24:00', 1, 1);
INSERT INTO `borrow_order` VALUES (139, 1, 11, '2026-03-04 04:22:00', '2026-04-03 04:22:00', '2026-03-07 04:22:00', 1, 1);
INSERT INTO `borrow_order` VALUES (140, 2, 10, '2026-03-04 07:32:00', '2026-04-03 07:32:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (141, 3, 12, '2026-03-05 01:20:00', '2026-04-04 01:20:00', '2026-03-07 01:20:00', 1, 1);
INSERT INTO `borrow_order` VALUES (142, 2, 10, '2026-03-03 06:09:00', '2026-04-02 06:09:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (143, 2, 12, '2026-03-03 00:40:00', '2026-04-02 00:40:00', '2026-03-05 00:40:00', 1, 1);
INSERT INTO `borrow_order` VALUES (144, 1, 8, '2026-03-02 12:37:00', '2026-04-01 12:37:00', '2026-03-06 12:37:00', 1, 1);
INSERT INTO `borrow_order` VALUES (145, 2, 9, '2026-03-08 08:50:00', '2026-04-07 08:50:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (146, 3, 18, '2026-03-07 16:09:00', '2026-04-06 16:09:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (147, 2, 5, '2026-03-04 21:15:00', '2026-04-03 21:15:00', '2026-03-09 21:15:00', 1, 1);
INSERT INTO `borrow_order` VALUES (148, 3, 15, '2026-03-05 03:26:00', '2026-04-04 03:26:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (149, 1, 8, '2026-03-03 05:40:00', '2026-04-02 05:40:00', '2026-03-08 05:40:00', 1, 1);
INSERT INTO `borrow_order` VALUES (150, 1, 3, '2026-03-06 19:04:00', '2026-04-05 19:04:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (151, 2, 24, '2026-03-06 11:19:00', '2026-04-05 11:19:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (152, 2, 24, '2026-03-03 14:24:00', '2026-04-02 14:24:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (153, 1, 5, '2026-03-04 05:05:00', '2026-04-03 05:05:00', '2026-03-04 05:05:00', 1, 1);
INSERT INTO `borrow_order` VALUES (154, 2, 23, '2026-03-02 09:38:00', '2026-04-01 09:38:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (155, 2, 6, '2026-03-04 23:39:00', '2026-04-03 23:39:00', '2026-03-04 23:39:00', 1, 1);
INSERT INTO `borrow_order` VALUES (156, 3, 3, '2026-03-02 09:53:00', '2026-04-01 09:53:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (157, 2, 10, '2026-03-03 15:20:00', '2026-04-02 15:20:00', '2026-03-04 15:20:00', 1, 1);
INSERT INTO `borrow_order` VALUES (158, 3, 2, '2026-03-07 15:13:00', '2026-04-06 15:13:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (159, 2, 10, '2026-03-08 00:55:00', '2026-04-07 00:55:00', '2026-03-08 00:55:00', 1, 1);
INSERT INTO `borrow_order` VALUES (160, 3, 8, '2026-03-05 02:15:00', '2026-04-04 02:15:00', '2026-03-07 02:15:00', 1, 1);
INSERT INTO `borrow_order` VALUES (161, 2, 20, '2026-03-05 01:31:00', '2026-04-04 01:31:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (162, 2, 3, '2026-03-03 21:51:00', '2026-04-02 21:51:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (163, 2, 13, '2026-03-02 23:42:00', '2026-04-01 23:42:00', '2026-03-02 23:42:00', 1, 1);
INSERT INTO `borrow_order` VALUES (164, 2, 17, '2026-03-05 19:49:00', '2026-04-04 19:49:00', '2026-03-11 19:49:00', 1, 1);
INSERT INTO `borrow_order` VALUES (165, 2, 12, '2026-03-01 10:22:00', '2026-03-31 10:22:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (166, 1, 16, '2026-03-02 00:21:00', '2026-04-01 00:21:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (167, 2, 4, '2026-03-04 09:37:00', '2026-04-03 09:37:00', '2026-03-10 09:37:00', 1, 1);
INSERT INTO `borrow_order` VALUES (168, 2, 23, '2026-03-02 08:32:00', '2026-04-01 08:32:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (169, 1, 10, '2026-03-01 15:26:00', '2026-03-31 15:26:00', '2026-03-06 15:26:00', 1, 1);
INSERT INTO `borrow_order` VALUES (170, 3, 4, '2026-03-06 13:31:00', '2026-04-05 13:31:00', '2026-03-08 13:31:00', 1, 1);
INSERT INTO `borrow_order` VALUES (171, 2, 4, '2026-03-06 13:06:00', '2026-04-05 13:06:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (172, 2, 16, '2026-03-04 23:45:00', '2026-04-03 23:45:00', NULL, 0, 1);
INSERT INTO `borrow_order` VALUES (173, 1, 10, '2026-03-03 22:25:00', '2026-04-02 22:25:00', '2026-03-04 22:25:00', 1, 1);
INSERT INTO `borrow_order` VALUES (174, 2, 21, '2026-03-03 10:55:00', '2026-04-02 10:55:00', '2026-03-07 10:55:00', 1, 1);
INSERT INTO `borrow_order` VALUES (175, 3, 3, '2026-03-03 20:46:00', '2026-04-02 20:46:00', '2026-03-08 20:46:00', 1, 1);

-- ----------------------------
-- Table structure for college_tb
-- ----------------------------
DROP TABLE IF EXISTS `college_tb`;
CREATE TABLE `college_tb`  (
  `college_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `college_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `professional` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`college_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of college_tb
-- ----------------------------
INSERT INTO `college_tb` VALUES (1, '计算机科学与技术学院', '计算机科学与技术');
INSERT INTO `college_tb` VALUES (2, '计算机科学与技术学院', '软件工程');
INSERT INTO `college_tb` VALUES (3, '计算机科学与技术学院', '人工智能');
INSERT INTO `college_tb` VALUES (4, '商学院', '工商管理');
INSERT INTO `college_tb` VALUES (5, '商学院', '会计学');
INSERT INTO `college_tb` VALUES (6, '商学院', '金融学');
INSERT INTO `college_tb` VALUES (7, '医学院', '临床医学');
INSERT INTO `college_tb` VALUES (8, '医学院', '口腔医学');
INSERT INTO `college_tb` VALUES (9, '医学院', '护理学');
INSERT INTO `college_tb` VALUES (10, '艺术学院', '音乐表演');
INSERT INTO `college_tb` VALUES (11, '艺术学院', '视觉传达设计');
INSERT INTO `college_tb` VALUES (12, '艺术学院', '环境设计');
INSERT INTO `college_tb` VALUES (13, '工程学院', '机械工程');
INSERT INTO `college_tb` VALUES (14, '工程学院', '电气工程及其自动化');
INSERT INTO `college_tb` VALUES (15, '工程学院', '土木工程');
INSERT INTO `college_tb` VALUES (16, '法学院', '法学');
INSERT INTO `college_tb` VALUES (17, '法学院', '知识产权');
INSERT INTO `college_tb` VALUES (18, '外国语学院', '英语');
INSERT INTO `college_tb` VALUES (19, '外国语学院', '日语');
INSERT INTO `college_tb` VALUES (20, '外国语学院', '法语');
INSERT INTO `college_tb` VALUES (21, '计算机科学与技术学院', '网络空间安全');

-- ----------------------------
-- Table structure for faq_knowledge
-- ----------------------------
DROP TABLE IF EXISTS `faq_knowledge`;
CREATE TABLE `faq_knowledge`  (
  `faq_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'FAQ ID',
  `question` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '问题',
  `answer` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '答案',
  `keywords` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '关键词，逗号分隔',
  `category` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '分类：借阅规则、系统使用、其他',
  `created_at` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `updated_at` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`faq_id`) USING BTREE,
  INDEX `idx_category`(`category`) USING BTREE,
  INDEX `idx_keywords`(`keywords`(255)) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'FAQ知识库表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of faq_knowledge
-- ----------------------------
INSERT INTO `faq_knowledge` VALUES (1, '借阅时长是多久？', '标准借阅时长为30天。从借阅当天开始计算，到期日期会在借阅时自动设置为借阅时间+30天。', '借阅时长,借阅期限,多久,几天', '借阅规则', '2026-03-08 21:21:18', '2026-03-08 21:21:18');
INSERT INTO `faq_knowledge` VALUES (2, '借阅时长是多久', '标准借阅时长为30天', '借阅时长,借阅期限', '借阅规则', '2026-03-08 21:22:05', '2026-03-08 21:22:05');
INSERT INTO `faq_knowledge` VALUES (3, '我最多能借几本书', '单个用户最多可以同时借阅10本图书', '借阅数量,最多', '借阅规则', '2026-03-08 21:22:05', '2026-03-08 21:22:05');
INSERT INTO `faq_knowledge` VALUES (4, '如何借阅图书', '在系统中搜索图书后点击借阅按钮即可', '借阅流程,如何借阅', '借阅规则', '2026-03-08 21:22:05', '2026-03-08 21:22:05');

-- ----------------------------
-- Table structure for role_tb
-- ----------------------------
DROP TABLE IF EXISTS `role_tb`;
CREATE TABLE `role_tb`  (
  `role_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for traffic_monitor
-- ----------------------------
DROP TABLE IF EXISTS `traffic_monitor`;
CREATE TABLE `traffic_monitor`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '涓婚敭ID',
  `timestamp` datetime(0) NOT NULL COMMENT '鏃堕棿鎴',
  `traffic_count` int(0) NOT NULL COMMENT '浜烘祦閲忔暟鍊',
  `record_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '璁板綍绫诲瀷: HOURLY鎴朌AILY',
  `created_at` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '鍒涘缓鏃堕棿',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_timestamp`(`timestamp`) USING BTREE,
  INDEX `idx_record_type`(`record_type`) USING BTREE,
  INDEX `idx_timestamp_type`(`timestamp`, `record_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1394 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '浜烘祦鐩戞帶鏁版嵁琛' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of traffic_monitor
-- ----------------------------
INSERT INTO `traffic_monitor` VALUES (1071, '2026-03-03 00:00:00', 3840, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1072, '2026-03-04 00:00:00', 3259, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1073, '2026-03-05 00:00:00', 3872, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1074, '2026-03-06 00:00:00', 3983, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1075, '2026-03-07 00:00:00', 4502, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1076, '2026-03-08 00:00:00', 1169, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1077, '2026-03-09 00:00:00', 1266, 'DAILY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1078, '2026-03-09 00:00:00', 74, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1079, '2026-03-09 01:00:00', 71, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1080, '2026-03-09 02:00:00', 33, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1081, '2026-03-09 03:00:00', 53, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1082, '2026-03-09 04:00:00', 65, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1083, '2026-03-09 05:00:00', 69, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1084, '2026-03-09 06:00:00', 50, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1085, '2026-03-09 07:00:00', 42, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1086, '2026-03-09 08:00:00', 194, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1087, '2026-03-09 09:00:00', 372, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1088, '2026-03-09 10:00:00', 337, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1089, '2026-03-09 11:00:00', 397, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1090, '2026-03-09 12:00:00', 423, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1091, '2026-03-09 13:00:00', 381, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1092, '2026-03-09 14:00:00', 476, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1093, '2026-03-09 15:00:00', 362, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1094, '2026-03-09 16:00:00', 385, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1095, '2026-03-09 17:00:00', 379, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1096, '2026-03-09 18:00:00', 324, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1097, '2026-03-09 19:00:00', 232, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1098, '2026-03-09 20:00:00', 161, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1099, '2026-03-09 21:00:00', 99, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1100, '2026-03-09 22:00:00', 25, 'HOURLY', '2026-03-09 22:46:43');
INSERT INTO `traffic_monitor` VALUES (1101, '2026-03-09 23:00:00', 37, 'HOURLY', '2026-03-09 23:00:00');
INSERT INTO `traffic_monitor` VALUES (1102, '2026-03-10 00:00:00', 4640, 'DAILY', '2026-03-10 00:00:00');
INSERT INTO `traffic_monitor` VALUES (1103, '2026-03-10 00:00:00', 64, 'HOURLY', '2026-03-10 00:00:00');
INSERT INTO `traffic_monitor` VALUES (1104, '2026-03-10 21:00:00', 93, 'HOURLY', '2026-03-10 21:00:00');
INSERT INTO `traffic_monitor` VALUES (1105, '2026-03-10 22:00:00', 67, 'HOURLY', '2026-03-10 22:00:00');
INSERT INTO `traffic_monitor` VALUES (1106, '2026-03-10 23:00:00', 27, 'HOURLY', '2026-03-10 23:00:00');
INSERT INTO `traffic_monitor` VALUES (1107, '2026-03-12 17:00:00', 461, 'HOURLY', '2026-03-12 17:00:00');
INSERT INTO `traffic_monitor` VALUES (1108, '2026-03-12 00:00:00', 86, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1109, '2026-03-12 01:00:00', 59, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1110, '2026-03-12 02:00:00', 18, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1111, '2026-03-12 03:00:00', 25, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1112, '2026-03-12 04:00:00', 69, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1113, '2026-03-12 05:00:00', 73, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1114, '2026-03-12 06:00:00', 62, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1115, '2026-03-12 07:00:00', 26, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1116, '2026-03-12 08:00:00', 52, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1117, '2026-03-12 09:00:00', 249, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1118, '2026-03-12 10:00:00', 349, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1119, '2026-03-12 11:00:00', 205, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1120, '2026-03-12 12:00:00', 340, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1121, '2026-03-12 13:00:00', 297, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1122, '2026-03-12 14:00:00', 251, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1123, '2026-03-12 15:00:00', 408, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1124, '2026-03-12 16:00:00', 385, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1125, '2026-03-12 17:00:00', 204, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1126, '2026-03-12 18:00:00', 319, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1127, '2026-03-12 19:00:00', 35, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1128, '2026-03-12 20:00:00', 37, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1129, '2026-03-12 21:00:00', 21, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1130, '2026-03-12 22:00:00', 44, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1131, '2026-03-12 23:00:00', 17, 'HOURLY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1132, '2026-03-12 00:00:00', 3277, 'DAILY', '2026-03-12 17:13:56');
INSERT INTO `traffic_monitor` VALUES (1133, '2026-03-12 18:00:00', 305, 'HOURLY', '2026-03-12 18:00:00');
INSERT INTO `traffic_monitor` VALUES (1134, '2026-03-12 19:00:00', 90, 'HOURLY', '2026-03-12 19:00:00');
INSERT INTO `traffic_monitor` VALUES (1135, '2026-03-12 20:00:00', 80, 'HOURLY', '2026-03-12 20:00:00');
INSERT INTO `traffic_monitor` VALUES (1136, '2026-03-12 21:00:00', 106, 'HOURLY', '2026-03-12 21:00:00');
INSERT INTO `traffic_monitor` VALUES (1137, '2026-03-12 22:00:00', 47, 'HOURLY', '2026-03-12 22:00:00');
INSERT INTO `traffic_monitor` VALUES (1138, '2026-03-12 23:00:00', 8, 'HOURLY', '2026-03-12 23:00:00');
INSERT INTO `traffic_monitor` VALUES (1139, '2026-03-13 00:00:00', 3122, 'DAILY', '2026-03-13 00:00:00');
INSERT INTO `traffic_monitor` VALUES (1140, '2026-03-13 00:00:00', 21, 'HOURLY', '2026-03-13 00:00:00');
INSERT INTO `traffic_monitor` VALUES (1141, '2026-03-13 00:00:00', 34, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1142, '2026-03-13 01:00:00', 86, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1143, '2026-03-13 02:00:00', 77, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1144, '2026-03-13 03:00:00', 73, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1145, '2026-03-13 04:00:00', 36, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1146, '2026-03-13 05:00:00', 77, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1147, '2026-03-13 06:00:00', 60, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1148, '2026-03-13 07:00:00', 39, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1149, '2026-03-13 08:00:00', 1, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1150, '2026-03-13 09:00:00', 357, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1151, '2026-03-13 10:00:00', 206, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1152, '2026-03-13 11:00:00', 254, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1153, '2026-03-13 12:00:00', 250, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1154, '2026-03-13 13:00:00', 389, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1155, '2026-03-13 14:00:00', 363, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1156, '2026-03-13 15:00:00', 288, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1157, '2026-03-13 16:00:00', 216, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1158, '2026-03-13 17:00:00', 330, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1159, '2026-03-13 18:00:00', 282, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1160, '2026-03-13 19:00:00', 64, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1161, '2026-03-13 20:00:00', 1, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1162, '2026-03-13 21:00:00', 92, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1163, '2026-03-13 22:00:00', 7, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1164, '2026-03-13 23:00:00', 39, 'HOURLY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1165, '2026-03-13 00:00:00', 3594, 'DAILY', '2026-03-13 15:40:56');
INSERT INTO `traffic_monitor` VALUES (1166, '2026-03-13 00:00:00', 48, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1167, '2026-03-13 01:00:00', 69, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1168, '2026-03-13 02:00:00', 32, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1169, '2026-03-13 03:00:00', 41, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1170, '2026-03-13 04:00:00', 55, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1171, '2026-03-13 05:00:00', 41, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1172, '2026-03-13 06:00:00', 43, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1173, '2026-03-13 07:00:00', 63, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1174, '2026-03-13 08:00:00', 40, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1175, '2026-03-13 09:00:00', 358, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1176, '2026-03-13 10:00:00', 306, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1177, '2026-03-13 11:00:00', 342, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1178, '2026-03-13 12:00:00', 339, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1179, '2026-03-13 13:00:00', 426, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1180, '2026-03-13 14:00:00', 274, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1181, '2026-03-13 15:00:00', 401, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1182, '2026-03-13 16:00:00', 265, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1183, '2026-03-13 17:00:00', 335, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1184, '2026-03-13 18:00:00', 289, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1185, '2026-03-13 19:00:00', 82, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1186, '2026-03-13 20:00:00', 23, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1187, '2026-03-13 21:00:00', 95, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1188, '2026-03-13 22:00:00', 21, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1189, '2026-03-13 23:00:00', 37, 'HOURLY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1190, '2026-03-13 00:00:00', 2844, 'DAILY', '2026-03-13 17:56:13');
INSERT INTO `traffic_monitor` VALUES (1191, '2026-03-13 00:00:00', 45, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1192, '2026-03-13 01:00:00', 73, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1193, '2026-03-13 02:00:00', 27, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1194, '2026-03-13 03:00:00', 56, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1195, '2026-03-13 04:00:00', 1, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1196, '2026-03-13 05:00:00', 55, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1197, '2026-03-13 06:00:00', 32, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1198, '2026-03-13 07:00:00', 40, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1199, '2026-03-13 08:00:00', 41, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1200, '2026-03-13 09:00:00', 298, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1201, '2026-03-13 10:00:00', 376, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1202, '2026-03-13 11:00:00', 314, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1203, '2026-03-13 12:00:00', 305, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1204, '2026-03-13 13:00:00', 258, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1205, '2026-03-13 14:00:00', 352, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1206, '2026-03-13 15:00:00', 195, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1207, '2026-03-13 16:00:00', 347, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1208, '2026-03-13 17:00:00', 236, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1209, '2026-03-13 18:00:00', 369, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1210, '2026-03-13 19:00:00', 38, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1211, '2026-03-13 20:00:00', 5, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1212, '2026-03-13 21:00:00', 22, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1213, '2026-03-13 22:00:00', 41, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1214, '2026-03-13 23:00:00', 6, 'HOURLY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1215, '2026-03-13 00:00:00', 4882, 'DAILY', '2026-03-13 18:03:51');
INSERT INTO `traffic_monitor` VALUES (1216, '2026-03-13 00:00:00', 18, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1217, '2026-03-13 01:00:00', 111, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1218, '2026-03-13 02:00:00', 63, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1219, '2026-03-13 03:00:00', 10, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1220, '2026-03-13 04:00:00', 23, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1221, '2026-03-13 05:00:00', 100, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1222, '2026-03-13 06:00:00', 0, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1223, '2026-03-13 07:00:00', 46, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1224, '2026-03-13 08:00:00', 53, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1225, '2026-03-13 09:00:00', 349, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1226, '2026-03-13 10:00:00', 363, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1227, '2026-03-13 11:00:00', 218, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1228, '2026-03-13 12:00:00', 288, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1229, '2026-03-13 13:00:00', 270, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1230, '2026-03-13 14:00:00', 287, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1231, '2026-03-13 15:00:00', 249, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1232, '2026-03-13 16:00:00', 438, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1233, '2026-03-13 17:00:00', 301, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1234, '2026-03-13 18:00:00', 374, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1235, '2026-03-13 19:00:00', 87, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1236, '2026-03-13 20:00:00', 36, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1237, '2026-03-13 21:00:00', 33, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1238, '2026-03-13 22:00:00', 61, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1239, '2026-03-13 23:00:00', 53, 'HOURLY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1240, '2026-03-13 00:00:00', 3675, 'DAILY', '2026-03-13 18:42:08');
INSERT INTO `traffic_monitor` VALUES (1241, '2026-03-13 00:00:00', 82, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1242, '2026-03-13 01:00:00', 107, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1243, '2026-03-13 02:00:00', 69, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1244, '2026-03-13 03:00:00', 14, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1245, '2026-03-13 04:00:00', 15, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1246, '2026-03-13 05:00:00', 11, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1247, '2026-03-13 06:00:00', 24, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1248, '2026-03-13 07:00:00', 57, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1249, '2026-03-13 08:00:00', 22, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1250, '2026-03-13 09:00:00', 391, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1251, '2026-03-13 10:00:00', 388, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1252, '2026-03-13 11:00:00', 279, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1253, '2026-03-13 12:00:00', 379, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1254, '2026-03-13 13:00:00', 312, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1255, '2026-03-13 14:00:00', 310, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1256, '2026-03-13 15:00:00', 226, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1257, '2026-03-13 16:00:00', 212, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1258, '2026-03-13 17:00:00', 198, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1259, '2026-03-13 18:00:00', 359, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1260, '2026-03-13 19:00:00', 49, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1261, '2026-03-13 20:00:00', 76, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1262, '2026-03-13 21:00:00', 48, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1263, '2026-03-13 22:00:00', 41, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1264, '2026-03-13 23:00:00', 48, 'HOURLY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1265, '2026-03-13 00:00:00', 2829, 'DAILY', '2026-03-13 18:57:11');
INSERT INTO `traffic_monitor` VALUES (1266, '2026-03-13 19:00:00', 40, 'HOURLY', '2026-03-13 19:00:00');
INSERT INTO `traffic_monitor` VALUES (1267, '2026-03-13 20:00:00', 4, 'HOURLY', '2026-03-13 20:00:00');
INSERT INTO `traffic_monitor` VALUES (1268, '2026-03-13 21:00:00', 19, 'HOURLY', '2026-03-13 21:00:00');
INSERT INTO `traffic_monitor` VALUES (1269, '2026-03-13 00:00:00', 49, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1270, '2026-03-13 01:00:00', 41, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1271, '2026-03-13 02:00:00', 80, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1272, '2026-03-13 03:00:00', 34, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1273, '2026-03-13 04:00:00', 79, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1274, '2026-03-13 05:00:00', 18, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1275, '2026-03-13 06:00:00', 49, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1276, '2026-03-13 07:00:00', 57, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1277, '2026-03-13 08:00:00', 62, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1278, '2026-03-13 09:00:00', 264, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1279, '2026-03-13 10:00:00', 214, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1280, '2026-03-13 11:00:00', 385, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1281, '2026-03-13 12:00:00', 192, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1282, '2026-03-13 13:00:00', 255, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1283, '2026-03-13 14:00:00', 450, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1284, '2026-03-13 15:00:00', 363, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1285, '2026-03-13 16:00:00', 272, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1286, '2026-03-13 17:00:00', 434, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1287, '2026-03-13 18:00:00', 427, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1288, '2026-03-13 19:00:00', 80, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1289, '2026-03-13 20:00:00', 25, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1290, '2026-03-13 21:00:00', 51, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1291, '2026-03-13 22:00:00', 38, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1292, '2026-03-13 23:00:00', 14, 'HOURLY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1293, '2026-03-13 00:00:00', 4232, 'DAILY', '2026-03-13 21:22:49');
INSERT INTO `traffic_monitor` VALUES (1294, '2026-03-13 00:00:00', 92, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1295, '2026-03-13 01:00:00', 29, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1296, '2026-03-13 02:00:00', 74, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1297, '2026-03-13 03:00:00', 75, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1298, '2026-03-13 04:00:00', 51, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1299, '2026-03-13 05:00:00', 36, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1300, '2026-03-13 06:00:00', 18, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1301, '2026-03-13 07:00:00', 66, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1302, '2026-03-13 08:00:00', 76, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1303, '2026-03-13 09:00:00', 396, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1304, '2026-03-13 10:00:00', 305, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1305, '2026-03-13 11:00:00', 315, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1306, '2026-03-13 12:00:00', 261, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1307, '2026-03-13 13:00:00', 255, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1308, '2026-03-13 14:00:00', 282, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1309, '2026-03-13 15:00:00', 378, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1310, '2026-03-13 16:00:00', 352, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1311, '2026-03-13 17:00:00', 214, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1312, '2026-03-13 18:00:00', 260, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1313, '2026-03-13 19:00:00', 68, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1314, '2026-03-13 20:00:00', 10, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1315, '2026-03-13 21:00:00', 73, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1316, '2026-03-13 22:00:00', 109, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1317, '2026-03-13 23:00:00', 70, 'HOURLY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1318, '2026-03-13 00:00:00', 4141, 'DAILY', '2026-03-13 21:36:03');
INSERT INTO `traffic_monitor` VALUES (1319, '2026-03-13 00:00:00', 4, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1320, '2026-03-13 01:00:00', 41, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1321, '2026-03-13 02:00:00', 26, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1322, '2026-03-13 03:00:00', 85, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1323, '2026-03-13 04:00:00', 83, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1324, '2026-03-13 05:00:00', 50, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1325, '2026-03-13 06:00:00', 101, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1326, '2026-03-13 07:00:00', 6, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1327, '2026-03-13 08:00:00', 29, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1328, '2026-03-13 09:00:00', 300, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1329, '2026-03-13 10:00:00', 209, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1330, '2026-03-13 11:00:00', 278, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1331, '2026-03-13 12:00:00', 171, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1332, '2026-03-13 13:00:00', 316, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1333, '2026-03-13 14:00:00', 267, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1334, '2026-03-13 15:00:00', 329, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1335, '2026-03-13 16:00:00', 425, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1336, '2026-03-13 17:00:00', 246, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1337, '2026-03-13 18:00:00', 205, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1338, '2026-03-13 19:00:00', 1, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1339, '2026-03-13 20:00:00', 44, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1340, '2026-03-13 21:00:00', 44, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1341, '2026-03-13 22:00:00', 71, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1342, '2026-03-13 23:00:00', 54, 'HOURLY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1343, '2026-03-13 00:00:00', 3550, 'DAILY', '2026-03-13 21:52:21');
INSERT INTO `traffic_monitor` VALUES (1344, '2026-03-13 00:00:00', 106, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1345, '2026-03-13 01:00:00', 13, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1346, '2026-03-13 02:00:00', 100, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1347, '2026-03-13 03:00:00', 25, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1348, '2026-03-13 04:00:00', 52, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1349, '2026-03-13 05:00:00', 7, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1350, '2026-03-13 06:00:00', 69, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1351, '2026-03-13 07:00:00', 63, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1352, '2026-03-13 08:00:00', 45, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1353, '2026-03-13 09:00:00', 419, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1354, '2026-03-13 10:00:00', 284, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1355, '2026-03-13 11:00:00', 237, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1356, '2026-03-13 12:00:00', 240, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1357, '2026-03-13 13:00:00', 321, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1358, '2026-03-13 14:00:00', 339, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1359, '2026-03-13 15:00:00', 403, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1360, '2026-03-13 16:00:00', 342, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1361, '2026-03-13 17:00:00', 296, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1362, '2026-03-13 18:00:00', 205, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1363, '2026-03-13 19:00:00', 90, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1364, '2026-03-13 20:00:00', 98, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1365, '2026-03-13 21:00:00', 95, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1366, '2026-03-13 22:00:00', 42, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1367, '2026-03-13 23:00:00', 17, 'HOURLY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1368, '2026-03-13 00:00:00', 3763, 'DAILY', '2026-03-13 21:55:18');
INSERT INTO `traffic_monitor` VALUES (1369, '2026-03-13 00:00:00', 81, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1370, '2026-03-13 01:00:00', 12, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1371, '2026-03-13 02:00:00', 22, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1372, '2026-03-13 03:00:00', 11, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1373, '2026-03-13 04:00:00', 49, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1374, '2026-03-13 05:00:00', 26, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1375, '2026-03-13 06:00:00', 63, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1376, '2026-03-13 07:00:00', 11, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1377, '2026-03-13 08:00:00', 30, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1378, '2026-03-13 09:00:00', 221, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1379, '2026-03-13 10:00:00', 427, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1380, '2026-03-13 11:00:00', 281, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1381, '2026-03-13 12:00:00', 370, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1382, '2026-03-13 13:00:00', 417, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1383, '2026-03-13 14:00:00', 397, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1384, '2026-03-13 15:00:00', 321, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1385, '2026-03-13 16:00:00', 188, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1386, '2026-03-13 17:00:00', 268, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1387, '2026-03-13 18:00:00', 300, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1388, '2026-03-13 19:00:00', 12, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1389, '2026-03-13 20:00:00', 87, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1390, '2026-03-13 21:00:00', 25, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1391, '2026-03-13 22:00:00', 81, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1392, '2026-03-13 23:00:00', 63, 'HOURLY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1393, '2026-03-13 00:00:00', 3810, 'DAILY', '2026-03-13 21:58:37');
INSERT INTO `traffic_monitor` VALUES (1394, '2026-03-13 22:00:00', 35, 'HOURLY', '2026-03-13 22:00:00');

-- ----------------------------
-- Table structure for user_college_rel_tb
-- ----------------------------
DROP TABLE IF EXISTS `user_college_rel_tb`;
CREATE TABLE `user_college_rel_tb`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NULL DEFAULT NULL,
  `college_id` bigint(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 424 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_college_rel_tb
-- ----------------------------
INSERT INTO `user_college_rel_tb` VALUES (1, 1, 1);
INSERT INTO `user_college_rel_tb` VALUES (2, 2, 2);
INSERT INTO `user_college_rel_tb` VALUES (3, 3, 3);
INSERT INTO `user_college_rel_tb` VALUES (4, 4, 4);
INSERT INTO `user_college_rel_tb` VALUES (5, 5, 5);
INSERT INTO `user_college_rel_tb` VALUES (6, 6, 6);
INSERT INTO `user_college_rel_tb` VALUES (7, 7, 7);
INSERT INTO `user_college_rel_tb` VALUES (8, 8, 8);
INSERT INTO `user_college_rel_tb` VALUES (9, 9, 9);
INSERT INTO `user_college_rel_tb` VALUES (10, 10, 10);
INSERT INTO `user_college_rel_tb` VALUES (11, 11, 11);
INSERT INTO `user_college_rel_tb` VALUES (12, 12, 12);
INSERT INTO `user_college_rel_tb` VALUES (13, 13, 13);
INSERT INTO `user_college_rel_tb` VALUES (14, 14, 14);
INSERT INTO `user_college_rel_tb` VALUES (15, 15, 15);
INSERT INTO `user_college_rel_tb` VALUES (16, 16, 16);
INSERT INTO `user_college_rel_tb` VALUES (17, 17, 17);
INSERT INTO `user_college_rel_tb` VALUES (18, 18, 18);
INSERT INTO `user_college_rel_tb` VALUES (19, 19, 19);
INSERT INTO `user_college_rel_tb` VALUES (20, 20, 20);
INSERT INTO `user_college_rel_tb` VALUES (24, 23, 11);
INSERT INTO `user_college_rel_tb` VALUES (25, 24, 11);
INSERT INTO `user_college_rel_tb` VALUES (30, 21, 11);
INSERT INTO `user_college_rel_tb` VALUES (31, 22, 11);
INSERT INTO `user_college_rel_tb` VALUES (32, 23, 11);
INSERT INTO `user_college_rel_tb` VALUES (33, 24, 11);
INSERT INTO `user_college_rel_tb` VALUES (34, 25, 11);
INSERT INTO `user_college_rel_tb` VALUES (35, 26, 11);
INSERT INTO `user_college_rel_tb` VALUES (36, 27, 11);
INSERT INTO `user_college_rel_tb` VALUES (37, 28, 11);
INSERT INTO `user_college_rel_tb` VALUES (38, 29, 11);
INSERT INTO `user_college_rel_tb` VALUES (39, 30, 11);
INSERT INTO `user_college_rel_tb` VALUES (40, 31, 11);
INSERT INTO `user_college_rel_tb` VALUES (41, 32, 15);
INSERT INTO `user_college_rel_tb` VALUES (42, 33, 1);
INSERT INTO `user_college_rel_tb` VALUES (43, 34, 9);
INSERT INTO `user_college_rel_tb` VALUES (44, 35, 1);
INSERT INTO `user_college_rel_tb` VALUES (45, 36, 1);
INSERT INTO `user_college_rel_tb` VALUES (46, 37, 2);
INSERT INTO `user_college_rel_tb` VALUES (47, 38, 2);
INSERT INTO `user_college_rel_tb` VALUES (48, 39, 3);
INSERT INTO `user_college_rel_tb` VALUES (49, 40, 3);
INSERT INTO `user_college_rel_tb` VALUES (50, 41, 4);
INSERT INTO `user_college_rel_tb` VALUES (51, 42, 4);
INSERT INTO `user_college_rel_tb` VALUES (52, 43, 5);
INSERT INTO `user_college_rel_tb` VALUES (53, 44, 5);
INSERT INTO `user_college_rel_tb` VALUES (54, 45, 6);
INSERT INTO `user_college_rel_tb` VALUES (55, 46, 6);
INSERT INTO `user_college_rel_tb` VALUES (56, 47, 7);
INSERT INTO `user_college_rel_tb` VALUES (57, 48, 7);
INSERT INTO `user_college_rel_tb` VALUES (58, 49, 8);
INSERT INTO `user_college_rel_tb` VALUES (59, 50, 8);
INSERT INTO `user_college_rel_tb` VALUES (60, 51, 9);
INSERT INTO `user_college_rel_tb` VALUES (61, 52, 9);
INSERT INTO `user_college_rel_tb` VALUES (62, 53, 10);
INSERT INTO `user_college_rel_tb` VALUES (63, 54, 10);
INSERT INTO `user_college_rel_tb` VALUES (64, 55, 11);
INSERT INTO `user_college_rel_tb` VALUES (65, 56, 11);
INSERT INTO `user_college_rel_tb` VALUES (66, 57, 12);
INSERT INTO `user_college_rel_tb` VALUES (67, 58, 12);
INSERT INTO `user_college_rel_tb` VALUES (68, 59, 13);
INSERT INTO `user_college_rel_tb` VALUES (69, 60, 13);
INSERT INTO `user_college_rel_tb` VALUES (70, 61, 14);
INSERT INTO `user_college_rel_tb` VALUES (71, 62, 14);
INSERT INTO `user_college_rel_tb` VALUES (72, 63, 15);
INSERT INTO `user_college_rel_tb` VALUES (73, 64, 15);
INSERT INTO `user_college_rel_tb` VALUES (74, 65, 16);
INSERT INTO `user_college_rel_tb` VALUES (75, 66, 16);
INSERT INTO `user_college_rel_tb` VALUES (76, 67, 17);
INSERT INTO `user_college_rel_tb` VALUES (77, 68, 17);
INSERT INTO `user_college_rel_tb` VALUES (78, 69, 18);
INSERT INTO `user_college_rel_tb` VALUES (79, 70, 18);
INSERT INTO `user_college_rel_tb` VALUES (80, 71, 19);
INSERT INTO `user_college_rel_tb` VALUES (81, 72, 19);
INSERT INTO `user_college_rel_tb` VALUES (82, 73, 20);
INSERT INTO `user_college_rel_tb` VALUES (83, 74, 20);
INSERT INTO `user_college_rel_tb` VALUES (84, 75, 21);
INSERT INTO `user_college_rel_tb` VALUES (85, 76, 1);
INSERT INTO `user_college_rel_tb` VALUES (86, 77, 1);
INSERT INTO `user_college_rel_tb` VALUES (87, 78, 2);
INSERT INTO `user_college_rel_tb` VALUES (88, 79, 2);
INSERT INTO `user_college_rel_tb` VALUES (89, 80, 3);
INSERT INTO `user_college_rel_tb` VALUES (90, 81, 3);
INSERT INTO `user_college_rel_tb` VALUES (91, 82, 4);
INSERT INTO `user_college_rel_tb` VALUES (92, 83, 4);
INSERT INTO `user_college_rel_tb` VALUES (93, 84, 5);
INSERT INTO `user_college_rel_tb` VALUES (94, 85, 5);
INSERT INTO `user_college_rel_tb` VALUES (95, 86, 6);
INSERT INTO `user_college_rel_tb` VALUES (96, 87, 6);
INSERT INTO `user_college_rel_tb` VALUES (97, 88, 7);
INSERT INTO `user_college_rel_tb` VALUES (98, 89, 7);
INSERT INTO `user_college_rel_tb` VALUES (99, 90, 8);
INSERT INTO `user_college_rel_tb` VALUES (100, 91, 8);
INSERT INTO `user_college_rel_tb` VALUES (101, 92, 9);
INSERT INTO `user_college_rel_tb` VALUES (102, 93, 9);
INSERT INTO `user_college_rel_tb` VALUES (103, 94, 10);
INSERT INTO `user_college_rel_tb` VALUES (104, 95, 10);
INSERT INTO `user_college_rel_tb` VALUES (105, 96, 11);
INSERT INTO `user_college_rel_tb` VALUES (106, 97, 12);
INSERT INTO `user_college_rel_tb` VALUES (107, 98, 13);
INSERT INTO `user_college_rel_tb` VALUES (108, 99, 14);
INSERT INTO `user_college_rel_tb` VALUES (109, 100, 15);
INSERT INTO `user_college_rel_tb` VALUES (110, 101, 16);
INSERT INTO `user_college_rel_tb` VALUES (111, 102, 17);
INSERT INTO `user_college_rel_tb` VALUES (112, 103, 19);
INSERT INTO `user_college_rel_tb` VALUES (113, 104, 1);
INSERT INTO `user_college_rel_tb` VALUES (114, 105, 1);
INSERT INTO `user_college_rel_tb` VALUES (115, 106, 2);
INSERT INTO `user_college_rel_tb` VALUES (116, 107, 2);
INSERT INTO `user_college_rel_tb` VALUES (117, 108, 3);
INSERT INTO `user_college_rel_tb` VALUES (118, 109, 3);
INSERT INTO `user_college_rel_tb` VALUES (119, 110, 4);
INSERT INTO `user_college_rel_tb` VALUES (120, 111, 4);
INSERT INTO `user_college_rel_tb` VALUES (121, 112, 5);
INSERT INTO `user_college_rel_tb` VALUES (122, 113, 5);
INSERT INTO `user_college_rel_tb` VALUES (123, 114, 6);
INSERT INTO `user_college_rel_tb` VALUES (124, 115, 6);
INSERT INTO `user_college_rel_tb` VALUES (125, 116, 7);
INSERT INTO `user_college_rel_tb` VALUES (126, 117, 7);
INSERT INTO `user_college_rel_tb` VALUES (127, 118, 8);
INSERT INTO `user_college_rel_tb` VALUES (128, 119, 8);
INSERT INTO `user_college_rel_tb` VALUES (129, 120, 9);
INSERT INTO `user_college_rel_tb` VALUES (130, 121, 9);
INSERT INTO `user_college_rel_tb` VALUES (131, 122, 10);
INSERT INTO `user_college_rel_tb` VALUES (132, 123, 10);
INSERT INTO `user_college_rel_tb` VALUES (133, 124, 11);
INSERT INTO `user_college_rel_tb` VALUES (134, 125, 12);
INSERT INTO `user_college_rel_tb` VALUES (135, 126, 13);
INSERT INTO `user_college_rel_tb` VALUES (136, 127, 14);
INSERT INTO `user_college_rel_tb` VALUES (137, 128, 15);
INSERT INTO `user_college_rel_tb` VALUES (138, 129, 16);
INSERT INTO `user_college_rel_tb` VALUES (139, 130, 17);
INSERT INTO `user_college_rel_tb` VALUES (140, 131, 1);
INSERT INTO `user_college_rel_tb` VALUES (141, 132, 1);
INSERT INTO `user_college_rel_tb` VALUES (142, 133, 2);
INSERT INTO `user_college_rel_tb` VALUES (143, 134, 2);
INSERT INTO `user_college_rel_tb` VALUES (144, 135, 3);
INSERT INTO `user_college_rel_tb` VALUES (145, 136, 3);
INSERT INTO `user_college_rel_tb` VALUES (146, 137, 4);
INSERT INTO `user_college_rel_tb` VALUES (147, 138, 4);
INSERT INTO `user_college_rel_tb` VALUES (148, 139, 5);
INSERT INTO `user_college_rel_tb` VALUES (149, 140, 5);
INSERT INTO `user_college_rel_tb` VALUES (150, 141, 6);
INSERT INTO `user_college_rel_tb` VALUES (151, 142, 6);
INSERT INTO `user_college_rel_tb` VALUES (152, 143, 7);
INSERT INTO `user_college_rel_tb` VALUES (153, 144, 7);
INSERT INTO `user_college_rel_tb` VALUES (154, 145, 8);
INSERT INTO `user_college_rel_tb` VALUES (155, 146, 8);
INSERT INTO `user_college_rel_tb` VALUES (156, 147, 9);
INSERT INTO `user_college_rel_tb` VALUES (157, 148, 9);
INSERT INTO `user_college_rel_tb` VALUES (158, 149, 10);
INSERT INTO `user_college_rel_tb` VALUES (159, 150, 10);
INSERT INTO `user_college_rel_tb` VALUES (160, 151, 1);
INSERT INTO `user_college_rel_tb` VALUES (161, 152, 2);
INSERT INTO `user_college_rel_tb` VALUES (162, 153, 3);
INSERT INTO `user_college_rel_tb` VALUES (163, 154, 4);
INSERT INTO `user_college_rel_tb` VALUES (164, 155, 5);
INSERT INTO `user_college_rel_tb` VALUES (165, 156, 6);
INSERT INTO `user_college_rel_tb` VALUES (166, 157, 7);
INSERT INTO `user_college_rel_tb` VALUES (167, 158, 8);
INSERT INTO `user_college_rel_tb` VALUES (168, 159, 9);
INSERT INTO `user_college_rel_tb` VALUES (169, 160, 10);
INSERT INTO `user_college_rel_tb` VALUES (170, 161, 11);
INSERT INTO `user_college_rel_tb` VALUES (171, 162, 12);
INSERT INTO `user_college_rel_tb` VALUES (172, 163, 13);
INSERT INTO `user_college_rel_tb` VALUES (173, 164, 14);
INSERT INTO `user_college_rel_tb` VALUES (174, 165, 15);
INSERT INTO `user_college_rel_tb` VALUES (175, 166, 16);
INSERT INTO `user_college_rel_tb` VALUES (176, 167, 17);
INSERT INTO `user_college_rel_tb` VALUES (177, 168, 18);
INSERT INTO `user_college_rel_tb` VALUES (178, 169, 19);
INSERT INTO `user_college_rel_tb` VALUES (179, 170, 20);
INSERT INTO `user_college_rel_tb` VALUES (180, 171, 21);
INSERT INTO `user_college_rel_tb` VALUES (181, 172, 1);
INSERT INTO `user_college_rel_tb` VALUES (182, 173, 2);
INSERT INTO `user_college_rel_tb` VALUES (183, 174, 3);
INSERT INTO `user_college_rel_tb` VALUES (184, 175, 4);
INSERT INTO `user_college_rel_tb` VALUES (185, 176, 5);
INSERT INTO `user_college_rel_tb` VALUES (186, 177, 6);
INSERT INTO `user_college_rel_tb` VALUES (187, 178, 7);
INSERT INTO `user_college_rel_tb` VALUES (188, 179, 8);
INSERT INTO `user_college_rel_tb` VALUES (189, 180, 9);
INSERT INTO `user_college_rel_tb` VALUES (190, 181, 10);
INSERT INTO `user_college_rel_tb` VALUES (191, 182, 11);
INSERT INTO `user_college_rel_tb` VALUES (192, 183, 12);
INSERT INTO `user_college_rel_tb` VALUES (193, 184, 13);
INSERT INTO `user_college_rel_tb` VALUES (194, 185, 14);
INSERT INTO `user_college_rel_tb` VALUES (195, 186, 15);
INSERT INTO `user_college_rel_tb` VALUES (196, 187, 16);
INSERT INTO `user_college_rel_tb` VALUES (197, 188, 17);
INSERT INTO `user_college_rel_tb` VALUES (198, 189, 18);
INSERT INTO `user_college_rel_tb` VALUES (199, 190, 19);
INSERT INTO `user_college_rel_tb` VALUES (200, 191, 20);
INSERT INTO `user_college_rel_tb` VALUES (201, 192, 21);
INSERT INTO `user_college_rel_tb` VALUES (202, 193, 1);
INSERT INTO `user_college_rel_tb` VALUES (203, 194, 2);
INSERT INTO `user_college_rel_tb` VALUES (204, 195, 3);
INSERT INTO `user_college_rel_tb` VALUES (205, 196, 4);
INSERT INTO `user_college_rel_tb` VALUES (206, 197, 5);
INSERT INTO `user_college_rel_tb` VALUES (207, 198, 6);
INSERT INTO `user_college_rel_tb` VALUES (208, 199, 7);
INSERT INTO `user_college_rel_tb` VALUES (209, 200, 8);
INSERT INTO `user_college_rel_tb` VALUES (210, 201, 9);
INSERT INTO `user_college_rel_tb` VALUES (211, 202, 10);
INSERT INTO `user_college_rel_tb` VALUES (212, 203, 11);
INSERT INTO `user_college_rel_tb` VALUES (213, 204, 12);
INSERT INTO `user_college_rel_tb` VALUES (214, 205, 13);
INSERT INTO `user_college_rel_tb` VALUES (215, 206, 14);
INSERT INTO `user_college_rel_tb` VALUES (216, 207, 15);
INSERT INTO `user_college_rel_tb` VALUES (217, 208, 16);
INSERT INTO `user_college_rel_tb` VALUES (218, 209, 17);
INSERT INTO `user_college_rel_tb` VALUES (219, 210, 18);
INSERT INTO `user_college_rel_tb` VALUES (220, 211, 19);
INSERT INTO `user_college_rel_tb` VALUES (221, 212, 20);
INSERT INTO `user_college_rel_tb` VALUES (222, 213, 21);
INSERT INTO `user_college_rel_tb` VALUES (223, 214, 1);
INSERT INTO `user_college_rel_tb` VALUES (224, 215, 2);
INSERT INTO `user_college_rel_tb` VALUES (225, 216, 3);
INSERT INTO `user_college_rel_tb` VALUES (226, 217, 4);
INSERT INTO `user_college_rel_tb` VALUES (227, 218, 5);
INSERT INTO `user_college_rel_tb` VALUES (228, 219, 6);
INSERT INTO `user_college_rel_tb` VALUES (229, 220, 7);
INSERT INTO `user_college_rel_tb` VALUES (230, 221, 8);
INSERT INTO `user_college_rel_tb` VALUES (231, 222, 9);
INSERT INTO `user_college_rel_tb` VALUES (232, 223, 10);
INSERT INTO `user_college_rel_tb` VALUES (233, 224, 11);
INSERT INTO `user_college_rel_tb` VALUES (234, 225, 12);
INSERT INTO `user_college_rel_tb` VALUES (235, 226, 13);
INSERT INTO `user_college_rel_tb` VALUES (236, 227, 14);
INSERT INTO `user_college_rel_tb` VALUES (237, 228, 15);
INSERT INTO `user_college_rel_tb` VALUES (238, 229, 16);
INSERT INTO `user_college_rel_tb` VALUES (239, 230, 17);
INSERT INTO `user_college_rel_tb` VALUES (240, 231, 18);
INSERT INTO `user_college_rel_tb` VALUES (241, 232, 19);
INSERT INTO `user_college_rel_tb` VALUES (242, 233, 20);
INSERT INTO `user_college_rel_tb` VALUES (243, 234, 21);
INSERT INTO `user_college_rel_tb` VALUES (244, 235, 1);
INSERT INTO `user_college_rel_tb` VALUES (245, 236, 2);
INSERT INTO `user_college_rel_tb` VALUES (246, 237, 3);
INSERT INTO `user_college_rel_tb` VALUES (247, 238, 4);
INSERT INTO `user_college_rel_tb` VALUES (248, 239, 5);
INSERT INTO `user_college_rel_tb` VALUES (249, 240, 6);
INSERT INTO `user_college_rel_tb` VALUES (250, 241, 7);
INSERT INTO `user_college_rel_tb` VALUES (251, 242, 8);
INSERT INTO `user_college_rel_tb` VALUES (252, 243, 9);
INSERT INTO `user_college_rel_tb` VALUES (253, 244, 10);
INSERT INTO `user_college_rel_tb` VALUES (254, 245, 11);
INSERT INTO `user_college_rel_tb` VALUES (255, 246, 12);
INSERT INTO `user_college_rel_tb` VALUES (256, 247, 13);
INSERT INTO `user_college_rel_tb` VALUES (257, 248, 14);
INSERT INTO `user_college_rel_tb` VALUES (258, 249, 15);
INSERT INTO `user_college_rel_tb` VALUES (259, 250, 16);
INSERT INTO `user_college_rel_tb` VALUES (260, 251, 17);
INSERT INTO `user_college_rel_tb` VALUES (261, 252, 18);
INSERT INTO `user_college_rel_tb` VALUES (262, 253, 19);
INSERT INTO `user_college_rel_tb` VALUES (263, 254, 20);
INSERT INTO `user_college_rel_tb` VALUES (264, 255, 21);
INSERT INTO `user_college_rel_tb` VALUES (265, 256, 1);
INSERT INTO `user_college_rel_tb` VALUES (266, 257, 2);
INSERT INTO `user_college_rel_tb` VALUES (267, 258, 3);
INSERT INTO `user_college_rel_tb` VALUES (268, 259, 4);
INSERT INTO `user_college_rel_tb` VALUES (269, 260, 5);
INSERT INTO `user_college_rel_tb` VALUES (270, 261, 6);
INSERT INTO `user_college_rel_tb` VALUES (271, 262, 7);
INSERT INTO `user_college_rel_tb` VALUES (272, 263, 8);
INSERT INTO `user_college_rel_tb` VALUES (273, 264, 9);
INSERT INTO `user_college_rel_tb` VALUES (274, 265, 10);
INSERT INTO `user_college_rel_tb` VALUES (275, 266, 11);
INSERT INTO `user_college_rel_tb` VALUES (276, 267, 12);
INSERT INTO `user_college_rel_tb` VALUES (277, 268, 13);
INSERT INTO `user_college_rel_tb` VALUES (278, 269, 14);
INSERT INTO `user_college_rel_tb` VALUES (279, 270, 15);
INSERT INTO `user_college_rel_tb` VALUES (280, 271, 16);
INSERT INTO `user_college_rel_tb` VALUES (281, 272, 17);
INSERT INTO `user_college_rel_tb` VALUES (282, 273, 18);
INSERT INTO `user_college_rel_tb` VALUES (283, 274, 19);
INSERT INTO `user_college_rel_tb` VALUES (284, 275, 20);
INSERT INTO `user_college_rel_tb` VALUES (285, 276, 21);
INSERT INTO `user_college_rel_tb` VALUES (286, 277, 1);
INSERT INTO `user_college_rel_tb` VALUES (287, 278, 2);
INSERT INTO `user_college_rel_tb` VALUES (288, 279, 3);
INSERT INTO `user_college_rel_tb` VALUES (289, 280, 4);
INSERT INTO `user_college_rel_tb` VALUES (290, 281, 5);
INSERT INTO `user_college_rel_tb` VALUES (291, 282, 6);
INSERT INTO `user_college_rel_tb` VALUES (292, 283, 7);
INSERT INTO `user_college_rel_tb` VALUES (293, 284, 8);
INSERT INTO `user_college_rel_tb` VALUES (294, 285, 9);
INSERT INTO `user_college_rel_tb` VALUES (295, 286, 10);
INSERT INTO `user_college_rel_tb` VALUES (296, 287, 11);
INSERT INTO `user_college_rel_tb` VALUES (297, 288, 12);
INSERT INTO `user_college_rel_tb` VALUES (298, 289, 13);
INSERT INTO `user_college_rel_tb` VALUES (299, 290, 14);
INSERT INTO `user_college_rel_tb` VALUES (300, 291, 15);
INSERT INTO `user_college_rel_tb` VALUES (301, 292, 16);
INSERT INTO `user_college_rel_tb` VALUES (302, 293, 17);
INSERT INTO `user_college_rel_tb` VALUES (303, 294, 18);
INSERT INTO `user_college_rel_tb` VALUES (304, 295, 19);
INSERT INTO `user_college_rel_tb` VALUES (305, 296, 20);
INSERT INTO `user_college_rel_tb` VALUES (306, 297, 21);
INSERT INTO `user_college_rel_tb` VALUES (307, 298, 1);
INSERT INTO `user_college_rel_tb` VALUES (308, 299, 2);
INSERT INTO `user_college_rel_tb` VALUES (309, 300, 3);
INSERT INTO `user_college_rel_tb` VALUES (310, 301, 4);
INSERT INTO `user_college_rel_tb` VALUES (311, 302, 5);
INSERT INTO `user_college_rel_tb` VALUES (312, 303, 6);
INSERT INTO `user_college_rel_tb` VALUES (313, 304, 7);
INSERT INTO `user_college_rel_tb` VALUES (314, 305, 8);
INSERT INTO `user_college_rel_tb` VALUES (315, 306, 9);
INSERT INTO `user_college_rel_tb` VALUES (316, 307, 10);
INSERT INTO `user_college_rel_tb` VALUES (317, 308, 11);
INSERT INTO `user_college_rel_tb` VALUES (318, 309, 12);
INSERT INTO `user_college_rel_tb` VALUES (319, 310, 13);
INSERT INTO `user_college_rel_tb` VALUES (320, 311, 14);
INSERT INTO `user_college_rel_tb` VALUES (321, 312, 15);
INSERT INTO `user_college_rel_tb` VALUES (322, 313, 16);
INSERT INTO `user_college_rel_tb` VALUES (323, 314, 17);
INSERT INTO `user_college_rel_tb` VALUES (324, 315, 18);
INSERT INTO `user_college_rel_tb` VALUES (325, 316, 19);
INSERT INTO `user_college_rel_tb` VALUES (326, 317, 20);
INSERT INTO `user_college_rel_tb` VALUES (327, 318, 21);
INSERT INTO `user_college_rel_tb` VALUES (328, 319, 1);
INSERT INTO `user_college_rel_tb` VALUES (329, 320, 2);
INSERT INTO `user_college_rel_tb` VALUES (330, 321, 3);
INSERT INTO `user_college_rel_tb` VALUES (331, 322, 4);
INSERT INTO `user_college_rel_tb` VALUES (332, 323, 5);
INSERT INTO `user_college_rel_tb` VALUES (333, 324, 6);
INSERT INTO `user_college_rel_tb` VALUES (334, 325, 7);
INSERT INTO `user_college_rel_tb` VALUES (335, 326, 8);
INSERT INTO `user_college_rel_tb` VALUES (336, 327, 9);
INSERT INTO `user_college_rel_tb` VALUES (337, 328, 10);
INSERT INTO `user_college_rel_tb` VALUES (338, 329, 11);
INSERT INTO `user_college_rel_tb` VALUES (339, 330, 12);
INSERT INTO `user_college_rel_tb` VALUES (340, 331, 13);
INSERT INTO `user_college_rel_tb` VALUES (341, 332, 14);
INSERT INTO `user_college_rel_tb` VALUES (342, 333, 15);
INSERT INTO `user_college_rel_tb` VALUES (343, 334, 16);
INSERT INTO `user_college_rel_tb` VALUES (415, 335, 11);
INSERT INTO `user_college_rel_tb` VALUES (416, 336, 12);
INSERT INTO `user_college_rel_tb` VALUES (417, 337, 13);
INSERT INTO `user_college_rel_tb` VALUES (418, 338, 14);
INSERT INTO `user_college_rel_tb` VALUES (419, 339, 15);
INSERT INTO `user_college_rel_tb` VALUES (420, 340, 16);
INSERT INTO `user_college_rel_tb` VALUES (421, 341, 17);
INSERT INTO `user_college_rel_tb` VALUES (422, 342, 18);
INSERT INTO `user_college_rel_tb` VALUES (423, 343, 19);
INSERT INTO `user_college_rel_tb` VALUES (424, 344, 20);

-- ----------------------------
-- Table structure for user_tb
-- ----------------------------
DROP TABLE IF EXISTS `user_tb`;
CREATE TABLE `user_tb`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `student_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `studentno` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `username` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `userpass` varchar(400) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `real_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `phone` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `email` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `Yearofadmission` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `classes` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `cardno` varchar(150) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `borrow_status` int(0) NULL DEFAULT 0,
  `card_available` datetime(0) NULL DEFAULT NULL,
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `lastlogin_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 344 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_tb
-- ----------------------------
INSERT INTO `user_tb` VALUES (1, NULL, '20230001', 'student1', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138001', 'zhangsan@example.com', '2023', '计算机科学与技术1班', 'C20230001', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-15 09:30:00');
INSERT INTO `user_tb` VALUES (2, NULL, '20230002', 'student2', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138002', 'lisi@example.com', '2023', '软件工程2班', 'C20230002', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-16 10:15:00');
INSERT INTO `user_tb` VALUES (3, NULL, '20230003', 'student3', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138003', 'wangwu@example.com', '2023', '人工智能3班', 'C20230003', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-17 11:20:00');
INSERT INTO `user_tb` VALUES (4, NULL, '20230004', 'student4', 'e10adc3949ba59abbe56e057f20f883e', '赵梓涵', '13800138004', 'zhaoliu@example.com', '2023', '工商管理1班', 'C20230004', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-18 14:45:00');
INSERT INTO `user_tb` VALUES (5, NULL, '20230005', 'student5', 'e10adc3949ba59abbe56e057f20f883e', '刘诗涵', '13800138005', 'qianqi@example.com', '2023', '会计学2班', 'C20230005', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-19 15:30:00');
INSERT INTO `user_tb` VALUES (6, NULL, '20230006', 'student6', 'e10adc3949ba59abbe56e057f20f883e', '孙宇轩', '13800138006', 'sunba@example.com', '2023', '金融学3班', 'C20230006', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-20 16:20:00');
INSERT INTO `user_tb` VALUES (7, NULL, '20230007', 'student7', 'e10adc3949ba59abbe56e057f20f883e', '周雨桐', '13800138007', 'zhoujiu@example.com', '2023', '临床医学1班', 'C20230007', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-21 08:45:00');
INSERT INTO `user_tb` VALUES (8, NULL, '20230008', 'student8', 'e10adc3949ba59abbe56e057f20f883e', '吴梓豪', '13800138008', 'wushi@example.com', '2023', '口腔医学2班', 'C20230008', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-22 09:15:00');
INSERT INTO `user_tb` VALUES (9, NULL, '20230009', 'student9', 'e10adc3949ba59abbe56e057f20f883e', '郑欣怡', '13800138009', 'zhengshiyi@example.com', '2023', '护理学3班', 'C20230009', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-23 10:30:00');
INSERT INTO `user_tb` VALUES (10, NULL, '20230010', 'student10', 'e10adc3949ba59abbe56e057f20f883e', '王子轩', '13800138010', 'wangxiaoming@example.com', '2023', '音乐表演1班', 'C20230010', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-24 13:45:00');
INSERT INTO `user_tb` VALUES (11, NULL, '20230011', 'student11', 'e10adc3949ba59abbe56e057f20f883e', '李诗雅', '13800138011', 'lixiaohong@example.com', '2023', '视觉传达设计2班', 'C20230011', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-25 14:20:00');
INSERT INTO `user_tb` VALUES (12, NULL, '20230012', 'student12', 'e10adc3949ba59abbe56e057f20f883e', '张浩宇', '13800138012', 'zhangxiaogang@example.com', '2023', '环境设计3班', 'C20230012', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-26 15:10:00');
INSERT INTO `user_tb` VALUES (13, NULL, '20230013', 'student13', 'e10adc3949ba59abbe56e057f20f883e', '刘雨萱', '13800138013', 'liuxiaoli@example.com', '2023', '机械工程1班', 'C20230013', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-27 16:30:00');
INSERT INTO `user_tb` VALUES (14, NULL, '20230014', 'student14', 'e10adc3949ba59abbe56e057f20f883e', '陈俊杰', '13800138014', 'chenxiaohua@example.com', '2023', '电气工程2班', 'C20230014', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-28 09:45:00');
INSERT INTO `user_tb` VALUES (15, NULL, '20230015', 'student15', 'e10adc3949ba59abbe56e057f20f883e', '杨梓萱', '13800138015', 'yangxiaoqiang@example.com', '2023', '土木工程3班', 'C20230015', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-29 10:20:00');
INSERT INTO `user_tb` VALUES (16, NULL, '20230016', 'student16', 'e10adc3949ba59abbe56e057f20f883e', '黄思琪', '13800138016', 'huangxiaoyan@example.com', '2023', '法学1班', 'C20230016', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-30 11:15:00');
INSERT INTO `user_tb` VALUES (17, NULL, '20230017', 'student17', 'e10adc3949ba59abbe56e057f20f883e', '林宇航', '13800138017', 'linxiaofeng@example.com', '2023', '知识产权2班', 'C20230017', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-01-31 14:30:00');
INSERT INTO `user_tb` VALUES (18, NULL, '20230018', 'student18', 'e10adc3949ba59abbe56e057f20f883e', '徐雨涵', '13800138018', 'xuxiaoyu@example.com', '2023', '英语1班', 'C20230018', 2, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-02-01 15:45:00');
INSERT INTO `user_tb` VALUES (19, NULL, '20230019', 'student19', 'e10adc3949ba59abbe56e057f20f883e', '马梓轩', '13800138019', 'maxiaoyun@example.com', '2023', '日语2班', 'C20230019', 0, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-02-02 16:20:00');
INSERT INTO `user_tb` VALUES (20, NULL, '20230020', 'student20', 'e10adc3949ba59abbe56e057f20f883e', '朱雨桐', '13800138020', 'zhuxiaojun@example.com', '2023', '法语3班', 'C20230020', 1, '2029-04-11 09:34:38', '2025-04-11 09:34:38', '2024-02-03 09:30:00');
INSERT INTO `user_tb` VALUES (31, 'http://localhost:8080/img/photo/2025-04-11/cce7299f-4c1e-4782-aca3-d336f61ce196.jpg', '20250001', 'nezha', NULL, '陈浩然', NULL, NULL, '2025', '数字媒体艺术1班', 'C251100001', 0, '2029-04-11 16:18:50', '2025-04-11 16:18:50', NULL);
INSERT INTO `user_tb` VALUES (32, 'http://localhost:8080/img/photo/2025-04-11/3fa97c92-29be-439d-9140-ae870c6a2cc3.png', '20250002', 'taiyi', NULL, '李明轩', NULL, NULL, '2025', '自动化2班', 'C251500002', 0, '2029-04-11 16:43:01', '2025-04-11 16:43:01', NULL);
INSERT INTO `user_tb` VALUES (33, 'http://localhost:8080/img/photo/2025-04-11/9401a4ba-9194-4c9d-bc82-3d2ebf87cf31.png', '20250003', 'aobing', NULL, '王诗涵', NULL, NULL, '2025', '网络工程1班', 'C250100003', 0, '2029-04-11 16:47:38', '2025-04-11 16:47:38', NULL);
INSERT INTO `user_tb` VALUES (34, 'http://localhost:8080/img/photo/2025-04-14/a4a82881-1db4-441f-965f-57971d698906.png', '20250004', 'lijing', NULL, '张宇航', NULL, NULL, '2025', '药学3班', 'C250900004', 0, '2029-04-14 08:37:51', '2025-04-14 08:37:51', NULL);
INSERT INTO `user_tb` VALUES (35, NULL, '20230035', 'student035', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138035', 'student035@example.com', '2023', '计算机科学与技术1班', 'C20230035', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 09:00:00');
INSERT INTO `user_tb` VALUES (36, NULL, '20230036', 'student036', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138036', 'student036@example.com', '2023', '计算机科学与技术2班', 'C20230036', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 10:00:00');
INSERT INTO `user_tb` VALUES (37, NULL, '20230037', 'student037', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138037', 'student037@example.com', '2023', '软件工程1班', 'C20230037', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 11:00:00');
INSERT INTO `user_tb` VALUES (38, NULL, '20230038', 'student038', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138038', 'student038@example.com', '2023', '软件工程2班', 'C20230038', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 12:00:00');
INSERT INTO `user_tb` VALUES (39, NULL, '20230039', 'student039', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138039', 'student039@example.com', '2023', '人工智能1班', 'C20230039', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 13:00:00');
INSERT INTO `user_tb` VALUES (40, NULL, '20230040', 'student040', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138040', 'student040@example.com', '2023', '人工智能2班', 'C20230040', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 14:00:00');
INSERT INTO `user_tb` VALUES (41, NULL, '20230041', 'student041', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138041', 'student041@example.com', '2023', '网络空间安全1班', 'C20230041', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 15:00:00');
INSERT INTO `user_tb` VALUES (42, NULL, '20230042', 'student042', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138042', 'student042@example.com', '2023', '网络空间安全2班', 'C20230042', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-20 16:00:00');
INSERT INTO `user_tb` VALUES (43, NULL, '20230043', 'student043', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138043', 'student043@example.com', '2023', '工商管理1班', 'C20230043', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 09:00:00');
INSERT INTO `user_tb` VALUES (44, NULL, '20230044', 'student044', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138044', 'student044@example.com', '2023', '工商管理2班', 'C20230044', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 10:00:00');
INSERT INTO `user_tb` VALUES (45, NULL, '20230045', 'student045', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138045', 'student045@example.com', '2023', '会计学1班', 'C20230045', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 11:00:00');
INSERT INTO `user_tb` VALUES (46, NULL, '20230046', 'student046', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138046', 'student046@example.com', '2023', '会计学2班', 'C20230046', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 12:00:00');
INSERT INTO `user_tb` VALUES (47, NULL, '20230047', 'student047', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138047', 'student047@example.com', '2023', '金融学1班', 'C20230047', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 13:00:00');
INSERT INTO `user_tb` VALUES (48, NULL, '20230048', 'student048', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138048', 'student048@example.com', '2023', '金融学2班', 'C20230048', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 14:00:00');
INSERT INTO `user_tb` VALUES (49, NULL, '20230049', 'student049', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138049', 'student049@example.com', '2023', '临床医学1班', 'C20230049', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 15:00:00');
INSERT INTO `user_tb` VALUES (50, NULL, '20230050', 'student050', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138050', 'student050@example.com', '2023', '临床医学2班', 'C20230050', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-21 16:00:00');
INSERT INTO `user_tb` VALUES (51, NULL, '20230051', 'student051', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138051', 'student051@example.com', '2023', '口腔医学1班', 'C20230051', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 09:00:00');
INSERT INTO `user_tb` VALUES (52, NULL, '20230052', 'student052', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138052', 'student052@example.com', '2023', '口腔医学2班', 'C20230052', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 10:00:00');
INSERT INTO `user_tb` VALUES (53, NULL, '20230053', 'student053', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138053', 'student053@example.com', '2023', '护理学1班', 'C20230053', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 11:00:00');
INSERT INTO `user_tb` VALUES (54, NULL, '20230054', 'student054', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138054', 'student054@example.com', '2023', '护理学2班', 'C20230054', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 12:00:00');
INSERT INTO `user_tb` VALUES (55, NULL, '20230055', 'student055', 'e10adc3949ba59abbe56e057f20f883e', '王诗雅', '13800138055', 'student055@example.com', '2023', '音乐表演1班', 'C20230055', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 13:00:00');
INSERT INTO `user_tb` VALUES (56, NULL, '20230056', 'student056', 'e10adc3949ba59abbe56e057f20f883e', '李俊杰', '13800138056', 'student056@example.com', '2023', '音乐表演2班', 'C20230056', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 14:00:00');
INSERT INTO `user_tb` VALUES (57, NULL, '20230057', 'student057', 'e10adc3949ba59abbe56e057f20f883e', '张梓萱', '13800138057', 'student057@example.com', '2023', '视觉传达设计1班', 'C20230057', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 15:00:00');
INSERT INTO `user_tb` VALUES (58, NULL, '20230058', 'student058', 'e10adc3949ba59abbe56e057f20f883e', '刘思琪', '13800138058', 'student058@example.com', '2023', '视觉传达设计2班', 'C20230058', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-22 16:00:00');
INSERT INTO `user_tb` VALUES (59, NULL, '20230059', 'student059', 'e10adc3949ba59abbe56e057f20f883e', '陈宇航', '13800138059', 'student059@example.com', '2023', '环境设计1班', 'C20230059', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 09:00:00');
INSERT INTO `user_tb` VALUES (60, NULL, '20230060', 'student060', 'e10adc3949ba59abbe56e057f20f883e', '杨雨涵', '13800138060', 'student060@example.com', '2023', '环境设计2班', 'C20230060', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 10:00:00');
INSERT INTO `user_tb` VALUES (61, NULL, '20230061', 'student061', 'e10adc3949ba59abbe56e057f20f883e', '黄梓轩', '13800138061', 'student061@example.com', '2023', '机械工程1班', 'C20230061', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 11:00:00');
INSERT INTO `user_tb` VALUES (62, NULL, '20230062', 'student062', 'e10adc3949ba59abbe56e057f20f883e', '赵浩宇', '13800138062', 'student062@example.com', '2023', '机械工程2班', 'C20230062', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 12:00:00');
INSERT INTO `user_tb` VALUES (63, NULL, '20230063', 'student063', 'e10adc3949ba59abbe56e057f20f883e', '吴雨萱', '13800138063', 'student063@example.com', '2023', '电气工程及其自动化1班', 'C20230063', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 13:00:00');
INSERT INTO `user_tb` VALUES (64, NULL, '20230064', 'student064', 'e10adc3949ba59abbe56e057f20f883e', '周子豪', '13800138064', 'student064@example.com', '2023', '电气工程及其自动化2班', 'C20230064', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 14:00:00');
INSERT INTO `user_tb` VALUES (65, NULL, '20230065', 'student065', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138065', 'student065@example.com', '2023', '土木工程1班', 'C20230065', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 15:00:00');
INSERT INTO `user_tb` VALUES (66, NULL, '20230066', 'student066', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138066', 'student066@example.com', '2023', '土木工程2班', 'C20230066', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-23 16:00:00');
INSERT INTO `user_tb` VALUES (67, NULL, '20230067', 'student067', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138067', 'student067@example.com', '2023', '法学1班', 'C20230067', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 09:00:00');
INSERT INTO `user_tb` VALUES (68, NULL, '20230068', 'student068', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138068', 'student068@example.com', '2023', '法学2班', 'C20230068', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 10:00:00');
INSERT INTO `user_tb` VALUES (69, NULL, '20230069', 'student069', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138069', 'student069@example.com', '2023', '知识产权1班', 'C20230069', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 11:00:00');
INSERT INTO `user_tb` VALUES (70, NULL, '20230070', 'student070', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138070', 'student070@example.com', '2023', '知识产权2班', 'C20230070', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 12:00:00');
INSERT INTO `user_tb` VALUES (71, NULL, '20230071', 'student071', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138071', 'student071@example.com', '2023', '英语1班', 'C20230071', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 13:00:00');
INSERT INTO `user_tb` VALUES (72, NULL, '20230072', 'student072', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138072', 'student072@example.com', '2023', '英语2班', 'C20230072', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 14:00:00');
INSERT INTO `user_tb` VALUES (73, NULL, '20230073', 'student073', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138073', 'student073@example.com', '2023', '日语1班', 'C20230073', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 15:00:00');
INSERT INTO `user_tb` VALUES (74, NULL, '20230074', 'student074', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138074', 'student074@example.com', '2023', '日语2班', 'C20230074', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-24 16:00:00');
INSERT INTO `user_tb` VALUES (75, NULL, '20230075', 'student075', 'e10adc3949ba59abbe56e057f20f883e', '王诗雅', '13800138075', 'student075@example.com', '2023', '法语1班', 'C20230075', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 09:00:00');
INSERT INTO `user_tb` VALUES (76, NULL, '20240076', 'student076', 'e10adc3949ba59abbe56e057f20f883e', '李俊杰', '13800138076', 'student076@example.com', '2024', '计算机科学与技术1班', 'C20240076', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 09:00:00');
INSERT INTO `user_tb` VALUES (77, NULL, '20240077', 'student077', 'e10adc3949ba59abbe56e057f20f883e', '张梓萱', '13800138077', 'student077@example.com', '2024', '计算机科学与技术2班', 'C20240077', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 10:00:00');
INSERT INTO `user_tb` VALUES (78, NULL, '20240078', 'student078', 'e10adc3949ba59abbe56e057f20f883e', '刘思琪', '13800138078', 'student078@example.com', '2024', '软件工程1班', 'C20240078', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 11:00:00');
INSERT INTO `user_tb` VALUES (79, NULL, '20240079', 'student079', 'e10adc3949ba59abbe56e057f20f883e', '陈宇航', '13800138079', 'student079@example.com', '2024', '软件工程2班', 'C20240079', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 12:00:00');
INSERT INTO `user_tb` VALUES (80, NULL, '20240080', 'student080', 'e10adc3949ba59abbe56e057f20f883e', '杨雨涵', '13800138080', 'student080@example.com', '2024', '人工智能1班', 'C20240080', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 13:00:00');
INSERT INTO `user_tb` VALUES (81, NULL, '20240081', 'student081', 'e10adc3949ba59abbe56e057f20f883e', '黄梓轩', '13800138081', 'student081@example.com', '2024', '人工智能2班', 'C20240081', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 14:00:00');
INSERT INTO `user_tb` VALUES (82, NULL, '20240082', 'student082', 'e10adc3949ba59abbe56e057f20f883e', '赵浩宇', '13800138082', 'student082@example.com', '2024', '网络空间安全1班', 'C20240082', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 15:00:00');
INSERT INTO `user_tb` VALUES (83, NULL, '20240083', 'student083', 'e10adc3949ba59abbe56e057f20f883e', '吴雨萱', '13800138083', 'student083@example.com', '2024', '网络空间安全2班', 'C20240083', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-01 16:00:00');
INSERT INTO `user_tb` VALUES (84, NULL, '20240084', 'student084', 'e10adc3949ba59abbe56e057f20f883e', '周子豪', '13800138084', 'student084@example.com', '2024', '工商管理1班', 'C20240084', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 09:00:00');
INSERT INTO `user_tb` VALUES (85, NULL, '20240085', 'student085', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138085', 'student085@example.com', '2024', '工商管理2班', 'C20240085', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 10:00:00');
INSERT INTO `user_tb` VALUES (86, NULL, '20240086', 'student086', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138086', 'student086@example.com', '2024', '会计学1班', 'C20240086', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 11:00:00');
INSERT INTO `user_tb` VALUES (87, NULL, '20240087', 'student087', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138087', 'student087@example.com', '2024', '会计学2班', 'C20240087', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 12:00:00');
INSERT INTO `user_tb` VALUES (88, NULL, '20240088', 'student088', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138088', 'student088@example.com', '2024', '金融学1班', 'C20240088', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 13:00:00');
INSERT INTO `user_tb` VALUES (89, NULL, '20240089', 'student089', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138089', 'student089@example.com', '2024', '金融学2班', 'C20240089', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 14:00:00');
INSERT INTO `user_tb` VALUES (90, NULL, '20240090', 'student090', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138090', 'student090@example.com', '2024', '临床医学1班', 'C20240090', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 15:00:00');
INSERT INTO `user_tb` VALUES (91, NULL, '20240091', 'student091', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138091', 'student091@example.com', '2024', '临床医学2班', 'C20240091', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-02 16:00:00');
INSERT INTO `user_tb` VALUES (92, NULL, '20240092', 'student092', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138092', 'student092@example.com', '2024', '口腔医学1班', 'C20240092', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 09:00:00');
INSERT INTO `user_tb` VALUES (93, NULL, '20240093', 'student093', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138093', 'student093@example.com', '2024', '口腔医学2班', 'C20240093', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 10:00:00');
INSERT INTO `user_tb` VALUES (94, NULL, '20240094', 'student094', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138094', 'student094@example.com', '2024', '护理学1班', 'C20240094', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 11:00:00');
INSERT INTO `user_tb` VALUES (95, NULL, '20240095', 'student095', 'e10adc3949ba59abbe56e057f20f883e', '王诗雅', '13800138095', 'student095@example.com', '2024', '护理学2班', 'C20240095', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 12:00:00');
INSERT INTO `user_tb` VALUES (96, NULL, '20240096', 'student096', 'e10adc3949ba59abbe56e057f20f883e', '李俊杰', '13800138096', 'student096@example.com', '2024', '音乐表演1班', 'C20240096', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 13:00:00');
INSERT INTO `user_tb` VALUES (97, NULL, '20240097', 'student097', 'e10adc3949ba59abbe56e057f20f883e', '张梓萱', '13800138097', 'student097@example.com', '2024', '视觉传达设计1班', 'C20240097', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 14:00:00');
INSERT INTO `user_tb` VALUES (98, NULL, '20240098', 'student098', 'e10adc3949ba59abbe56e057f20f883e', '刘思琪', '13800138098', 'student098@example.com', '2024', '环境设计1班', 'C20240098', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 15:00:00');
INSERT INTO `user_tb` VALUES (99, NULL, '20240099', 'student099', 'e10adc3949ba59abbe56e057f20f883e', '陈宇航', '13800138099', 'student099@example.com', '2024', '机械工程1班', 'C20240099', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-03 16:00:00');
INSERT INTO `user_tb` VALUES (100, NULL, '20240100', 'student100', 'e10adc3949ba59abbe56e057f20f883e', '杨雨涵', '13800138100', 'student100@example.com', '2024', '电气工程及其自动化1班', 'C20240100', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-04 09:00:00');
INSERT INTO `user_tb` VALUES (101, NULL, '20240101', 'student101', 'e10adc3949ba59abbe56e057f20f883e', '黄梓轩', '13800138101', 'student101@example.com', '2024', '土木工程1班', 'C20240101', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-04 10:00:00');
INSERT INTO `user_tb` VALUES (102, NULL, '20240102', 'student102', 'e10adc3949ba59abbe56e057f20f883e', '赵浩宇', '13800138102', 'student102@example.com', '2024', '法学1班', 'C20240102', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-04 11:00:00');
INSERT INTO `user_tb` VALUES (103, NULL, '20240103', 'student103', 'e10adc3949ba59abbe56e057f20f883e', '吴雨萱', '13800138103', 'student103@example.com', '2024', '英语1班', 'C20240103', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-09-04 12:00:00');
INSERT INTO `user_tb` VALUES (104, NULL, '20220104', 'student104', 'e10adc3949ba59abbe56e057f20f883e', '周子豪', '13800138104', 'student104@example.com', '2022', '计算机科学与技术1班', 'C20220104', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 09:00:00');
INSERT INTO `user_tb` VALUES (105, NULL, '20220105', 'student105', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138105', 'student105@example.com', '2022', '计算机科学与技术2班', 'C20220105', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 10:00:00');
INSERT INTO `user_tb` VALUES (106, NULL, '20220106', 'student106', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138106', 'student106@example.com', '2022', '软件工程1班', 'C20220106', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 11:00:00');
INSERT INTO `user_tb` VALUES (107, NULL, '20220107', 'student107', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138107', 'student107@example.com', '2022', '软件工程2班', 'C20220107', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 12:00:00');
INSERT INTO `user_tb` VALUES (108, NULL, '20220108', 'student108', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138108', 'student108@example.com', '2022', '人工智能1班', 'C20220108', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 13:00:00');
INSERT INTO `user_tb` VALUES (109, NULL, '20220109', 'student109', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138109', 'student109@example.com', '2022', '人工智能2班', 'C20220109', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 14:00:00');
INSERT INTO `user_tb` VALUES (110, NULL, '20220110', 'student110', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138110', 'student110@example.com', '2022', '网络空间安全1班', 'C20220110', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 15:00:00');
INSERT INTO `user_tb` VALUES (111, NULL, '20220111', 'student111', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138111', 'student111@example.com', '2022', '网络空间安全2班', 'C20220111', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-01 16:00:00');
INSERT INTO `user_tb` VALUES (112, NULL, '20220112', 'student112', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138112', 'student112@example.com', '2022', '工商管理1班', 'C20220112', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 09:00:00');
INSERT INTO `user_tb` VALUES (113, NULL, '20220113', 'student113', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138113', 'student113@example.com', '2022', '工商管理2班', 'C20220113', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 10:00:00');
INSERT INTO `user_tb` VALUES (114, NULL, '20220114', 'student114', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138114', 'student114@example.com', '2022', '会计学1班', 'C20220114', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 11:00:00');
INSERT INTO `user_tb` VALUES (115, NULL, '20220115', 'student115', 'e10adc3949ba59abbe56e057f20f883e', '王诗雅', '13800138115', 'student115@example.com', '2022', '会计学2班', 'C20220115', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 12:00:00');
INSERT INTO `user_tb` VALUES (116, NULL, '20220116', 'student116', 'e10adc3949ba59abbe56e057f20f883e', '李俊杰', '13800138116', 'student116@example.com', '2022', '金融学1班', 'C20220116', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 13:00:00');
INSERT INTO `user_tb` VALUES (117, NULL, '20220117', 'student117', 'e10adc3949ba59abbe56e057f20f883e', '张梓萱', '13800138117', 'student117@example.com', '2022', '金融学2班', 'C20220117', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 14:00:00');
INSERT INTO `user_tb` VALUES (118, NULL, '20220118', 'student118', 'e10adc3949ba59abbe56e057f20f883e', '刘思琪', '13800138118', 'student118@example.com', '2022', '临床医学1班', 'C20220118', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 15:00:00');
INSERT INTO `user_tb` VALUES (119, NULL, '20220119', 'student119', 'e10adc3949ba59abbe56e057f20f883e', '陈宇航', '13800138119', 'student119@example.com', '2022', '临床医学2班', 'C20220119', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-02 16:00:00');
INSERT INTO `user_tb` VALUES (120, NULL, '20220120', 'student120', 'e10adc3949ba59abbe56e057f20f883e', '杨雨涵', '13800138120', 'student120@example.com', '2022', '口腔医学1班', 'C20220120', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 09:00:00');
INSERT INTO `user_tb` VALUES (121, NULL, '20220121', 'student121', 'e10adc3949ba59abbe56e057f20f883e', '黄梓轩', '13800138121', 'student121@example.com', '2022', '口腔医学2班', 'C20220121', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 10:00:00');
INSERT INTO `user_tb` VALUES (122, NULL, '20220122', 'student122', 'e10adc3949ba59abbe56e057f20f883e', '赵浩宇', '13800138122', 'student122@example.com', '2022', '护理学1班', 'C20220122', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 11:00:00');
INSERT INTO `user_tb` VALUES (123, NULL, '20220123', 'student123', 'e10adc3949ba59abbe56e057f20f883e', '吴雨萱', '13800138123', 'student123@example.com', '2022', '护理学2班', 'C20220123', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 12:00:00');
INSERT INTO `user_tb` VALUES (124, NULL, '20220124', 'student124', 'e10adc3949ba59abbe56e057f20f883e', '周子豪', '13800138124', 'student124@example.com', '2022', '音乐表演1班', 'C20220124', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 13:00:00');
INSERT INTO `user_tb` VALUES (125, NULL, '20220125', 'student125', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138125', 'student125@example.com', '2022', '视觉传达设计1班', 'C20220125', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 14:00:00');
INSERT INTO `user_tb` VALUES (126, NULL, '20220126', 'student126', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138126', 'student126@example.com', '2022', '环境设计1班', 'C20220126', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 15:00:00');
INSERT INTO `user_tb` VALUES (127, NULL, '20220127', 'student127', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138127', 'student127@example.com', '2022', '机械工程1班', 'C20220127', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-03 16:00:00');
INSERT INTO `user_tb` VALUES (128, NULL, '20220128', 'student128', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138128', 'student128@example.com', '2022', '电气工程及其自动化1班', 'C20220128', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-04 09:00:00');
INSERT INTO `user_tb` VALUES (129, NULL, '20220129', 'student129', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138129', 'student129@example.com', '2022', '土木工程1班', 'C20220129', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-04 10:00:00');
INSERT INTO `user_tb` VALUES (130, NULL, '20220130', 'student130', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138130', 'student130@example.com', '2022', '法学1班', 'C20220130', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2022-09-04 11:00:00');
INSERT INTO `user_tb` VALUES (131, NULL, '20250131', 'student131', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138131', 'student131@example.com', '2025', '计算机科学与技术1班', 'C20250131', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 09:00:00');
INSERT INTO `user_tb` VALUES (132, NULL, '20250132', 'student132', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138132', 'student132@example.com', '2025', '计算机科学与技术2班', 'C20250132', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 10:00:00');
INSERT INTO `user_tb` VALUES (133, NULL, '20250133', 'student133', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138133', 'student133@example.com', '2025', '软件工程1班', 'C20250133', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 11:00:00');
INSERT INTO `user_tb` VALUES (134, NULL, '20250134', 'student134', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138134', 'student134@example.com', '2025', '软件工程2班', 'C20250134', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 12:00:00');
INSERT INTO `user_tb` VALUES (135, NULL, '20250135', 'student135', 'e10adc3949ba59abbe56e057f20f883e', '王诗雅', '13800138135', 'student135@example.com', '2025', '人工智能1班', 'C20250135', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 13:00:00');
INSERT INTO `user_tb` VALUES (136, NULL, '20250136', 'student136', 'e10adc3949ba59abbe56e057f20f883e', '李俊杰', '13800138136', 'student136@example.com', '2025', '人工智能2班', 'C20250136', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 14:00:00');
INSERT INTO `user_tb` VALUES (137, NULL, '20250137', 'student137', 'e10adc3949ba59abbe56e057f20f883e', '张梓萱', '13800138137', 'student137@example.com', '2025', '网络空间安全1班', 'C20250137', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 15:00:00');
INSERT INTO `user_tb` VALUES (138, NULL, '20250138', 'student138', 'e10adc3949ba59abbe56e057f20f883e', '刘思琪', '13800138138', 'student138@example.com', '2025', '网络空间安全2班', 'C20250138', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-01 16:00:00');
INSERT INTO `user_tb` VALUES (139, NULL, '20250139', 'student139', 'e10adc3949ba59abbe56e057f20f883e', '陈宇航', '13800138139', 'student139@example.com', '2025', '工商管理1班', 'C20250139', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 09:00:00');
INSERT INTO `user_tb` VALUES (140, NULL, '20250140', 'student140', 'e10adc3949ba59abbe56e057f20f883e', '杨雨涵', '13800138140', 'student140@example.com', '2025', '工商管理2班', 'C20250140', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 10:00:00');
INSERT INTO `user_tb` VALUES (141, NULL, '20250141', 'student141', 'e10adc3949ba59abbe56e057f20f883e', '黄梓轩', '13800138141', 'student141@example.com', '2025', '会计学1班', 'C20250141', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 11:00:00');
INSERT INTO `user_tb` VALUES (142, NULL, '20250142', 'student142', 'e10adc3949ba59abbe56e057f20f883e', '赵浩宇', '13800138142', 'student142@example.com', '2025', '会计学2班', 'C20250142', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 12:00:00');
INSERT INTO `user_tb` VALUES (143, NULL, '20250143', 'student143', 'e10adc3949ba59abbe56e057f20f883e', '吴雨萱', '13800138143', 'student143@example.com', '2025', '金融学1班', 'C20250143', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 13:00:00');
INSERT INTO `user_tb` VALUES (144, NULL, '20250144', 'student144', 'e10adc3949ba59abbe56e057f20f883e', '周子豪', '13800138144', 'student144@example.com', '2025', '金融学2班', 'C20250144', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 14:00:00');
INSERT INTO `user_tb` VALUES (145, NULL, '20250145', 'student145', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138145', 'student145@example.com', '2025', '临床医学1班', 'C20250145', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 15:00:00');
INSERT INTO `user_tb` VALUES (146, NULL, '20250146', 'student146', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138146', 'student146@example.com', '2025', '临床医学2班', 'C20250146', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-02 16:00:00');
INSERT INTO `user_tb` VALUES (147, NULL, '20250147', 'student147', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138147', 'student147@example.com', '2025', '口腔医学1班', 'C20250147', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-03 09:00:00');
INSERT INTO `user_tb` VALUES (148, NULL, '20250148', 'student148', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138148', 'student148@example.com', '2025', '口腔医学2班', 'C20250148', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-03 10:00:00');
INSERT INTO `user_tb` VALUES (149, NULL, '20250149', 'student149', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138149', 'student149@example.com', '2025', '护理学1班', 'C20250149', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-03 11:00:00');
INSERT INTO `user_tb` VALUES (150, NULL, '20250150', 'student150', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138150', 'student150@example.com', '2025', '护理学2班', 'C20250150', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-03 12:00:00');
INSERT INTO `user_tb` VALUES (151, NULL, '20250151', 'student151', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138151', 'student151@example.com', '2025', '计算机科学与技术1班', 'C20250151', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 05:00:00');
INSERT INTO `user_tb` VALUES (152, NULL, '20250152', 'student152', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138152', 'student152@example.com', '2025', '软件工程2班', 'C20250152', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 06:00:00');
INSERT INTO `user_tb` VALUES (153, NULL, '20250153', 'student153', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138153', 'student153@example.com', '2025', '人工智能1班', 'C20250153', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 07:00:00');
INSERT INTO `user_tb` VALUES (154, NULL, '20250154', 'student154', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138154', 'student154@example.com', '2025', '网络空间安全2班', 'C20250154', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 08:00:00');
INSERT INTO `user_tb` VALUES (155, NULL, '20250155', 'student155', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138155', 'student155@example.com', '2025', '工商管理1班', 'C20250155', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 09:00:00');
INSERT INTO `user_tb` VALUES (156, NULL, '20250156', 'student156', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138156', 'student156@example.com', '2025', '会计学2班', 'C20250156', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 10:00:00');
INSERT INTO `user_tb` VALUES (157, NULL, '20250157', 'student157', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138157', 'student157@example.com', '2025', '金融学1班', 'C20250157', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 11:00:00');
INSERT INTO `user_tb` VALUES (158, NULL, '20250158', 'student158', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138158', 'student158@example.com', '2025', '临床医学2班', 'C20250158', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 12:00:00');
INSERT INTO `user_tb` VALUES (159, NULL, '20250159', 'student159', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138159', 'student159@example.com', '2025', '口腔医学1班', 'C20250159', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 13:00:00');
INSERT INTO `user_tb` VALUES (160, NULL, '20250160', 'student160', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138160', 'student160@example.com', '2025', '护理学2班', 'C20250160', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 14:00:00');
INSERT INTO `user_tb` VALUES (161, NULL, '20250161', 'student161', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138161', 'student161@example.com', '2025', '音乐表演1班', 'C20250161', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 15:00:00');
INSERT INTO `user_tb` VALUES (162, NULL, '20250162', 'student162', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138162', 'student162@example.com', '2025', '视觉传达设计2班', 'C20250162', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 16:00:00');
INSERT INTO `user_tb` VALUES (163, NULL, '20250163', 'student163', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138163', 'student163@example.com', '2025', '环境设计1班', 'C20250163', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 17:00:00');
INSERT INTO `user_tb` VALUES (164, NULL, '20250164', 'student164', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138164', 'student164@example.com', '2025', '机械工程2班', 'C20250164', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 18:00:00');
INSERT INTO `user_tb` VALUES (165, NULL, '20250165', 'student165', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138165', 'student165@example.com', '2025', '电气工程及其自动化1班', 'C20250165', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 19:00:00');
INSERT INTO `user_tb` VALUES (166, NULL, '20250166', 'student166', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138166', 'student166@example.com', '2025', '土木工程2班', 'C20250166', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 20:00:00');
INSERT INTO `user_tb` VALUES (167, NULL, '20250167', 'student167', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138167', 'student167@example.com', '2025', '法学1班', 'C20250167', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 21:00:00');
INSERT INTO `user_tb` VALUES (168, NULL, '20250168', 'student168', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138168', 'student168@example.com', '2025', '知识产权2班', 'C20250168', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 22:00:00');
INSERT INTO `user_tb` VALUES (169, NULL, '20250169', 'student169', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138169', 'student169@example.com', '2025', '英语1班', 'C20250169', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-25 23:00:00');
INSERT INTO `user_tb` VALUES (170, NULL, '20250170', 'student170', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138170', 'student170@example.com', '2025', '日语2班', 'C20250170', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 00:00:00');
INSERT INTO `user_tb` VALUES (171, NULL, '20250171', 'student171', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138171', 'student171@example.com', '2025', '法语1班', 'C20250171', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 01:00:00');
INSERT INTO `user_tb` VALUES (172, NULL, '20250172', 'student172', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138172', 'student172@example.com', '2025', '计算机科学与技术2班', 'C20250172', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 02:00:00');
INSERT INTO `user_tb` VALUES (173, NULL, '20250173', 'student173', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138173', 'student173@example.com', '2025', '软件工程1班', 'C20250173', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 03:00:00');
INSERT INTO `user_tb` VALUES (174, NULL, '20250174', 'student174', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138174', 'student174@example.com', '2025', '人工智能2班', 'C20250174', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 04:00:00');
INSERT INTO `user_tb` VALUES (175, NULL, '20250175', 'student175', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138175', 'student175@example.com', '2025', '网络空间安全1班', 'C20250175', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 05:00:00');
INSERT INTO `user_tb` VALUES (176, NULL, '20250176', 'student176', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138176', 'student176@example.com', '2025', '工商管理2班', 'C20250176', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 06:00:00');
INSERT INTO `user_tb` VALUES (177, NULL, '20250177', 'student177', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138177', 'student177@example.com', '2025', '会计学1班', 'C20250177', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 07:00:00');
INSERT INTO `user_tb` VALUES (178, NULL, '20250178', 'student178', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138178', 'student178@example.com', '2025', '金融学2班', 'C20250178', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 08:00:00');
INSERT INTO `user_tb` VALUES (179, NULL, '20250179', 'student179', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138179', 'student179@example.com', '2025', '临床医学1班', 'C20250179', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 09:00:00');
INSERT INTO `user_tb` VALUES (180, NULL, '20250180', 'student180', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138180', 'student180@example.com', '2025', '口腔医学2班', 'C20250180', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 10:00:00');
INSERT INTO `user_tb` VALUES (181, NULL, '20250181', 'student181', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138181', 'student181@example.com', '2025', '护理学1班', 'C20250181', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 11:00:00');
INSERT INTO `user_tb` VALUES (182, NULL, '20250182', 'student182', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138182', 'student182@example.com', '2025', '音乐表演2班', 'C20250182', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 12:00:00');
INSERT INTO `user_tb` VALUES (183, NULL, '20250183', 'student183', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138183', 'student183@example.com', '2025', '视觉传达设计1班', 'C20250183', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 13:00:00');
INSERT INTO `user_tb` VALUES (184, NULL, '20250184', 'student184', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138184', 'student184@example.com', '2025', '环境设计2班', 'C20250184', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 14:00:00');
INSERT INTO `user_tb` VALUES (185, NULL, '20250185', 'student185', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138185', 'student185@example.com', '2025', '机械工程1班', 'C20250185', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 15:00:00');
INSERT INTO `user_tb` VALUES (186, NULL, '20250186', 'student186', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138186', 'student186@example.com', '2025', '电气工程及其自动化2班', 'C20250186', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 16:00:00');
INSERT INTO `user_tb` VALUES (187, NULL, '20250187', 'student187', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138187', 'student187@example.com', '2025', '土木工程1班', 'C20250187', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 17:00:00');
INSERT INTO `user_tb` VALUES (188, NULL, '20250188', 'student188', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138188', 'student188@example.com', '2025', '法学2班', 'C20250188', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 18:00:00');
INSERT INTO `user_tb` VALUES (189, NULL, '20250189', 'student189', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138189', 'student189@example.com', '2025', '知识产权1班', 'C20250189', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 19:00:00');
INSERT INTO `user_tb` VALUES (190, NULL, '20250190', 'student190', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138190', 'student190@example.com', '2025', '英语2班', 'C20250190', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 20:00:00');
INSERT INTO `user_tb` VALUES (191, NULL, '20250191', 'student191', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138191', 'student191@example.com', '2025', '日语1班', 'C20250191', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 21:00:00');
INSERT INTO `user_tb` VALUES (192, NULL, '20250192', 'student192', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138192', 'student192@example.com', '2025', '法语2班', 'C20250192', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 22:00:00');
INSERT INTO `user_tb` VALUES (193, NULL, '20250193', 'student193', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138193', 'student193@example.com', '2025', '计算机科学与技术1班', 'C20250193', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-26 23:00:00');
INSERT INTO `user_tb` VALUES (194, NULL, '20250194', 'student194', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138194', 'student194@example.com', '2025', '软件工程2班', 'C20250194', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 00:00:00');
INSERT INTO `user_tb` VALUES (195, NULL, '20250195', 'student195', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138195', 'student195@example.com', '2025', '人工智能1班', 'C20250195', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 01:00:00');
INSERT INTO `user_tb` VALUES (196, NULL, '20250196', 'student196', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138196', 'student196@example.com', '2025', '网络空间安全2班', 'C20250196', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 02:00:00');
INSERT INTO `user_tb` VALUES (197, NULL, '20250197', 'student197', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138197', 'student197@example.com', '2025', '工商管理1班', 'C20250197', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 03:00:00');
INSERT INTO `user_tb` VALUES (198, NULL, '20250198', 'student198', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138198', 'student198@example.com', '2025', '会计学2班', 'C20250198', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 04:00:00');
INSERT INTO `user_tb` VALUES (199, NULL, '20250199', 'student199', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138199', 'student199@example.com', '2025', '金融学1班', 'C20250199', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 05:00:00');
INSERT INTO `user_tb` VALUES (200, NULL, '20250200', 'student200', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138110', 'student200@example.com', '2025', '临床医学2班', 'C20250200', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 06:00:00');
INSERT INTO `user_tb` VALUES (201, NULL, '20250201', 'student201', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138110', 'student201@example.com', '2025', '口腔医学1班', 'C20250201', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 07:00:00');
INSERT INTO `user_tb` VALUES (202, NULL, '20230202', 'student202', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138110', 'student202@example.com', '2023', '护理学2班', 'C20230202', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 08:00:00');
INSERT INTO `user_tb` VALUES (203, NULL, '20230203', 'student203', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138110', 'student203@example.com', '2023', '音乐表演1班', 'C20230203', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 09:00:00');
INSERT INTO `user_tb` VALUES (204, NULL, '20230204', 'student204', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138110', 'student204@example.com', '2023', '视觉传达设计2班', 'C20230204', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 10:00:00');
INSERT INTO `user_tb` VALUES (205, NULL, '20230205', 'student205', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138110', 'student205@example.com', '2023', '环境设计1班', 'C20230205', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 11:00:00');
INSERT INTO `user_tb` VALUES (206, NULL, '20230206', 'student206', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138110', 'student206@example.com', '2023', '机械工程2班', 'C20230206', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 12:00:00');
INSERT INTO `user_tb` VALUES (207, NULL, '20230207', 'student207', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138110', 'student207@example.com', '2023', '电气工程及其自动化1班', 'C20230207', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 13:00:00');
INSERT INTO `user_tb` VALUES (208, NULL, '20230208', 'student208', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138110', 'student208@example.com', '2023', '土木工程2班', 'C20230208', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 14:00:00');
INSERT INTO `user_tb` VALUES (209, NULL, '20230209', 'student209', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138110', 'student209@example.com', '2023', '法学1班', 'C20230209', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 15:00:00');
INSERT INTO `user_tb` VALUES (210, NULL, '20230210', 'student210', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138111', 'student210@example.com', '2023', '知识产权2班', 'C20230210', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 16:00:00');
INSERT INTO `user_tb` VALUES (211, NULL, '20230211', 'student211', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138111', 'student211@example.com', '2023', '英语1班', 'C20230211', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 17:00:00');
INSERT INTO `user_tb` VALUES (212, NULL, '20230212', 'student212', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138111', 'student212@example.com', '2023', '日语2班', 'C20230212', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 18:00:00');
INSERT INTO `user_tb` VALUES (213, NULL, '20230213', 'student213', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138111', 'student213@example.com', '2023', '法语1班', 'C20230213', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 19:00:00');
INSERT INTO `user_tb` VALUES (214, NULL, '20230214', 'student214', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138111', 'student214@example.com', '2023', '计算机科学与技术2班', 'C20230214', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 20:00:00');
INSERT INTO `user_tb` VALUES (215, NULL, '20230215', 'student215', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138111', 'student215@example.com', '2023', '软件工程1班', 'C20230215', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 21:00:00');
INSERT INTO `user_tb` VALUES (216, NULL, '20230216', 'student216', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138111', 'student216@example.com', '2023', '人工智能2班', 'C20230216', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 22:00:00');
INSERT INTO `user_tb` VALUES (217, NULL, '20230217', 'student217', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138111', 'student217@example.com', '2023', '网络空间安全1班', 'C20230217', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-27 23:00:00');
INSERT INTO `user_tb` VALUES (218, NULL, '20230218', 'student218', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138111', 'student218@example.com', '2023', '工商管理2班', 'C20230218', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 00:00:00');
INSERT INTO `user_tb` VALUES (219, NULL, '20230219', 'student219', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138111', 'student219@example.com', '2023', '会计学1班', 'C20230219', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 01:00:00');
INSERT INTO `user_tb` VALUES (220, NULL, '20230220', 'student220', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138112', 'student220@example.com', '2023', '金融学2班', 'C20230220', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 02:00:00');
INSERT INTO `user_tb` VALUES (221, NULL, '20230221', 'student221', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138112', 'student221@example.com', '2023', '临床医学1班', 'C20230221', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 03:00:00');
INSERT INTO `user_tb` VALUES (222, NULL, '20230222', 'student222', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138112', 'student222@example.com', '2023', '口腔医学2班', 'C20230222', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 04:00:00');
INSERT INTO `user_tb` VALUES (223, NULL, '20230223', 'student223', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138112', 'student223@example.com', '2023', '护理学1班', 'C20230223', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 05:00:00');
INSERT INTO `user_tb` VALUES (224, NULL, '20230224', 'student224', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138112', 'student224@example.com', '2023', '音乐表演2班', 'C20230224', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 06:00:00');
INSERT INTO `user_tb` VALUES (225, NULL, '20230225', 'student225', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138112', 'student225@example.com', '2023', '视觉传达设计1班', 'C20230225', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 07:00:00');
INSERT INTO `user_tb` VALUES (226, NULL, '20230226', 'student226', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138112', 'student226@example.com', '2023', '环境设计2班', 'C20230226', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 08:00:00');
INSERT INTO `user_tb` VALUES (227, NULL, '20230227', 'student227', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138112', 'student227@example.com', '2023', '机械工程1班', 'C20230227', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 09:00:00');
INSERT INTO `user_tb` VALUES (228, NULL, '20230228', 'student228', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138112', 'student228@example.com', '2023', '电气工程及其自动化2班', 'C20230228', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 10:00:00');
INSERT INTO `user_tb` VALUES (229, NULL, '20230229', 'student229', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138112', 'student229@example.com', '2023', '土木工程1班', 'C20230229', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 11:00:00');
INSERT INTO `user_tb` VALUES (230, NULL, '20230230', 'student230', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138113', 'student230@example.com', '2023', '法学2班', 'C20230230', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 12:00:00');
INSERT INTO `user_tb` VALUES (231, NULL, '20230231', 'student231', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138113', 'student231@example.com', '2023', '知识产权1班', 'C20230231', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 13:00:00');
INSERT INTO `user_tb` VALUES (232, NULL, '20230232', 'student232', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138113', 'student232@example.com', '2023', '英语2班', 'C20230232', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 14:00:00');
INSERT INTO `user_tb` VALUES (233, NULL, '20230233', 'student233', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138113', 'student233@example.com', '2023', '日语1班', 'C20230233', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 15:00:00');
INSERT INTO `user_tb` VALUES (234, NULL, '20230234', 'student234', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138113', 'student234@example.com', '2023', '法语2班', 'C20230234', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 16:00:00');
INSERT INTO `user_tb` VALUES (235, NULL, '20230235', 'student235', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138113', 'student235@example.com', '2023', '计算机科学与技术1班', 'C20230235', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 17:00:00');
INSERT INTO `user_tb` VALUES (236, NULL, '20230236', 'student236', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138113', 'student236@example.com', '2023', '软件工程2班', 'C20230236', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 18:00:00');
INSERT INTO `user_tb` VALUES (237, NULL, '20230237', 'student237', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138113', 'student237@example.com', '2023', '人工智能1班', 'C20230237', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 19:00:00');
INSERT INTO `user_tb` VALUES (238, NULL, '20230238', 'student238', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138113', 'student238@example.com', '2023', '网络空间安全2班', 'C20230238', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 20:00:00');
INSERT INTO `user_tb` VALUES (239, NULL, '20230239', 'student239', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138113', 'student239@example.com', '2023', '工商管理1班', 'C20230239', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 21:00:00');
INSERT INTO `user_tb` VALUES (240, NULL, '20230240', 'student240', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138114', 'student240@example.com', '2023', '会计学2班', 'C20230240', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 22:00:00');
INSERT INTO `user_tb` VALUES (241, NULL, '20230241', 'student241', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138114', 'student241@example.com', '2023', '金融学1班', 'C20230241', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-28 23:00:00');
INSERT INTO `user_tb` VALUES (242, NULL, '20230242', 'student242', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138114', 'student242@example.com', '2023', '临床医学2班', 'C20230242', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 00:00:00');
INSERT INTO `user_tb` VALUES (243, NULL, '20230243', 'student243', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138114', 'student243@example.com', '2023', '口腔医学1班', 'C20230243', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 01:00:00');
INSERT INTO `user_tb` VALUES (244, NULL, '20230244', 'student244', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138114', 'student244@example.com', '2023', '护理学2班', 'C20230244', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 02:00:00');
INSERT INTO `user_tb` VALUES (245, NULL, '20230245', 'student245', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138114', 'student245@example.com', '2023', '音乐表演1班', 'C20230245', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 03:00:00');
INSERT INTO `user_tb` VALUES (246, NULL, '20230246', 'student246', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138114', 'student246@example.com', '2023', '视觉传达设计2班', 'C20230246', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 04:00:00');
INSERT INTO `user_tb` VALUES (247, NULL, '20230247', 'student247', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138114', 'student247@example.com', '2023', '环境设计1班', 'C20230247', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 05:00:00');
INSERT INTO `user_tb` VALUES (248, NULL, '20230248', 'student248', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138114', 'student248@example.com', '2023', '机械工程2班', 'C20230248', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 06:00:00');
INSERT INTO `user_tb` VALUES (249, NULL, '20230249', 'student249', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138114', 'student249@example.com', '2023', '电气工程及其自动化1班', 'C20230249', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 07:00:00');
INSERT INTO `user_tb` VALUES (250, NULL, '20230250', 'student250', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138115', 'student250@example.com', '2023', '土木工程2班', 'C20230250', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 08:00:00');
INSERT INTO `user_tb` VALUES (251, NULL, '20230251', 'student251', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138115', 'student251@example.com', '2023', '法学1班', 'C20230251', 0, '2027-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 09:00:00');
INSERT INTO `user_tb` VALUES (252, NULL, '20240252', 'student252', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138115', 'student252@example.com', '2024', '知识产权2班', 'C20240252', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 10:00:00');
INSERT INTO `user_tb` VALUES (253, NULL, '20240253', 'student253', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138115', 'student253@example.com', '2024', '英语1班', 'C20240253', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 11:00:00');
INSERT INTO `user_tb` VALUES (254, NULL, '20240254', 'student254', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138115', 'student254@example.com', '2024', '日语2班', 'C20240254', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 12:00:00');
INSERT INTO `user_tb` VALUES (255, NULL, '20240255', 'student255', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138115', 'student255@example.com', '2024', '法语1班', 'C20240255', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 13:00:00');
INSERT INTO `user_tb` VALUES (256, NULL, '20240256', 'student256', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138115', 'student256@example.com', '2024', '计算机科学与技术2班', 'C20240256', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 14:00:00');
INSERT INTO `user_tb` VALUES (257, NULL, '20240257', 'student257', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138115', 'student257@example.com', '2024', '软件工程1班', 'C20240257', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 15:00:00');
INSERT INTO `user_tb` VALUES (258, NULL, '20240258', 'student258', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138115', 'student258@example.com', '2024', '人工智能2班', 'C20240258', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 16:00:00');
INSERT INTO `user_tb` VALUES (259, NULL, '20240259', 'student259', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138115', 'student259@example.com', '2024', '网络空间安全1班', 'C20240259', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 17:00:00');
INSERT INTO `user_tb` VALUES (260, NULL, '20240260', 'student260', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138116', 'student260@example.com', '2024', '工商管理2班', 'C20240260', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 18:00:00');
INSERT INTO `user_tb` VALUES (261, NULL, '20240261', 'student261', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138116', 'student261@example.com', '2024', '会计学1班', 'C20240261', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 19:00:00');
INSERT INTO `user_tb` VALUES (262, NULL, '20240262', 'student262', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138116', 'student262@example.com', '2024', '金融学2班', 'C20240262', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 20:00:00');
INSERT INTO `user_tb` VALUES (263, NULL, '20240263', 'student263', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138116', 'student263@example.com', '2024', '临床医学1班', 'C20240263', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 21:00:00');
INSERT INTO `user_tb` VALUES (264, NULL, '20240264', 'student264', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138116', 'student264@example.com', '2024', '口腔医学2班', 'C20240264', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 22:00:00');
INSERT INTO `user_tb` VALUES (265, NULL, '20240265', 'student265', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138116', 'student265@example.com', '2024', '护理学1班', 'C20240265', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-29 23:00:00');
INSERT INTO `user_tb` VALUES (266, NULL, '20240266', 'student266', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138116', 'student266@example.com', '2024', '音乐表演2班', 'C20240266', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 00:00:00');
INSERT INTO `user_tb` VALUES (267, NULL, '20240267', 'student267', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138116', 'student267@example.com', '2024', '视觉传达设计1班', 'C20240267', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 01:00:00');
INSERT INTO `user_tb` VALUES (268, NULL, '20240268', 'student268', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138116', 'student268@example.com', '2024', '环境设计2班', 'C20240268', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 02:00:00');
INSERT INTO `user_tb` VALUES (269, NULL, '20240269', 'student269', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138116', 'student269@example.com', '2024', '机械工程1班', 'C20240269', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 03:00:00');
INSERT INTO `user_tb` VALUES (270, NULL, '20240270', 'student270', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138117', 'student270@example.com', '2024', '电气工程及其自动化2班', 'C20240270', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 04:00:00');
INSERT INTO `user_tb` VALUES (271, NULL, '20240271', 'student271', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138117', 'student271@example.com', '2024', '土木工程1班', 'C20240271', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 05:00:00');
INSERT INTO `user_tb` VALUES (272, NULL, '20240272', 'student272', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138117', 'student272@example.com', '2024', '法学2班', 'C20240272', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 06:00:00');
INSERT INTO `user_tb` VALUES (273, NULL, '20240273', 'student273', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138117', 'student273@example.com', '2024', '知识产权1班', 'C20240273', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 07:00:00');
INSERT INTO `user_tb` VALUES (274, NULL, '20240274', 'student274', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138117', 'student274@example.com', '2024', '英语2班', 'C20240274', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 08:00:00');
INSERT INTO `user_tb` VALUES (275, NULL, '20240275', 'student275', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138117', 'student275@example.com', '2024', '日语1班', 'C20240275', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 09:00:00');
INSERT INTO `user_tb` VALUES (276, NULL, '20240276', 'student276', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138117', 'student276@example.com', '2024', '法语2班', 'C20240276', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 10:00:00');
INSERT INTO `user_tb` VALUES (277, NULL, '20240277', 'student277', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138117', 'student277@example.com', '2024', '计算机科学与技术1班', 'C20240277', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 11:00:00');
INSERT INTO `user_tb` VALUES (278, NULL, '20240278', 'student278', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138117', 'student278@example.com', '2024', '软件工程2班', 'C20240278', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 12:00:00');
INSERT INTO `user_tb` VALUES (279, NULL, '20240279', 'student279', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138117', 'student279@example.com', '2024', '人工智能1班', 'C20240279', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 13:00:00');
INSERT INTO `user_tb` VALUES (280, NULL, '20240280', 'student280', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138118', 'student280@example.com', '2024', '网络空间安全2班', 'C20240280', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 14:00:00');
INSERT INTO `user_tb` VALUES (281, NULL, '20240281', 'student281', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138118', 'student281@example.com', '2024', '工商管理1班', 'C20240281', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 15:00:00');
INSERT INTO `user_tb` VALUES (282, NULL, '20240282', 'student282', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138118', 'student282@example.com', '2024', '会计学2班', 'C20240282', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 16:00:00');
INSERT INTO `user_tb` VALUES (283, NULL, '20240283', 'student283', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138118', 'student283@example.com', '2024', '金融学1班', 'C20240283', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 17:00:00');
INSERT INTO `user_tb` VALUES (284, NULL, '20240284', 'student284', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138118', 'student284@example.com', '2024', '临床医学2班', 'C20240284', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 18:00:00');
INSERT INTO `user_tb` VALUES (285, NULL, '20240285', 'student285', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138118', 'student285@example.com', '2024', '口腔医学1班', 'C20240285', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 19:00:00');
INSERT INTO `user_tb` VALUES (286, NULL, '20240286', 'student286', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138118', 'student286@example.com', '2024', '护理学2班', 'C20240286', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 20:00:00');
INSERT INTO `user_tb` VALUES (287, NULL, '20240287', 'student287', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138118', 'student287@example.com', '2024', '音乐表演1班', 'C20240287', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 21:00:00');
INSERT INTO `user_tb` VALUES (288, NULL, '20240288', 'student288', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138118', 'student288@example.com', '2024', '视觉传达设计2班', 'C20240288', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 22:00:00');
INSERT INTO `user_tb` VALUES (289, NULL, '20240289', 'student289', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138118', 'student289@example.com', '2024', '环境设计1班', 'C20240289', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-30 23:00:00');
INSERT INTO `user_tb` VALUES (290, NULL, '20240290', 'student290', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138119', 'student290@example.com', '2024', '机械工程2班', 'C20240290', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 00:00:00');
INSERT INTO `user_tb` VALUES (291, NULL, '20240291', 'student291', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138119', 'student291@example.com', '2024', '电气工程及其自动化1班', 'C20240291', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 01:00:00');
INSERT INTO `user_tb` VALUES (292, NULL, '20240292', 'student292', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138119', 'student292@example.com', '2024', '土木工程2班', 'C20240292', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 02:00:00');
INSERT INTO `user_tb` VALUES (293, NULL, '20240293', 'student293', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138119', 'student293@example.com', '2024', '法学1班', 'C20240293', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 03:00:00');
INSERT INTO `user_tb` VALUES (294, NULL, '20240294', 'student294', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138119', 'student294@example.com', '2024', '知识产权2班', 'C20240294', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 04:00:00');
INSERT INTO `user_tb` VALUES (295, NULL, '20240295', 'student295', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138119', 'student295@example.com', '2024', '英语1班', 'C20240295', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 05:00:00');
INSERT INTO `user_tb` VALUES (296, NULL, '20240296', 'student296', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138119', 'student296@example.com', '2024', '日语2班', 'C20240296', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 06:00:00');
INSERT INTO `user_tb` VALUES (297, NULL, '20240297', 'student297', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138119', 'student297@example.com', '2024', '法语1班', 'C20240297', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 07:00:00');
INSERT INTO `user_tb` VALUES (298, NULL, '20240298', 'student298', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138119', 'student298@example.com', '2024', '计算机科学与技术2班', 'C20240298', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 08:00:00');
INSERT INTO `user_tb` VALUES (299, NULL, '20240299', 'student299', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138119', 'student299@example.com', '2024', '软件工程1班', 'C20240299', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 09:00:00');
INSERT INTO `user_tb` VALUES (300, NULL, '20240300', 'student300', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138120', 'student300@example.com', '2024', '人工智能2班', 'C20240300', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 10:00:00');
INSERT INTO `user_tb` VALUES (301, NULL, '20240301', 'student301', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138120', 'student301@example.com', '2024', '网络空间安全1班', 'C20240301', 0, '2028-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 11:00:00');
INSERT INTO `user_tb` VALUES (302, NULL, '20220302', 'student302', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138120', 'student302@example.com', '2022', '工商管理2班', 'C20220302', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 12:00:00');
INSERT INTO `user_tb` VALUES (303, NULL, '20220303', 'student303', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138120', 'student303@example.com', '2022', '会计学1班', 'C20220303', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 13:00:00');
INSERT INTO `user_tb` VALUES (304, NULL, '20220304', 'student304', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138120', 'student304@example.com', '2022', '金融学2班', 'C20220304', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 14:00:00');
INSERT INTO `user_tb` VALUES (305, NULL, '20220305', 'student305', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138120', 'student305@example.com', '2022', '临床医学1班', 'C20220305', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 15:00:00');
INSERT INTO `user_tb` VALUES (306, NULL, '20220306', 'student306', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138120', 'student306@example.com', '2022', '口腔医学2班', 'C20220306', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 16:00:00');
INSERT INTO `user_tb` VALUES (307, NULL, '20220307', 'student307', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138120', 'student307@example.com', '2022', '护理学1班', 'C20220307', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 17:00:00');
INSERT INTO `user_tb` VALUES (308, NULL, '20220308', 'student308', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138120', 'student308@example.com', '2022', '音乐表演2班', 'C20220308', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 18:00:00');
INSERT INTO `user_tb` VALUES (309, NULL, '20220309', 'student309', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138120', 'student309@example.com', '2022', '视觉传达设计1班', 'C20220309', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 19:00:00');
INSERT INTO `user_tb` VALUES (310, NULL, '20220310', 'student310', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138121', 'student310@example.com', '2022', '环境设计2班', 'C20220310', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 20:00:00');
INSERT INTO `user_tb` VALUES (311, NULL, '20220311', 'student311', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138121', 'student311@example.com', '2022', '机械工程1班', 'C20220311', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 21:00:00');
INSERT INTO `user_tb` VALUES (312, NULL, '20220312', 'student312', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138121', 'student312@example.com', '2022', '电气工程及其自动化2班', 'C20220312', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 22:00:00');
INSERT INTO `user_tb` VALUES (313, NULL, '20220313', 'student313', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138121', 'student313@example.com', '2022', '土木工程1班', 'C20220313', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-01-31 23:00:00');
INSERT INTO `user_tb` VALUES (314, NULL, '20220314', 'student314', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138121', 'student314@example.com', '2022', '法学2班', 'C20220314', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 00:00:00');
INSERT INTO `user_tb` VALUES (315, NULL, '20220315', 'student315', 'e10adc3949ba59abbe56e057f20f883e', '陈诗涵', '13800138121', 'student315@example.com', '2022', '知识产权1班', 'C20220315', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 01:00:00');
INSERT INTO `user_tb` VALUES (316, NULL, '20220316', 'student316', 'e10adc3949ba59abbe56e057f20f883e', '杨宇轩', '13800138121', 'student316@example.com', '2022', '英语2班', 'C20220316', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 02:00:00');
INSERT INTO `user_tb` VALUES (317, NULL, '20220317', 'student317', 'e10adc3949ba59abbe56e057f20f883e', '黄雨桐', '13800138121', 'student317@example.com', '2022', '日语1班', 'C20220317', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 03:00:00');
INSERT INTO `user_tb` VALUES (318, NULL, '20220318', 'student318', 'e10adc3949ba59abbe56e057f20f883e', '赵梓豪', '13800138121', 'student318@example.com', '2022', '法语2班', 'C20220318', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 04:00:00');
INSERT INTO `user_tb` VALUES (319, NULL, '20220319', 'student319', 'e10adc3949ba59abbe56e057f20f883e', '吴欣怡', '13800138121', 'student319@example.com', '2022', '计算机科学与技术1班', 'C20220319', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 05:00:00');
INSERT INTO `user_tb` VALUES (320, NULL, '20220320', 'student320', 'e10adc3949ba59abbe56e057f20f883e', '周子轩', '13800138122', 'student320@example.com', '2022', '软件工程2班', 'C20220320', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 06:00:00');
INSERT INTO `user_tb` VALUES (321, NULL, '20220321', 'student321', 'e10adc3949ba59abbe56e057f20f883e', '徐诗雅', '13800138122', 'student321@example.com', '2022', '人工智能1班', 'C20220321', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 07:00:00');
INSERT INTO `user_tb` VALUES (322, NULL, '20220322', 'student322', 'e10adc3949ba59abbe56e057f20f883e', '孙俊杰', '13800138122', 'student322@example.com', '2022', '网络空间安全2班', 'C20220322', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 08:00:00');
INSERT INTO `user_tb` VALUES (323, NULL, '20220323', 'student323', 'e10adc3949ba59abbe56e057f20f883e', '马梓萱', '13800138122', 'student323@example.com', '2022', '工商管理1班', 'C20220323', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 09:00:00');
INSERT INTO `user_tb` VALUES (324, NULL, '20220324', 'student324', 'e10adc3949ba59abbe56e057f20f883e', '朱思琪', '13800138122', 'student324@example.com', '2022', '会计学2班', 'C20220324', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 10:00:00');
INSERT INTO `user_tb` VALUES (325, NULL, '20220325', 'student325', 'e10adc3949ba59abbe56e057f20f883e', '胡宇航', '13800138122', 'student325@example.com', '2022', '金融学1班', 'C20220325', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 11:00:00');
INSERT INTO `user_tb` VALUES (326, NULL, '20220326', 'student326', 'e10adc3949ba59abbe56e057f20f883e', '郭雨涵', '13800138122', 'student326@example.com', '2022', '临床医学2班', 'C20220326', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 12:00:00');
INSERT INTO `user_tb` VALUES (327, NULL, '20220327', 'student327', 'e10adc3949ba59abbe56e057f20f883e', '何梓轩', '13800138122', 'student327@example.com', '2022', '口腔医学1班', 'C20220327', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 13:00:00');
INSERT INTO `user_tb` VALUES (328, NULL, '20220328', 'student328', 'e10adc3949ba59abbe56e057f20f883e', '林浩宇', '13800138122', 'student328@example.com', '2022', '护理学2班', 'C20220328', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 14:00:00');
INSERT INTO `user_tb` VALUES (329, NULL, '20220329', 'student329', 'e10adc3949ba59abbe56e057f20f883e', '高雨萱', '13800138122', 'student329@example.com', '2022', '音乐表演1班', 'C20220329', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 15:00:00');
INSERT INTO `user_tb` VALUES (330, NULL, '20220330', 'student330', 'e10adc3949ba59abbe56e057f20f883e', '罗子豪', '13800138123', 'student330@example.com', '2022', '视觉传达设计2班', 'C20220330', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 16:00:00');
INSERT INTO `user_tb` VALUES (331, NULL, '20220331', 'student331', 'e10adc3949ba59abbe56e057f20f883e', '王浩然', '13800138123', 'student331@example.com', '2022', '环境设计1班', 'C20220331', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 17:00:00');
INSERT INTO `user_tb` VALUES (332, NULL, '20220332', 'student332', 'e10adc3949ba59abbe56e057f20f883e', '李雨欣', '13800138123', 'student332@example.com', '2022', '机械工程2班', 'C20220332', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 18:00:00');
INSERT INTO `user_tb` VALUES (333, NULL, '20220333', 'student333', 'e10adc3949ba59abbe56e057f20f883e', '张思远', '13800138123', 'student333@example.com', '2022', '电气工程及其自动化1班', 'C20220333', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 19:00:00');
INSERT INTO `user_tb` VALUES (334, NULL, '20220334', 'student334', 'e10adc3949ba59abbe56e057f20f883e', '刘梓涵', '13800138123', 'student334@example.com', '2022', '土木工程2班', 'C20220334', 0, '2026-07-01 00:00:00', '2025-04-11 09:34:38', '2024-02-01 20:00:00');
INSERT INTO `user_tb` VALUES (335, NULL, '20250335', 'student335', 'e10adc3949ba59abbe56e057f20f883e', '王诗雅', '13800138335', 'student335@example.com', '2025', '音乐表演2班', 'C20250335', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-04 13:00:00');
INSERT INTO `user_tb` VALUES (336, NULL, '20250336', 'student336', 'e10adc3949ba59abbe56e057f20f883e', '李俊杰', '13800138336', 'student336@example.com', '2025', '视觉传达设计2班', 'C20250336', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-04 14:00:00');
INSERT INTO `user_tb` VALUES (337, NULL, '20250337', 'student337', 'e10adc3949ba59abbe56e057f20f883e', '张梓萱', '13800138337', 'student337@example.com', '2025', '环境设计2班', 'C20250337', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-04 15:00:00');
INSERT INTO `user_tb` VALUES (338, NULL, '20250338', 'student338', 'e10adc3949ba59abbe56e057f20f883e', '刘思琪', '13800138338', 'student338@example.com', '2025', '机械工程2班', 'C20250338', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-04 16:00:00');
INSERT INTO `user_tb` VALUES (339, NULL, '20250339', 'student339', 'e10adc3949ba59abbe56e057f20f883e', '陈宇航', '13800138339', 'student339@example.com', '2025', '电气工程及其自动化2班', 'C20250339', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-05 09:00:00');
INSERT INTO `user_tb` VALUES (340, NULL, '20250340', 'student340', 'e10adc3949ba59abbe56e057f20f883e', '杨雨涵', '13800138340', 'student340@example.com', '2025', '土木工程2班', 'C20250340', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-05 10:00:00');
INSERT INTO `user_tb` VALUES (341, NULL, '20250341', 'student341', 'e10adc3949ba59abbe56e057f20f883e', '黄梓轩', '13800138341', 'student341@example.com', '2025', '法学2班', 'C20250341', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-05 11:00:00');
INSERT INTO `user_tb` VALUES (342, NULL, '20250342', 'student342', 'e10adc3949ba59abbe56e057f20f883e', '赵浩宇', '13800138342', 'student342@example.com', '2025', '知识产权1班', 'C20250342', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-05 12:00:00');
INSERT INTO `user_tb` VALUES (343, NULL, '20250343', 'student343', 'e10adc3949ba59abbe56e057f20f883e', '吴雨萱', '13800138343', 'student343@example.com', '2025', '英语2班', 'C20250343', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-05 13:00:00');
INSERT INTO `user_tb` VALUES (344, NULL, '20250344', 'student344', 'e10adc3949ba59abbe56e057f20f883e', '周子豪', '13800138344', 'student344@example.com', '2025', '日语2班', 'C20250344', 0, '2029-07-01 00:00:00', '2025-04-11 09:34:38', '2025-09-05 14:00:00');

-- ----------------------------
-- Procedure structure for generate_borrow_records
-- ----------------------------
DROP PROCEDURE IF EXISTS `generate_borrow_records`;
delimiter ;;
CREATE PROCEDURE `generate_borrow_records`()
BEGIN
    DECLARE i INT DEFAULT 0;
    DECLARE days INT DEFAULT 30;
    DECLARE records_per_day INT;
    DECLARE j INT;
    DECLARE random_user_id INT;
    DECLARE random_book_id INT;
    DECLARE borrow_date DATE;
    DECLARE return_date DATE;
    
    WHILE i < days DO
        SET borrow_date = DATE_SUB(CURDATE(), INTERVAL i DAY);
        SET records_per_day = FLOOR(10 + RAND() * 20); 
        SET j = 0;
        
        WHILE j < records_per_day DO
            
            SET random_user_id = FLOOR(1 + RAND() * 100);
            
            SET random_book_id = FLOOR(1 + RAND() * 50);
            
            IF RAND() < 0.7 THEN
                SET return_date = DATE_ADD(borrow_date, INTERVAL FLOOR(1 + RAND() * 14) DAY);
            ELSE
                SET return_date = NULL;
            END IF;
            
            
            INSERT INTO borrow_order (user_id, book_id, borrow_time, return_time, status)
            VALUES (
                random_user_id,
                random_book_id,
                TIMESTAMP(borrow_date, TIME(CONCAT(FLOOR(9 + RAND() * 9), ':', FLOOR(RAND() * 60), ':00'))),
                IF(return_date IS NOT NULL, TIMESTAMP(return_date, TIME(CONCAT(FLOOR(9 + RAND() * 9), ':', FLOOR(RAND() * 60), ':00'))), NULL),
                IF(return_date IS NOT NULL, 1, 0)
            );
            
            SET j = j + 1;
        END WHILE;
        
        SET i = i + 1;
    END WHILE;
END
;;
delimiter ;

-- ----------------------------
-- Procedure structure for proc_add_new_student
-- ----------------------------
DROP PROCEDURE IF EXISTS `proc_add_new_student`;
delimiter ;;
CREATE PROCEDURE `proc_add_new_student`(p_student_img VARCHAR(255),
    p_studentno VARCHAR(20),
    p_username VARCHAR(50),
    p_real_name VARCHAR(50),
    p_yearofadmission VARCHAR(4),
    p_classes VARCHAR(50),
    p_college_id BIGINT)
BEGIN
    
    DECLARE v_count INT;
    DECLARE v_current_year VARCHAR(4);
    DECLARE p_user_id INT;
    DECLARE p_cardno VARCHAR(20);
		



    
    
    DECLARE error INTEGER DEFAULT 0;
    
		DECLARE CONTINUE HANDLER FOR SQLEXCEPTION set error=1;






    
    
    START TRANSACTION;
    
    
    SET v_current_year = p_yearofadmission;
    
    
    SELECT COUNT(*) INTO v_count 
    FROM user_tb 
    WHERE yearofadmission = v_current_year
    FOR UPDATE;
    
    
    SET p_cardno = CONCAT(
        'C',
        RIGHT(v_current_year, 2),
        LPAD(p_college_id, 2, '0'),
        LPAD(v_count + 1, 5, '0')
    );
    
    
    INSERT INTO user_tb (
        student_img,
        studentno,
        username,
        real_name,
        yearofadmission,
        classes,
        cardno,
        borrow_status,
        create_time,
				card_available
    ) VALUES (
        p_student_img,
        p_studentno,
        p_username,
        p_real_name,
        p_yearofadmission,
        p_classes,
        p_cardno,
        0,
        NOW(),
				DATE_ADD(NOW(), INTERVAL 4 YEAR)
    );
    
    
    SET p_user_id = LAST_INSERT_ID();
    
    
    INSERT INTO user_college_rel_tb (
        user_id,
        college_id
    ) VALUES (
        p_user_id,
        p_college_id
    );
    
    
    IF error = 1 THEN    
        ROLLBACK; 

    ELSE    
        COMMIT;  
    END IF;
    
    SELECT error;
END
;;
delimiter ;

SET FOREIGN_KEY_CHECKS = 1;
