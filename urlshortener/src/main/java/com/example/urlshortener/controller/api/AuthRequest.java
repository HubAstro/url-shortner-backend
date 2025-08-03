package com.example.urlshortener.controller.api;
public class AuthRequest {
    private String username;
    private String password;
    
    public void setUsername(String username) {
    	this.username = username;
    }
    
    public String getUsername() {
    	return username;
    }
    
    public void setPassword() {
    	this.password = password;
    }
    
    public String getPassword() {
    	return password;
    }
}