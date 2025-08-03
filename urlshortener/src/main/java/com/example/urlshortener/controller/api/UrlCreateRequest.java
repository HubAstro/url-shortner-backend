package com.example.urlshortener.controller.api;
public class UrlCreateRequest {
    private String title;
    private String originalUrl;
    
    public String getTitle() {
    	return title;
    }
    
    public void setTitle(String title) {
    	this.title = title;
    }
    
    public String getOriginalUrl() {
    	return originalUrl;
    }
    
    public void setOriginalUrl(String originalUrl) {
    	this.originalUrl = originalUrl;
    }
}