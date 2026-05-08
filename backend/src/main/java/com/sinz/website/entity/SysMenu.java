package com.sinz.website.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sys_menu")
public class SysMenu {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long parentId;
    private String menuName;
    private String path;
    private String component;
    private String permission;
    private String icon;
    private Integer menuType;
    private Integer sort;
    private Integer visible;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
