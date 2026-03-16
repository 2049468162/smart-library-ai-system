package com.smart.lib.entity;

import java.util.List;
import java.util.Map;

/**
 * 意图实体类
 */
public class Intent {
    
    /**
     * 意图类型
     */
    private IntentType type;
    
    /**
     * 提取的关键词
     */
    private List<String> keywords;
    
    /**
     * 实体识别结果（如：分类名、作者名、书名）
     */
    private Map<String, String> entities;

    public IntentType getType() {
        return type;
    }

    public void setType(IntentType type) {
        this.type = type;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public Map<String, String> getEntities() {
        return entities;
    }

    public void setEntities(Map<String, String> entities) {
        this.entities = entities;
    }
}
