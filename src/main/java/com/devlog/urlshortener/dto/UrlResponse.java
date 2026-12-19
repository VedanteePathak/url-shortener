package com.devlog.urlshortener.dto;

public record UrlResponse(
        Long id,
        String originalUrl,
        String shortCode
) {
}