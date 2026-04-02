package com.example.demo.util;

import java.time.*;

/**
 * 时间转换工具：处理毫秒时间戳与日期类型的转换
 */
public class TimeUtils {

    /**
     * 毫秒时间戳 → LocalDateTime（默认系统时区）
     */
    public static LocalDateTime timestampToLocalDateTime(Long timestamp) {
        if (timestamp == null || timestamp < 0) {
            return LocalDateTime.now();
        }
        Instant instant = Instant.ofEpochMilli(timestamp);
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

    /**
     * 毫秒时间戳 → OffsetDateTime（默认系统时区）
     */
    public static OffsetDateTime timestampToOffsetDateTime(Long timestamp) {
        if (timestamp == null || timestamp < 0) {
            return OffsetDateTime.now();
        }
        Instant instant = Instant.ofEpochMilli(timestamp);
        return OffsetDateTime.ofInstant(instant, ZoneId.systemDefault());
    }

    /**
     * 日期类型 → 毫秒时间戳（用于返回前端）
     */
    public static Long toTimestamp(LocalDateTime localDateTime) {
        return localDateTime == null ? null
                : localDateTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public static Long toTimestamp(OffsetDateTime offsetDateTime) {
        return offsetDateTime == null ? null
                : offsetDateTime.toInstant().toEpochMilli();
    }
}