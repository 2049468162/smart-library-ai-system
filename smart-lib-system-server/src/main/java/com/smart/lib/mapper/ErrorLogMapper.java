package com.smart.lib.mapper;

import com.smart.lib.entity.ErrorLog;
import com.smart.lib.util.Pager;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 错误日志方法接口
 */
@Mapper
@Component
public interface ErrorLogMapper {
    /**
     * 插入错误日志
     * @param errorLog 错误日志信息
     * @return 受影响的行数
     */
    public Integer insert(ErrorLog errorLog);

    /**
     * 分页查询错误日志
     * @param pager 分页参数,可包含错误类型、开始日期、结束日期等查询条件
     * @return 错误日志列表
     */
    public List<ErrorLog> selectByPage(Pager pager);

    /**
     * 查询错误日志总数
     * @param pager 分页参数,可包含错误类型、开始日期、结束日期等查询条件
     * @return 错误日志总数
     */
    public Integer selectCountByPage(Pager pager);

    /**
     * 根据日志ID查询错误日志
     * @param logId 日志ID
     * @return 错误日志信息
     */
    public ErrorLog selectById(Integer logId);

    /**
     * 根据错误类型查询错误日志
     * @param errorType 错误类型
     * @return 错误日志列表
     */
    public List<ErrorLog> selectByErrorType(String errorType);

    /**
     * 根据操作人ID查询错误日志
     * @param operatorId 操作人ID
     * @return 错误日志列表
     */
    public List<ErrorLog> selectByOperatorId(Integer operatorId);
}
