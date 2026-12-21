package com.devlog.urlshortener.repository;

import com.devlog.urlshortener.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlRepository extends JpaRepository<Url, Long > {
}
