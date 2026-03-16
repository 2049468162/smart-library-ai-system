package com.smart.lib.mapper;

import com.smart.lib.entity.OperationLog;
import com.smart.lib.util.Pager;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 操作日志方法接口
 */
@Mapper
@Component
public interface OperationLogMapper {
    /**
     * 插入操作日志
     * @param operationLog 操作日志信息
     * @return 受影响的行数
     */
    public Integer insert(OperationLog operationLog);

    /**
     * 分页查询操作日志
     * @param pager 分页参数,可包含操作类型、开始日期、结束日期等查询条件
     * @return 操作日志列表
     */
    public List<OperationLog> selectByPage(Pager pager);

    /**
     * 查询操作日志总数
     * @param pager 分页参数,可包含操作类型、开始日期、结束日期等查询条件
     * @return 操作日志总数
     */
    public Integer selectCountByPage(Pager pager);

    /**
     * 根据日志ID查询操作日志
     * @param logId 日志ID
     * @return 操作日志信息
     */
    public OperationLog selectById(Integer logId);

    /**
     * 根据操作人ID查询操作日志
     * @param operatorId 操作人ID
     * @return 操作日志列表
     */
    public List<OperationLog> selectByOperatorId(Integer operatorId);
}
