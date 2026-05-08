package com.sinz.website.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sinz.website.entity.AiChatMessage;
import com.sinz.website.mapper.AiChatMessageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class AiService {
    private final AiChatMessageMapper messageMapper;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${app.ai.provider:mock}")
    private String provider;
    @Value("${app.ai.api-key:}")
    private String apiKey;
    @Value("${app.ai.base-url:}")
    private String baseUrl;
    @Value("${app.ai.model:deepseek-chat}")
    private String model;

    public String chat(String message) {
        save("user", message);
        String reply;
        if ("mock".equalsIgnoreCase(provider) || apiKey == null || apiKey.isBlank()) {
            reply = "AI客服演示回复：我已收到你的问题【" + message + "】。实际部署时可切换 DeepSeek 或 GPT。";
        } else {
            reply = callOpenAiCompatible(message);
        }
        save("assistant", reply);
        return reply;
    }

    private String callOpenAiCompatible(String message) {
        try {
            String url = baseUrl;
            if (url == null || url.isBlank()) {
                url = "openai".equalsIgnoreCase(provider) ? "https://api.openai.com" : "https://api.deepseek.com";
            }
            url = url.replaceAll("/$", "") + "/v1/chat/completions";

            Map<String, Object> body = new LinkedHashMap<>();
            body.put("model", model);
            body.put("messages", List.of(
                    Map.of("role", "system", "content", "你是企业官网AI客服，请用中文、专业、简洁地回答。"),
                    Map.of("role", "user", "content", message)
            ));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            RestTemplate restTemplate = new RestTemplate();
            String json = restTemplate.postForObject(url, new HttpEntity<>(body, headers), String.class);
            JsonNode node = objectMapper.readTree(json);
            return node.at("/choices/0/message/content").asText("AI接口无返回内容");
        } catch (Exception e) {
            return "AI接口调用失败：" + e.getMessage();
        }
    }

    private void save(String role, String content) {
        AiChatMessage msg = new AiChatMessage();
        msg.setRole(role);
        msg.setContent(content);
        msg.setProvider(provider);
        msg.setModel(model);
        msg.setCreatedAt(LocalDateTime.now());
        messageMapper.insert(msg);
    }
}
