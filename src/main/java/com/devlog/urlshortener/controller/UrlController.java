package com.devlog.urlshortener.controller;

import com.devlog.urlshortener.dto.UpdateUrlRequest;
import com.devlog.urlshortener.dto.UrlResponse;
import com.devlog.urlshortener.service.UrlService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PutMapping("/urls/{id}")
    public ResponseEntity<UrlResponse> updateUrl(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUrlRequest request) {

        UrlResponse response = urlService.updateUrl(id, request);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/urls/{id}")
    public ResponseEntity<Void> deleteUrl(@PathVariable Long id) {

        urlService.deleteUrl(id);

        return ResponseEntity.noContent().build();
    }
}
