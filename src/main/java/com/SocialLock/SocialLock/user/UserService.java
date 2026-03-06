package com.SocialLock.SocialLock.user;

import com.SocialLock.SocialLock.auth.jwt.JwtService;
import com.SocialLock.SocialLock.dto.AuthResponse;
import com.SocialLock.SocialLock.dto.LoginRequest;
import com.SocialLock.SocialLock.dto.RegisterRequest;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class UserService {
@Autowired
private  UserRepo userRepo;
@Autowired
private AuthenticationManager authenticationManager;
@Autowired
    JwtService jwtService;
@Autowired
RefreshTokenService refreshTokenService;
@Autowired
private  PasswordEncoder passwordEncoder;
    public String register(RegisterRequest request){
        if(userRepo.existsByEmail(request.getEmail())){
            return "User Email Already Registered";
        }
        if (userRepo.existsByUsername(request.getUsername())){
            return "User Name Already Taken";
        }
        User user=new User();
        user.setAuthprovider(AuthProvider.LOCAL);
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userRepo.save(user);
        return "User Saved Succussfully";
    }
public AuthResponse validate(LoginRequest loginRequest){
        Authentication authenticate = authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(loginRequest.getEmail(),loginRequest.getPassword()));
        if(authenticate.isAuthenticated()){
            String accessToken = jwtService.getToken(loginRequest.getEmail());

            RefreshToken refreshToken =
                    refreshTokenService.createRefreshToken(loginRequest.getEmail());

            return new AuthResponse(accessToken, refreshToken.getToken());
        }
    throw new RuntimeException("Invalid credentials");
}
    public AuthResponse refreshToken(String refreshTokenRequest){

        RefreshToken refreshToken =
                refreshTokenService.verifyRefreshToken(refreshTokenRequest);

        String email = refreshToken.getUser().getEmail();

        String newAccessToken = jwtService.getToken(email);

        return new AuthResponse(newAccessToken, refreshToken.getToken());
    }

}
