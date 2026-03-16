package com.smart.lib.mapper;

import com.smart.lib.entity.FAQItem;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * FAQ数据访问层
 */
@Mapper
public interface FAQMapper {
    
    /**
     * 查询所有FAQ
     * @return FAQ列表
     */
    List<FAQItem> getAllFAQs();
}
