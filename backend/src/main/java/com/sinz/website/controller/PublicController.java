package com.sinz.website.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sinz.website.common.ApiResult;
import com.sinz.website.entity.*;
import com.sinz.website.mapper.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class PublicController {
    private final ContactInquiryMapper inquiryMapper;
    private final CmsBannerMapper bannerMapper;
    private final CmsArticleMapper articleMapper;
    private final CmsCaseMapper caseMapper;

    @PostMapping("/contact/submit")
    public ApiResult<ContactInquiry> submit(@RequestBody ContactInquiry e) {
        e.setStatus(0);
        e.setCreatedAt(LocalDateTime.now());
        e.setUpdatedAt(LocalDateTime.now());
        inquiryMapper.insert(e);
        return ApiResult.success(e);
    }

    @GetMapping("/banners")
    public ApiResult<?> banners() {
        return ApiResult.success(bannerMapper.selectList(new LambdaQueryWrapper<CmsBanner>().eq(CmsBanner::getStatus, 1).orderByAsc(CmsBanner::getSort)));
    }

    @GetMapping("/articles")
    public ApiResult<?> articles() {
        return ApiResult.success(articleMapper.selectList(new LambdaQueryWrapper<CmsArticle>().eq(CmsArticle::getStatus, 1).orderByAsc(CmsArticle::getSort)));
    }

    @GetMapping("/cases")
    public ApiResult<?> cases() {
        return ApiResult.success(caseMapper.selectList(new LambdaQueryWrapper<CmsCase>().eq(CmsCase::getStatus, 1).orderByAsc(CmsCase::getSort)));
    }
}
