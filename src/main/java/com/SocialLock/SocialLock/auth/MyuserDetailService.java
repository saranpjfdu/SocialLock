package com.SocialLock.SocialLock.auth;

import com.SocialLock.SocialLock.user.User;
import com.SocialLock.SocialLock.user.UserPrinciple;
import com.SocialLock.SocialLock.user.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MyuserDetailService implements UserDetailsService {
    @Autowired
    UserRepo userRepo;
    @Override
    public UserDetails loadUserByUsername(String email)  {
        Optional<User> user =userRepo.findByEmail(email);
        if(user.isEmpty()){
            throw new UsernameNotFoundException("User Not Found with email-->"+email);
        }
        return new UserPrinciple(user.get());


    }
}
