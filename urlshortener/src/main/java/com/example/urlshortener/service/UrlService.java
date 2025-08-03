package com.example.urlshortener.service;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.model.User;
import com.example.urlshortener.Repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository urlRepository;

    public boolean canUserAddUrl(User user) {
        return urlRepository.countByUser(user) < 5;
    }

    public Url addUrl(User user, String title, String originalUrl) {
        if (!canUserAddUrl(user)) {
            return null;
        }
        String shortUrl = UUID.randomUUID().toString().substring(0, 8);
        Url url = new Url(title, originalUrl, shortUrl, user);
        return urlRepository.save(url);
    }

    /**public Page<Url> getUrls(User user, String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return urlRepository.findByUserAndTitleContainingIgnoreCaseOrOriginalUrlContainingIgnoreCase(
                user, keyword, keyword, pageable);
    }**/
    public Page<Url> getUrls(User user, String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        if (keyword != null && !keyword.trim().isEmpty()) {
            return urlRepository.searchUrls(user, keyword, pageable);
        } else {
            return urlRepository.findByUser(user, pageable);
        }
    }

    
    
    public Optional<Url> getById(Long id) {
        return urlRepository.findById(id);
    }

    public void deleteUrl(Long id) {
        urlRepository.deleteById(id);
    }

    public Url updateUrl(Url url) {
        return urlRepository.save(url);
    }
    
    public Url findByShortUrl(String shortUrl) {
        return urlRepository.findByShortUrl(shortUrl);
    }
    
    

}
