package com.wen.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wen.Util.ShortCodeGenerator;
import com.wen.domain.ShortUrl;
import com.wen.mapper.ShortUrlMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ShortUrlServiceImpl implements ShortUrlService{
    @Autowired
    private ShortUrlMapper mapper;
    @Override
    @Transactional
    public ShortUrl createShortUrl(String originalUrl) {
        // 1. 检查是否已存在相同原始 URL（可选：如果想做到幂等，即相同 URL 返回相同短码）
        QueryWrapper<ShortUrl> qw = new QueryWrapper<>();
        qw.eq("original_url", originalUrl);
        ShortUrl existing = mapper.selectOne(qw);
        if (existing != null) {
            return existing;
        }
        // 2. 生成短码并确保唯一（碰撞重试）
        String code;
        int maxAttempts = 15;
        int attempt = 0;
        do {
            code = ShortCodeGenerator.randomCode(6); // 6 位
            QueryWrapper<ShortUrl> q2 = new QueryWrapper<>();
            q2.eq("short_code", code);
            ShortUrl s = mapper.selectOne(q2);
            if (s == null) break;
            attempt++;
        } while (attempt < maxAttempts);

        // 3. 保存记录
        ShortUrl record = new ShortUrl();
        record.setOriginalUrl(originalUrl);
        record.setShortCode(code);
        record.setCreatedAt(LocalDateTime.now());
        mapper.insert(record);
        return record;
    }

    @Override
    public ShortUrl findByShortCode(String shortCode) {
        QueryWrapper<ShortUrl> qw = new QueryWrapper<>();
        qw.eq("short_code", shortCode);
        return mapper.selectOne(qw);
    }
}
