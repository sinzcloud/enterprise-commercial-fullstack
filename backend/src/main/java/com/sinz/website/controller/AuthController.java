package com.sinz.website.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.sinz.website.common.ApiResult;
import com.sinz.website.entity.SysMenu;
import com.sinz.website.entity.SysUser;
import com.sinz.website.mapper.SysMenuMapper;
import com.sinz.website.mapper.SysUserMapper;
import com.sinz.website.security.JwtUtil;
import com.sinz.website.security.LoginUser;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final SysUserMapper userMapper;
    private final SysMenuMapper menuMapper;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Data
    public static class LoginReq {
        private String username;
        private String password;
    }

    @PostMapping("/login")
    public ApiResult<Map<String, Object>> login(@RequestBody LoginReq req) {
        SysUser user = userMapper.selectOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, req.getUsername()));
        if (user == null || user.getStatus() != 1 || !passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return ApiResult.fail(401, "账号或密码错误");
        }
        String token = jwtUtil.generate(user.getId(), user.getUsername());
        Set<String> permissions = menuMapper.selectPermissionsByUserId(user.getId());
        return ApiResult.success(Map.of(
                "token", token,
                "user", Map.of("id", user.getId(), "username", user.getUsername(), "nickname", user.getNickname()),
                "permissions", permissions
        ));
    }

    @GetMapping("/me")
    public ApiResult<Object> me() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return ApiResult.success(principal);
    }

    @GetMapping("/menus")
    public ApiResult<List<SysMenu>> menus() {
        return ApiResult.success(menuMapper.selectList(
                new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getVisible, 1).orderByAsc(SysMenu::getSort)
        ));
    }

    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("admin123"));
    }
}
