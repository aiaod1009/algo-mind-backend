package com.example.demo.controller;

import com.example.demo.Result;
import com.example.demo.entity.ErrorItem;
import com.example.demo.repository.ErrorItemRepository;
import com.example.demo.util.TimeUtils;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ErrorController {

    @Resource
    private ErrorItemRepository errorRepository;

    @GetMapping("/errors")
    public Result<List<ErrorItem>> getErrors() {
        return Result.success(errorRepository.findAll());
    }

    // 接收前端传的毫秒时间戳，转换为LocalDateTime
    @PostMapping("/errors")
    public Result<ErrorItem> addError(@RequestBody ErrorItem errorItem) {
        // 转换前端传的时间戳 → LocalDateTime
        errorItem.setCreatedAt(TimeUtils.timestampToLocalDateTime(errorItem.getCreatedAtTimestamp()));
        ErrorItem save = errorRepository.save(errorItem);
        return Result.success(save);
    }
}