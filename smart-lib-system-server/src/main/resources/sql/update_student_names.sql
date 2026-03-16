-- 更新学生姓名和班级信息
-- 使用更真实的中文姓名

USE smartlibdb;

-- 更新学生姓名和班级 (ID 1-20)
UPDATE user_tb SET real_name = '张思远', classes = '计算机科学与技术1班' WHERE user_id = 1;
UPDATE user_tb SET real_name = '李雨欣', classes = '软件工程2班' WHERE user_id = 2;
UPDATE user_tb SET real_name = '王浩然', classes = '人工智能3班' WHERE user_id = 3;
UPDATE user_tb SET real_name = '赵梓涵', classes = '工商管理1班' WHERE user_id = 4;
UPDATE user_tb SET real_name = '刘诗涵', classes = '会计学2班' WHERE user_id = 5;
UPDATE user_tb SET real_name = '孙宇轩', classes = '金融学3班' WHERE user_id = 6;
UPDATE user_tb SET real_name = '周雨桐', classes = '临床医学1班' WHERE user_id = 7;
UPDATE user_tb SET real_name = '吴梓豪', classes = '口腔医学2班' WHERE user_id = 8;
UPDATE user_tb SET real_name = '郑欣怡', classes = '护理学3班' WHERE user_id = 9;
UPDATE user_tb SET real_name = '王子轩', classes = '音乐表演1班' WHERE user_id = 10;
UPDATE user_tb SET real_name = '李诗雅', classes = '视觉传达设计2班' WHERE user_id = 11;
UPDATE user_tb SET real_name = '张浩宇', classes = '环境设计3班' WHERE user_id = 12;
UPDATE user_tb SET real_name = '刘雨萱', classes = '机械工程1班' WHERE user_id = 13;
UPDATE user_tb SET real_name = '陈俊杰', classes = '电气工程2班' WHERE user_id = 14;
UPDATE user_tb SET real_name = '杨梓萱', classes = '土木工程3班' WHERE user_id = 15;
UPDATE user_tb SET real_name = '黄思琪', classes = '法学1班' WHERE user_id = 16;
UPDATE user_tb SET real_name = '林宇航', classes = '知识产权2班' WHERE user_id = 17;
UPDATE user_tb SET real_name = '徐雨涵', classes = '英语1班' WHERE user_id = 18;
UPDATE user_tb SET real_name = '马梓轩', classes = '日语2班' WHERE user_id = 19;
UPDATE user_tb SET real_name = '朱雨桐', classes = '法语3班' WHERE user_id = 20;

-- 更新特殊角色的学生 (ID 31-34)
UPDATE user_tb SET real_name = '陈浩然', classes = '数字媒体艺术1班' WHERE user_id = 31;
UPDATE user_tb SET real_name = '李明轩', classes = '自动化2班' WHERE user_id = 32;
UPDATE user_tb SET real_name = '王诗涵', classes = '网络工程1班' WHERE user_id = 33;
UPDATE user_tb SET real_name = '张宇航', classes = '药学3班' WHERE user_id = 34;
