package com.example.urlshortener.controller.api;

import com.example.urlshortener.model.Url;
import com.example.urlshortener.model.User;
import com.example.urlshortener.service.UrlService;
import com.example.urlshortener.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/urls")
public class UrlRestController {

    @Autowired private UrlService urlService;
    @Autowired private UserService userService;

    private User getAuthenticatedUser(Authentication auth) {
        return userService.findByUsername(auth.getName());
    }

    @GetMapping
    public Page<Url> getUrls(Authentication auth,
                             @RequestParam(defaultValue = "0") int page,
                             @RequestParam(defaultValue = "5") int size,
                             @RequestParam(required = false) String keyword) {
        return urlService.getUrls(getAuthenticatedUser(auth), keyword, page, size);
    }

    @PostMapping
    public ResponseEntity<Url> createUrl(@RequestBody UrlCreateRequest request, Authentication auth) {
        User user = getAuthenticatedUser(auth);
        if (!urlService.canUserAddUrl(user)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        Url newUrl = urlService.addUrl(user, request.getTitle(), request.getOriginalUrl());
        return ResponseEntity.ok(newUrl);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Url> updateUrl(@PathVariable Long id, @RequestBody UrlCreateRequest request) {
        Url url = urlService.getById(id).orElse(null);
        if (url == null) {
            return ResponseEntity.notFound().build();
        }
        url.setTitle(request.getTitle());
        url.setOriginalUrl(request.getOriginalUrl());
        return ResponseEntity.ok(urlService.updateUrl(url));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUrl(@PathVariable Long id) {
        urlService.deleteUrl(id);
        return ResponseEntity.noContent().build();
    }
}