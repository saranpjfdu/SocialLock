package com.SocialLock.SocialLock.auth;


import com.SocialLock.SocialLock.dto.AuthResponse;
import com.SocialLock.SocialLock.dto.LoginRequest;
import com.SocialLock.SocialLock.dto.RefreshRequest;
import com.SocialLock.SocialLock.dto.RegisterRequest;
import com.SocialLock.SocialLock.user.UserService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping(value = "api/auth")
public class AuthController {
@Autowired
    private  UserService userService;
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request){
        return userService.validate(request);
    }
    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshRequest request){
        return userService.refreshToken(request.getRefreshToken());
    }
}