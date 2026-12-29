package com.devlog.urlshortener.repository;

import com.devlog.urlshortener.entity.Url;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UrlRepository extends JpaRepository<Url, Long > {
    Optional<Url> findByShortCode(String shortCode);
    Optional<Url> findById(Long id);
    List<Url> findByUserId(Long userId);

    List<Url> findByOriginalUrl(String originalUrl);

    boolean existsByShortCode(String shortCode);

    long countByUserId(Long userId);

    @Query("""
    SELECT u
    FROM Url u
    WHERE u.userId = :userId
    ORDER BY u.createdAt DESC
""")
    List<Url> findRecentUrlsByUserId(@Param("userId") Long userId);

    Page<Url> findByUserId(Long userId, Pageable pageable);
}
