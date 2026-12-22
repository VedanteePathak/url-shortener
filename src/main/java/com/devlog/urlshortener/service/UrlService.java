package com.devlog.urlshortener.service;

import com.devlog.urlshortener.dto.UrlResponse;
import com.devlog.urlshortener.entity.Url;
import com.devlog.urlshortener.exception.UrlNotFoundException;
import com.devlog.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

public class UrlService {
    @Autowired
    private UrlRepository urlRepository;

    public UrlResponse getUrlById(Long id) {

        Url url = urlRepository.findById(id)
                .orElseThrow(() ->
                        new UrlNotFoundException(
                                "URL not found with id: " + id
                        ));

        return new UrlResponse(
                url.getId(),
                url.getOriginalUrl(),
                url.getShortCode()
        );
    }

    public UrlResponse getUrlByShortCode(String shortCode) {

        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new UrlNotFoundException(
                                "URL not found with short code: " + shortCode
                        ));

        return new UrlResponse(
                url.getId(),
                url.getOriginalUrl(),
                url.getShortCode()
        );
    }
}
