package com.example.demo.controller;

import com.example.demo.Result;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.util.TimeUtils;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * 用户资料接口，补充字段校验
 */
@RestController
public class UserController {

    private final UserRepository userRepository;
    // 合法的赛道值
    private static final List<String> VALID_TRACKS = List.of("algo", "ds", "contest");

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 更新用户资料
     * PUT /api/users/me
     */
    /**
     * 更新用户资料（含时间戳转换）
     */
    @PutMapping("/users/me")
    public Result<User> updateUserProfile(@RequestBody User userRequest) {
        // 模拟当前登录用户ID（实际从Token解析）
        Long currentUserId = 2L;
        User user = userRepository.findById(currentUserId)
                .orElseThrow(() -> new NoSuchElementException("当前用户ID：" + currentUserId));

        // 基础字段更新（原有逻辑不变）
        if (userRequest.getName() != null && !userRequest.getName().isBlank()) {
            user.setName(userRequest.getName());
        }
        // ... 其他字段校验逻辑（略）

        // 时间戳转换：创建时间/更新时间
        if (userRequest.getCreatedAtTimestamp() != null) {
            user.setCreatedAt(TimeUtils.timestampToOffsetDateTime(userRequest.getCreatedAtTimestamp()));
        }
        // 更新时间：前端传则用传的，否则自动生成
        user.setUpdatedAt(TimeUtils.timestampToOffsetDateTime(userRequest.getUpdatedAtTimestamp()));

        User updatedUser = userRepository.save(user);
        return Result.success(updatedUser);
    }
}