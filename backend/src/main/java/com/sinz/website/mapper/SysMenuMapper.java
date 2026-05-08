package com.sinz.website.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sinz.website.entity.SysMenu;
import org.apache.ibatis.annotations.Select;
import java.util.Set;

public interface SysMenuMapper extends BaseMapper<SysMenu> {
    @Select("""
        SELECT DISTINCT m.permission
        FROM sys_menu m
        JOIN sys_role_menu rm ON rm.menu_id = m.id
        JOIN sys_user_role ur ON ur.role_id = rm.role_id
        WHERE ur.user_id = #{userId}
          AND m.permission IS NOT NULL
          AND m.permission <> ''
    """)
    Set<String> selectPermissionsByUserId(Long userId);
}
