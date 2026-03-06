package com.SocialLock.SocialLock.dto;

import org.springframework.stereotype.Component;


public class LoginRequest {
    private   String email;
    private  String password;

    public String getEmail() {
        return email;
    }
    public LoginRequest(){

    }

    public void setEmail(String emial) {
        this.email = emial;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
