package com.devlog.urlshortener.service;

import com.devlog.urlshortener.dto.UpdateUrlRequest;
import com.devlog.urlshortener.dto.UrlResponse;
import com.devlog.urlshortener.entity.Url;
import com.devlog.urlshortener.exception.UrlNotFoundException;
import com.devlog.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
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

    @Transactional
    public UrlResponse updateUrl(Long id, UpdateUrlRequest request) {

        Url url = urlRepository.findById(id)
                .orElseThrow(() ->
                        new UrlNotFoundException(
                                "URL not found with id: " + id
                        ));

        url.updateOriginalUrl(request.originalUrl());

        return new UrlResponse(
                url.getId(),
                url.getOriginalUrl(),
                url.getShortCode()
        );
    }

    @Transactional
    public void deleteUrl(Long id) {

        Url url = urlRepository.findById(id)
                .orElseThrow(() ->
                        new UrlNotFoundException(
                                "URL not found with id: " + id
                        ));

        urlRepository.delete(url);
    }
    public Page<UrlResponse> getUrlsByUserId(Long userId, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Url> urls = urlRepository.findByUserId(userId, pageable);

        return urls.map(url -> new UrlResponse(
                url.getId(),
                url.getOriginalUrl(),
                url.getShortCode()
        ));
    }
}
