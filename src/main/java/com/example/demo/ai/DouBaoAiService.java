package com.example.demo.ai;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DouBaoAiService {

    private static final Logger logger = LoggerFactory.getLogger(DouBaoAiService.class);
    private final RestTemplate restTemplate;
    private final DouBaoProperties properties;

    /**
     * 内部调用豆包大模型（100%复用你之前能跑的Chat API逻辑）
     */
    public String sendToAi(String userText) {
        try {
            // ====================== 1. 请求头（和你之前完全一致）======================
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Bearer " + properties.getKey());

            // ====================== 2. 请求体（和你之前完全一致：messages + text）======================
            Map<String, Object> requestBody = Map.of(
                    "model", properties.getModel(),
                    "messages", List.of(Map.of(
                            "role", "user",
                            "content", List.of(Map.of(
                                    "type", "text",
                                    "text", userText
                            ))
                    ))
            );

            // ====================== 3. 发送请求（直接用配置的完整url）======================
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
            Map<String, Object> response = restTemplate.postForObject(
                    properties.getUrl(),
                    request,
                    Map.class
            );

            // ====================== 4. 打印完整返回（调试用）======================
            logger.info("=== 豆包API完整返回 ===");
            logger.info("{}", response);

            // ====================== 5. 解析响应（和你之前完全一致：choices -> message -> content）======================
            if (response == null || !response.containsKey("choices")) {
                return "AI响应格式异常";
            }

            List<?> choices = (List<?>) response.get("choices");
            if (choices.isEmpty()) {
                return "AI无返回结果";
            }

            Map<?, ?> choice = (Map<?, ?>) choices.get(0);
            Map<?, ?> message = (Map<?, ?>) choice.get("message");
            return message.get("content").toString();

        } catch (Exception e) {
            logger.error("豆包API调用失败", e);
            return "调用失败：" + e.getMessage();
        }
    }
}