package com.example.demo.ai;

import com.example.demo.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AiTestController {
    private final DouBaoAiService douBaoAiService;

    @PostMapping("/ai/test")
    public Result<String> testAi(@RequestParam String message) {
        String result = douBaoAiService.sendToAi(message);
        return Result.success(result);
    }
}