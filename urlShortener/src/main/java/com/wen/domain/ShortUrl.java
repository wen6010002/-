package com.wen.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("short_url")
public class ShortUrl {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String originalUrl;
    private String shortCode;
    private LocalDateTime createdAt;
}
