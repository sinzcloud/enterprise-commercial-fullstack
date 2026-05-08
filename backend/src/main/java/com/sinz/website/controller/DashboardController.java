package com.sinz.website.controller;

import com.sinz.website.common.ApiResult;
import com.sinz.website.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final ContactInquiryMapper inquiryMapper;
    private final SysUserMapper userMapper;
    private final CmsArticleMapper articleMapper;
    private final CmsCaseMapper caseMapper;
    private final FileResourceMapper fileMapper;
    private final SysOperLogMapper logMapper;

    @GetMapping("/stats")
    public ApiResult<Map<String, Object>> stats() {
        return ApiResult.success(Map.of(
                "inquiries", inquiryMapper.selectCount(null),
                "users", userMapper.selectCount(null),
                "articles", articleMapper.selectCount(null),
                "cases", caseMapper.selectCount(null),
                "files", fileMapper.selectCount(null),
                "logs", logMapper.selectCount(null)
        ));
    }
}
