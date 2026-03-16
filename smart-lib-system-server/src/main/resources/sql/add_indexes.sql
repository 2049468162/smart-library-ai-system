-- AI推荐系统性能优化索引

-- 为book_info表的category_id添加索引
CREATE INDEX idx_book_category ON book_info(category_id);

-- 为book_info表的borrow_copies添加索引（用于热门图书查询）
CREATE INDEX idx_book_borrow_copies ON book_info(borrow_copies DESC);

-- 为borrow_order表的user_id和borrow_status添加复合索引（用于查询用户借阅历史）
CREATE INDEX idx_borrow_user_status ON borrow_order(user_id, borrow_status);

-- 为borrow_order表的borrow_time添加索引（用于时间范围查询）
CREATE INDEX idx_borrow_time ON borrow_order(borrow_time);
