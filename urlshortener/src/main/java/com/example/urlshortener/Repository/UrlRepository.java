package com.example.urlshortener.Repository;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface UrlRepository extends JpaRepository<Url, Long> {

    @Query("SELECT u FROM Url u WHERE u.user = :user AND " +
           "(LOWER(u.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(u.originalUrl) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Url> searchUrls(@Param("user") User user,
                         @Param("keyword") String keyword,
                         Pageable pageable);

    Page<Url> findByUser(User user, Pageable pageable);

    int countByUser(User user);

    Url findByShortUrl(String shortUrl);
}
