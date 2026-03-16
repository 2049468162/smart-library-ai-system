# 测试数据添加总结

## 执行时间
2026-03-09

## 数据统计

### 图书数据
- **原有图书**: 6本
- **新增图书**: 18本
- **总计图书**: 24本

### 借阅记录
- **原有记录**: 9条
- **新增记录**: 140条
- **总计记录**: 149条

### 图书分类分布
| 分类ID | 分类名称 | 图书数量 |
|--------|----------|----------|
| 1      | 文学     | 2        |
| 2      | 科技     | 2        |
| 3      | 教育     | 2        |
| 4      | 生活     | 2        |
| 5      | 经济     | 2        |
| 6      | 历史     | 2        |
| 7      | 艺术     | 2        |
| 8      | 哲学     | 2        |
| 17     | 其他     | 1        |
| 19     | 其他     | 2        |
| 32     | 其他     | 3        |

### 最近一周借阅趋势
| 日期       | 借阅次数 |
|------------|----------|
| 2026-03-01 | 2        |
| 2026-03-02 | 3        |
| 2026-03-03 | 7        |
| 2026-03-04 | 5        |
| 2026-03-05 | 8        |
| 2026-03-06 | 11       |
| 2026-03-07 | 8        |
| 2026-03-08 | 9        |
| 2026-03-09 | 2        |

## 数据特点

### 借阅记录时间分布
- **过去90天**: 约100条记录
- **过去60天**: 约100条记录
- **最近7天**: 55条记录

### 借阅状态分布
- **已归还** (borrow_status=1): 约60%
- **未归还** (borrow_status=0): 约40%

### 数据生成方式
- 使用MySQL的RAND()函数生成随机数据
- 借阅时间分布在过去90天内
- 用户ID随机分配(1-3)
- 图书ID随机分配(1-24)

## 验证查询

### 查看图书总数
```sql
SELECT COUNT(*) as total_books FROM book_info;
```

### 查看借阅记录总数
```sql
SELECT COUNT(*) as total_orders FROM borrow_order;
```

### 查看图书分类统计
```sql
SELECT category_id, COUNT(*) as book_count 
FROM book_info 
GROUP BY category_id 
ORDER BY category_id;
```

### 查看最近一周借阅趋势
```sql
SELECT DATE(borrow_time) as date, COUNT(*) as orders 
FROM borrow_order 
WHERE borrow_time >= DATE_SUB(NOW(), INTERVAL 7 DAY) 
GROUP BY DATE(borrow_time) 
ORDER BY date;
```

### 查看最近一个月借阅趋势
```sql
SELECT DATE(borrow_time) as date, COUNT(*) as orders 
FROM borrow_order 
WHERE borrow_time >= DATE_SUB(NOW(), INTERVAL 30 DAY) 
GROUP BY DATE(borrow_time) 
ORDER BY date;
```

### 查看最近一年借阅趋势(按月)
```sql
SELECT DATE_FORMAT(borrow_time, '%Y-%m') as month, COUNT(*) as orders 
FROM borrow_order 
WHERE borrow_time >= DATE_SUB(NOW(), INTERVAL 365 DAY) 
GROUP BY DATE_FORMAT(borrow_time, '%Y-%m') 
ORDER BY month;
```

## 影响的功能

### 1. 借阅趋势统计
- **周视图**: 显示最近7天的借阅趋势,数据更丰富
- **月视图**: 显示最近30天的借阅趋势,数据更完整
- **年视图**: 显示最近12个月的借阅趋势,数据更全面

### 2. 图书分类统计
- **饼图**: 显示各分类图书数量占比,数据更均衡
- **柱状图**: 显示各分类图书数量对比,数据更直观

## 注意事项

1. **数据一致性**: 新增的借阅记录使用了随机的用户ID和图书ID,确保数据库中存在对应的记录
2. **时间范围**: 借阅记录分布在过去90天内,确保各个时间段都有数据
3. **状态分布**: 约60%的借阅记录已归还,40%未归还,符合真实场景
4. **数据量**: 总计149条借阅记录,足够展示各种统计图表

## 后续建议

1. **定期清理**: 建议定期清理过期的借阅记录,保持数据库性能
2. **数据备份**: 建议定期备份数据库,防止数据丢失
3. **数据监控**: 建议监控数据增长情况,及时调整数据清理策略
4. **性能优化**: 如果数据量继续增长,建议添加索引优化查询性能
