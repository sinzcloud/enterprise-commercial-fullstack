package com.sinz.website.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sinz.website.audit.OperLog;
import com.sinz.website.common.*;
import com.sinz.website.entity.CmsBanner;
import com.sinz.website.mapper.CmsBannerMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/admin/cms/banners")
@RequiredArgsConstructor
public class CmsBannerController {
    private final CmsBannerMapper mapper;

    @GetMapping
    @PreAuthorize("hasAuthority('banner:list')")
    public ApiResult<PageResult<CmsBanner>> page(@RequestParam(value = "page", defaultValue = "1") Long page,
                                                 @RequestParam(value = "size", defaultValue = "10") Long size,
                                                 @RequestParam(value = "keyword", required = false) String keyword,
                                                 @RequestParam(value = "status", required = false) Integer status) {
        LambdaQueryWrapper<CmsBanner> w = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            w.like(CmsBanner::getTitle, keyword);
        }
        if (status != null) { w.eq(CmsBanner::getStatus, status); }
        try { w.orderByDesc(CmsBanner::getCreatedAt); } catch (Exception ignored) {}
        Page<CmsBanner> p = mapper.selectPage(new Page<>(page, size), w);
        return ApiResult.success(new PageResult<>(p.getTotal(), p.getCurrent(), p.getSize(), p.getRecords()));
    }

    @PostMapping
    @OperLog("Banner管理-新增")
    public ApiResult<CmsBanner> create(@RequestBody CmsBanner e) {
        try { e.setCreatedAt(LocalDateTime.now()); e.setUpdatedAt(LocalDateTime.now()); } catch (Exception ignored) {}
        mapper.insert(e);
        return ApiResult.success(e);
    }

    @PutMapping("/{id}")
    @OperLog("Banner管理-编辑")
    public ApiResult<Boolean> update(@PathVariable Long id, @RequestBody CmsBanner e) {
        e.setId(id);
        try { e.setUpdatedAt(LocalDateTime.now()); } catch (Exception ignored) {}
        return ApiResult.success(mapper.updateById(e) > 0);
    }

    @DeleteMapping("/{id}")
    @OperLog("Banner管理-删除")
    public ApiResult<Boolean> delete(@PathVariable Long id) {
        return ApiResult.success(mapper.deleteById(id) > 0);
    }
}
