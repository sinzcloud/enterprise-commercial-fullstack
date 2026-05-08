package com.sinz.website.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("file_resource")
public class FileResource {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String originalName;
    private String fileName;
    private String fileUrl;
    private String bucket;
    private String contentType;
    private Long sizeBytes;
    private LocalDateTime createdAt;
}
