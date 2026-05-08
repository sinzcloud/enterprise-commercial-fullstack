package com.sinz.website.security;

import com.sinz.website.entity.SysUser;
import com.sinz.website.mapper.SysMenuMapper;
import com.sinz.website.mapper.SysUserMapper;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    private final SysUserMapper userMapper;
    private final SysMenuMapper menuMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        String h = req.getHeader("Authorization");
        if (StringUtils.hasText(h) && h.startsWith("Bearer ")) {
            try {
                Claims claims = jwtUtil.parse(h.substring(7));
                Long userId = claims.get("userId", Long.class);
                SysUser user = userMapper.selectById(userId);
                if (user != null && user.getStatus() == 1) {
                    Set<String> permissions = menuMapper.selectPermissionsByUserId(userId);
                    LoginUser loginUser = new LoginUser(userId, user.getUsername(), permissions);
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                            loginUser,
                            null,
                            permissions.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList())
                    );
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            } catch (Exception ignored) {
            }
        }
        chain.doFilter(req, res);
    }
}
