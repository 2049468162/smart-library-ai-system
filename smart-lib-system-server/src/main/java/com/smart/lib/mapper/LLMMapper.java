package com.smart.lib.mapper;

import com.smart.lib.entity.BookInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * AI自动化查询接口方法
 * */
@Mapper
public interface LLMMapper {
    /**
     * LLM根据语义提取关键字并进行查询
     * */
    public List<BookInfo> getBookInfoByAI(BookInfo bookInfo);
}
