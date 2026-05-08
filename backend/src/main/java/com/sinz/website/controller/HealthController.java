package com.sinz.website.controller;

import com.sinz.website.common.ApiResult;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HealthController {
    @GetMapping("/api/health")
    public ApiResult<?> health() {
        return ApiResult.success(Map.of("status", "UP", "time", LocalDateTime.now().toString()));
    }
}
