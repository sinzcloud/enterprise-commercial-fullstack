package com.sinz.website.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sinz.website.audit.OperLog;
import com.sinz.website.common.*;
import com.sinz.website.entity.SysMenu;
import com.sinz.website.mapper.SysMenuMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/admin/system/menus")
@RequiredArgsConstructor
public class SysMenuController {
    private final SysMenuMapper mapper;

    @GetMapping
    @PreAuthorize("hasAuthority('menu:list')")
    public ApiResult<PageResult<SysMenu>> page(@RequestParam(value = "page", defaultValue = "1") Long page,
                                               @RequestParam(value = "size", defaultValue = "10") Long size,
                                               @RequestParam(value = "keyword", required = false) String keyword,
                                               @RequestParam(value = "status", required = false) Integer status) {
        LambdaQueryWrapper<SysMenu> w = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(keyword)) {
            w.like(SysMenu::getMenuName, keyword);
        }
        if (status != null) {
            w.eq(SysMenu::getVisible, status);
        }
        try {
            w.orderByDesc(SysMenu::getCreatedAt);
        } catch (Exception ignored) {
        }
        Page<SysMenu> p = mapper.selectPage(new Page<>(page, size), w);
        return ApiResult.success(new PageResult<>(p.getTotal(), p.getCurrent(), p.getSize(), p.getRecords()));
    }

    @PostMapping
    @OperLog("菜单权限-新增")
    public ApiResult<SysMenu> create(@RequestBody SysMenu e) {
        try {
            e.setCreatedAt(LocalDateTime.now());
            e.setUpdatedAt(LocalDateTime.now());
        } catch (Exception ignored) {
        }
        mapper.insert(e);
        return ApiResult.success(e);
    }

    @PutMapping("/{id}")
    @OperLog("菜单权限-编辑")
    public ApiResult<Boolean> update(@PathVariable Long id, @RequestBody SysMenu e) {
        e.setId(id);
        try {
            e.setUpdatedAt(LocalDateTime.now());
        } catch (Exception ignored) {
        }
        return ApiResult.success(mapper.updateById(e) > 0);
    }

    @DeleteMapping("/{id}")
    @OperLog("菜单权限-删除")
    public ApiResult<Boolean> delete(@PathVariable Long id) {
        return ApiResult.success(mapper.deleteById(id) > 0);
    }
}
