package com.sinz.website.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sinz.website.audit.OperLog;
import com.sinz.website.common.ApiResult;
import com.sinz.website.common.PageResult;
import com.sinz.website.entity.FileResource;
import com.sinz.website.mapper.FileResourceMapper;
import io.minio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api/admin/files")
@RequiredArgsConstructor
public class FileController {
    private final FileResourceMapper fileMapper;
    private final MinioClient minioClient;

    @Value("${app.minio.bucket}")
    private String bucket;

    @Value("${app.minio.public-endpoint}")
    private String publicEndpoint;

    @PostMapping("/upload")
    @OperLog("MinIO文件上传")
    public ApiResult<FileResource> upload(@RequestParam("file") MultipartFile file) throws Exception {
        ensureBucket();

        String original = Objects.requireNonNull(file.getOriginalFilename());
        String suffix = original.contains(".") ? original.substring(original.lastIndexOf(".")) : "";
        String fileName = UUID.randomUUID() + suffix;

        minioClient.putObject(
                PutObjectArgs.builder()
                        .bucket(bucket)
                        .object(fileName)
                        .stream(file.getInputStream(), file.getSize(), -1)
                        .contentType(file.getContentType())
                        .build()
        );

        FileResource res = new FileResource();
        res.setOriginalName(original);
        res.setFileName(fileName);
        res.setBucket(bucket);
        res.setFileUrl(publicEndpoint + "/" + bucket + "/" + fileName);
        res.setContentType(file.getContentType());
        res.setSizeBytes(file.getSize());
        res.setCreatedAt(LocalDateTime.now());
        fileMapper.insert(res);

        return ApiResult.success(res);
    }

    @GetMapping
    public ApiResult<PageResult<FileResource>> page(@RequestParam(value = "page", defaultValue = "1") Long page,
                                                    @RequestParam(value = "size", defaultValue = "10") Long size) {
        Page<FileResource> p = fileMapper.selectPage(new Page<>(page, size), null);
        return ApiResult.success(new PageResult<>(p.getTotal(), p.getCurrent(), p.getSize(), p.getRecords()));
    }

    private void ensureBucket() throws Exception {
        boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucket).build());
        if (!exists) {
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
        }
    }
}
