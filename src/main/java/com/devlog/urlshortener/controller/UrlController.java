package com.devlog.urlshortener.controller;

import com.devlog.urlshortener.dto.UrlResponse;
import com.devlog.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public class UrlController {
    @Autowired
    private UrlService urlService;

    @GetMapping("/urls/{id}")
    public ResponseEntity<UrlResponse> getUrlById(
            @PathVariable Long id) {

        UrlResponse response = urlService.getUrlById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/urls/short-code/{shortCode}")
    public ResponseEntity<UrlResponse> getUrlByShortCode(
            @PathVariable String shortCode) {

        UrlResponse response =
                urlService.getUrlByShortCode(shortCode);

        return ResponseEntity.ok(response);
    }
}
