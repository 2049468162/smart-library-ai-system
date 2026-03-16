package com.smart.lib.entity;

import java.util.List;

/**
 * 问答响应实体类
 */
public class ChatResponse {
    
    /**
     * AI生成的回答
     */
    private String answer;
    
    /**
     * 相关图书列表（可选）
     */
    private List<BookInfo> books;
    
    /**
     * 更新后的对话历史
     */
    private List<ChatMessage> context;

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public List<BookInfo> getBooks() {
        return books;
    }

    public void setBooks(List<BookInfo> books) {
        this.books = books;
    }

    public List<ChatMessage> getContext() {
        return context;
    }

    public void setContext(List<ChatMessage> context) {
        this.context = context;
    }
}
