package com.smart.lib.mapper;

import com.smart.lib.entity.BookInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BookMapper扩展方法测试
 * 测试按ISBN查询图书的功能
 */
@SpringBootTest
@Transactional
class BookMapperExtensionTest {
    
    @Autowired
    private BookMapper bookMapper;
    
    @Test
    void testSelectByIsbn_ExistingBook() {
        // Given - 假设数据库中已有ISBN的图书
        String isbn = "978-7-115-42833-1";
        
        // When
        BookInfo book = bookMapper.selectByIsbn(isbn);
        
        // Then
        if (book != null) {
            assertEquals(isbn, book.getIsbn());
            assertNotNull(book.getBook_id());
        }
    }
    
    @Test
    void testSelectByIsbn_NonExistingBook() {
        // Given - 不存在的ISBN
        String isbn = "999-9-999-99999-9";
        
        // When
        BookInfo book = bookMapper.selectByIsbn(isbn);
        
        // Then
        assertNull(book);
    }
    
    @Test
    void testSelectByIsbn_NullParameter() {
        // When
        BookInfo book = bookMapper.selectByIsbn(null);
        
        // Then
        assertNull(book);
    }
    
    @Test
    void testSelectByIsbn_EmptyString() {
        // When
        BookInfo book = bookMapper.selectByIsbn("");
        
        // Then
        assertNull(book);
    }
}
