-- 修正图书数据：使用真实的中文图书信息

UPDATE book_info SET title = '活着', author = '余华', publisher = '作家出版社', isbn = '9787506365437', location = '18-3' WHERE book_id = 7;

UPDATE book_info SET title = '三体', author = '刘慈欣', publisher = '重庆出版社', isbn = '9787536692930', location = '17-1' WHERE book_id = 8;

UPDATE book_info SET title = '平凡的世界', author = '路遥', publisher = '北京十月文艺出版社', isbn = '9787530216781', location = '18-2' WHERE book_id = 9;

UPDATE book_info SET title = '百年孤独', author = '加西亚·马尔克斯', publisher = '南海出版公司', isbn = '9787544253994', location = '17-2' WHERE book_id = 10;

UPDATE book_info SET title = '人类简史', author = '尤瓦尔·赫拉利', publisher = '中信出版社', isbn = '9787508647357', location = '16-1' WHERE book_id = 11;

UPDATE book_info SET title = 'Java核心技术卷I', author = '凯·S·霍斯特曼', publisher = '机械工业出版社', isbn = '9787111544968', location = '15-1' WHERE book_id = 12;

UPDATE book_info SET title = 'Python编程从入门到实践', author = '埃里克·马瑟斯', publisher = '人民邮电出版社', isbn = '9787115428028', location = '15-2' WHERE book_id = 13;

UPDATE book_info SET title = '算法导论', author = '托马斯·科尔曼', publisher = '机械工业出版社', isbn = '9787111407010', location = '15-3' WHERE book_id = 14;

UPDATE book_info SET title = '深入理解计算机系统', author = '兰德尔·E·布莱恩特', publisher = '机械工业出版社', isbn = '9787111544937', location = '16-2' WHERE book_id = 15;

UPDATE book_info SET title = '数据结构与算法分析', author = '马克·艾伦·维斯', publisher = '机械工业出版社', isbn = '9787111528395', location = '16-3' WHERE book_id = 16;

UPDATE book_info SET title = '红楼梦', author = '曹雪芹', publisher = '人民文学出版社', isbn = '9787020002207', location = '19-1' WHERE book_id = 17;

UPDATE book_info SET title = '西游记', author = '吴承恩', publisher = '人民文学出版社', isbn = '9787020008735', location = '19-2' WHERE book_id = 18;

UPDATE book_info SET title = '水浒传', author = '施耐庵', publisher = '人民文学出版社', isbn = '9787020015498', location = '19-3' WHERE book_id = 19;

UPDATE book_info SET title = '三国演义', author = '罗贯中', publisher = '人民文学出版社', isbn = '9787020002191', location = '20-1' WHERE book_id = 20;

UPDATE book_info SET title = '围城', author = '钱钟书', publisher = '人民文学出版社', isbn = '9787020024759', location = '20-2' WHERE book_id = 21;

UPDATE book_info SET title = '白夜行', author = '东野圭吾', publisher = '南海出版公司', isbn = '9787544242516', location = '20-3' WHERE book_id = 22;

UPDATE book_info SET title = '解忧杂货店', author = '东野圭吾', publisher = '南海出版公司', isbn = '9787544270878', location = '21-1' WHERE book_id = 23;

UPDATE book_info SET title = '小王子', author = '圣埃克苏佩里', publisher = '人民文学出版社', isbn = '9787020042494', location = '21-2' WHERE book_id = 24;

-- 更新借阅记录的时间为2026年3月1日到3月8日
UPDATE borrow_order SET borrow_time = '2026-03-01 10:30:00', due_time = '2026-03-31 10:30:00', return_time = '2026-03-05 14:20:00' WHERE order_id = 1;

UPDATE borrow_order SET borrow_time = '2026-03-02 14:15:00', due_time = '2026-04-01 14:15:00', return_time = NULL WHERE order_id = 2;

UPDATE borrow_order SET borrow_time = '2026-03-03 09:45:00', due_time = '2026-04-02 09:45:00', return_time = '2026-03-07 16:30:00' WHERE order_id = 3;

UPDATE borrow_order SET borrow_time = '2026-03-01 11:20:00', due_time = '2026-03-31 11:20:00', return_time = NULL WHERE order_id = 4;

UPDATE borrow_order SET borrow_time = '2026-03-04 15:00:00', due_time = '2026-04-03 15:00:00', return_time = '2026-03-06 10:15:00' WHERE order_id = 5;

UPDATE borrow_order SET borrow_time = '2026-03-02 08:30:00', due_time = '2026-04-01 08:30:00', return_time = NULL WHERE order_id = 6;

UPDATE borrow_order SET borrow_time = '2026-03-05 13:45:00', due_time = '2026-04-04 13:45:00', return_time = '2026-03-08 09:20:00' WHERE order_id = 7;

UPDATE borrow_order SET borrow_time = '2026-03-03 16:10:00', due_time = '2026-04-02 16:10:00', return_time = NULL WHERE order_id = 8;

UPDATE borrow_order SET borrow_time = '2026-03-06 10:00:00', due_time = '2026-04-05 10:00:00', return_time = '2026-03-07 14:45:00' WHERE order_id = 9;
