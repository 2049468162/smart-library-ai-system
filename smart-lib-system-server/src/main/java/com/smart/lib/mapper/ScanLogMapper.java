package com.smart.lib.mapper;

import com.smart.lib.entity.ScanLog;
import com.smart.lib.util.Pager;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 扫描日志方法接口
 */
@Mapper
@Component
public interface ScanLogMapper {
    /**
     * 插入扫描日志
     * @param scanLog 扫描日志信息
     * @return 受影响的行数
     */
    public Integer insert(ScanLog scanLog);

    /**
     * 分页查询扫描日志
     * @param pager 分页参数,可包含码类型、扫描结果、开始日期、结束日期等查询条件
     * @return 扫描日志列表
     */
    public List<ScanLog> selectByPage(Pager pager);

    /**
     * 查询扫描日志总数
     * @param pager 分页参数,可包含码类型、扫描结果、开始日期、结束日期等查询条件
     * @return 扫描日志总数
     */
    public Integer selectCountByPage(Pager pager);

    /**
     * 根据日志ID查询扫描日志
     * @param logId 日志ID
     * @return 扫描日志信息
     */
    public ScanLog selectById(Integer logId);

    /**
     * 根据操作人ID查询扫描日志
     * @param operatorId 操作人ID
     * @return 扫描日志列表
     */
    public List<ScanLog> selectByOperatorId(Integer operatorId);

    /**
     * 根据码类型查询扫描日志
     * @param codeType 码类型(STUDENT_CODE, BOOK_CODE, UNKNOWN)
     * @return 扫描日志列表
     */
    public List<ScanLog> selectByCodeType(String codeType);
}
