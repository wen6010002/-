package com.wen.service;

import com.wen.domain.ShortUrl;

public interface ShortUrlService {
    ShortUrl createShortUrl(String originalUrl);
    ShortUrl findByShortCode(String shortCode);
}
