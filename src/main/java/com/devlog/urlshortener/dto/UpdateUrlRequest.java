package com.devlog.urlshortener.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUrlRequest(

        @NotBlank(message = "Original URL cannot be blank")
        @Size(max = 2048, message = "URL cannot exceed 2048 characters")
        String originalUrl

) {}