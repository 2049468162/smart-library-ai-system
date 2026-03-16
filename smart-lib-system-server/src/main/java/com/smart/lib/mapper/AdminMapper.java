package com.smart.lib.mapper;

import com.smart.lib.entity.AdminInfo;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

/**
 * 管理员接口层
 * */
@Mapper
@Component
public interface AdminMapper {
    /**
     * 管理员登录方法
     * */
    AdminInfo validateAdmin(AdminInfo adminInfo);
}
