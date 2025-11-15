package com.wen.controller;

import com.wen.domain.ShortUrl;
import com.wen.domain.ShortenRequest;
import com.wen.service.ShortUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
public class ShortUrlController {
    @Autowired
    private ShortUrlService service;
    private final String domain = "http://localhost:8080";

    @PostMapping("/api/shorten")
    public ResponseEntity<?> shorten(@RequestBody ShortenRequest req){
        if (req == null || req.getUrl() == null||req.getUrl().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("{\"error\":\"url is required\"}");
        }
        ShortUrl result = service.createShortUrl(req.getUrl().trim());
        String shortUrl = domain + "/" + result.getShortCode();
        return ResponseEntity.ok().body("{\"short_url\":\"" + shortUrl + "\"}");
    }

    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable("shortCode") String shortCode, HttpServletResponse response) throws IOException {
        ShortUrl found = service.findByShortCode(shortCode);
        if (found == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        response.setStatus(HttpServletResponse.SC_FOUND);
        response.setHeader("Location", found.getOriginalUrl());
    }

}
