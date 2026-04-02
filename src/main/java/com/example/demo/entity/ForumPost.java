package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "t_forum_post")
public class ForumPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String author;
    @Column(name = "author_level")
    private String authorLevel;
    private String avatar;
    private String topic;
    @Column(length = 2000)
    private String content;
    private String quote;
    private String tag;
    private Integer likes = 0;
    private Integer comments = 0;
    @Transient
    private Boolean liked = false;

    // 数据库存储的时间字段
    private OffsetDateTime createdAt = OffsetDateTime.now();

    // 【新增】接收前端传的毫秒时间戳（不映射数据库）
    @Transient
    private Long createdAtTimestamp;
}