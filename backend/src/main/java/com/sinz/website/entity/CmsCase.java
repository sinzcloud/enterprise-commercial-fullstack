package com.sinz.website.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("cms_case")
public class CmsCase {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String industry;
    private String techStack;
    private String coverUrl;
    private String summary;
    private String content;
    private Integer sort;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
