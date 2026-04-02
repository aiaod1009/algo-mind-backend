package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "t_error_item")
public class ErrorItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long levelId;

    @Column(length = 1000)
    private String question;
    @Column(length = 500)
    private String userAnswer;
    @Column(length = 500)
    private String description;

    // 数据库存储的时间字段
    private LocalDateTime createdAt;
    private String analysisStatus = "未分析";
    @Column(length = 2000)
    private String analysis;

    // 【新增】接收前端传的毫秒时间戳（不映射数据库）
    @Transient
    private Long createdAtTimestamp;
}