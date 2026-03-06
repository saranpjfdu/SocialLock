package com.SocialLock.SocialLock.follow;

import com.SocialLock.SocialLock.user.User;
import com.SocialLock.SocialLock.user.UserPrinciple;
import com.SocialLock.SocialLock.user.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
    public class FollowService {

        @Autowired
        private FollowRepo followRepo;

        @Autowired
        private UserRepo userRepo;

        public String followUser(Long userId){

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
            User currentUser = userPrinciple.getUser();

            User userToFollow = userRepo.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if(followRepo.existsByFollowerAndFollowing(currentUser,userToFollow)){
                return "Already following";
            }

            Follow follow = new Follow();
            follow.setFollower(currentUser);
            follow.setFollowing(userToFollow);
            follow.setCreatedAt(LocalDateTime.now());

            followRepo.save(follow);

            return "User followed successfully";
        }
        @Transactional

        public String unfollowUser(Long userId){

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
            User currentUser = userPrinciple.getUser();

            User userToUnfollow = userRepo.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            followRepo.deleteByFollowerAndFollowing(currentUser,userToUnfollow);

            return "User unfollowed";
        }

        public long getFollowersCount(Long userId){

            User user = userRepo.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            return followRepo.countByFollowing(user);
        }

        public long getFollowingCount(Long userId){

            User user = userRepo.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            return followRepo.countByFollower(user);
        }
        public List<String> getSuggestedUsers(){

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
            User currentUser = userPrinciple.getUser();

            List<User> users = userRepo.findSuggestedUsers(currentUser.getId());

            List<String> usernames = new ArrayList<>();

            for(User u : users){
                usernames.add(u.getUsername());
            }

            return usernames;
        }
    }
