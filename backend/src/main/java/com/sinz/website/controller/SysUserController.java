package com.sinz.website.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sinz.website.audit.OperLog;
import com.sinz.website.common.*;
import com.sinz.website.entity.SysUser;
import com.sinz.website.mapper.SysUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/admin/system/users")
@RequiredArgsConstructor
public class SysUserController {
    private final SysUserMapper mapper;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    @PreAuthorize("hasAuthority('user:list')")
    public ApiResult<PageResult<SysUser>> page(@RequestParam(value = "page", defaultValue = "1") Long page,
                                               @RequestParam(value = "size", defaultValue = "10") Long size,
                                               @RequestParam(value = "keyword", required = false) String keyword,
                                               @RequestParam(value = "status", required = false) Integer status) {
        LambdaQueryWrapper<SysUser> w = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            w.like(SysUser::getUsername, keyword);
        }
        if (status != null) {
            w.eq(SysUser::getStatus, status);
        }
        try {
            w.orderByDesc(SysUser::getCreatedAt);
        } catch (Exception ignored) {
        }
        Page<SysUser> p = mapper.selectPage(new Page<>(page, size), w);
        return ApiResult.success(new PageResult<>(p.getTotal(), p.getCurrent(), p.getSize(), p.getRecords()));
    }

    @PostMapping
    @OperLog("用户管理-新增")
    public ApiResult<SysUser> create(@RequestBody SysUser e) {
        if (e.getPassword() == null || e.getPassword().isBlank()) {
            e.setPassword(passwordEncoder.encode("123456"));
        }
        try {
            e.setCreatedAt(LocalDateTime.now());
            e.setUpdatedAt(LocalDateTime.now());
        } catch (Exception ignored) {
        }
        mapper.insert(e);
        return ApiResult.success(e);
    }

    @PutMapping("/{id}")
    @OperLog("用户管理-编辑")
    public ApiResult<Boolean> update(@PathVariable Long id, @RequestBody SysUser e) {
        e.setId(id);
        try {
            e.setUpdatedAt(LocalDateTime.now());
        } catch (Exception ignored) {
        }
        return ApiResult.success(mapper.updateById(e) > 0);
    }

    @DeleteMapping("/{id}")
    @OperLog("用户管理-删除")
    public ApiResult<Boolean> delete(@PathVariable Long id) {
        return ApiResult.success(mapper.deleteById(id) > 0);
    }
}
