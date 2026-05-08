package com.sinz.website.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Set;

@Data
@AllArgsConstructor
public class LoginUser {
    private Long userId;
    private String username;
    private Set<String> permissions;
}
