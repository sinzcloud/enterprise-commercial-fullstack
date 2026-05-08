package com.sinz.website.controller;

import com.sinz.website.audit.OperLog;
import com.sinz.website.common.ApiResult;
import com.sinz.website.service.AiService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/ai")
@RequiredArgsConstructor
public class AiController {
    private final AiService aiService;

    @Data
    public static class ChatReq {
        private String message;
    }

    @PostMapping("/chat")
    @OperLog("AI客服对话")
    public ApiResult<String> chat(@RequestBody ChatReq req) {
        return ApiResult.success(aiService.chat(req.getMessage()));
    }
}
