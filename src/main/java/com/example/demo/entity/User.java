package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    private Integer points;
    private String bio;
    private String gender;
    private String avatar;
    private String targetTrack;
    private Integer weeklyGoal;

    // 数据库存储的时间字段
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    // 【新增】接收前端传的毫秒时间戳（不映射数据库）
    @Transient
    private Long createdAtTimestamp;
    @Transient
    private Long updatedAtTimestamp;
}