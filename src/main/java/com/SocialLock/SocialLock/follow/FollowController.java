package com.SocialLock.SocialLock.follow;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class FollowController {
    @Autowired
    private FollowService followService;
    @PostMapping("/{userId}/follow")
    public String followUser(@PathVariable Long userId){
        return followService.followUser(userId);
    }
    @DeleteMapping("/{userId}/follow")
    public String unfollowUser(@PathVariable Long userId){
        return followService.unfollowUser(userId);
    }

    @GetMapping("/{userId}/followers/count")
    public long getFollowersCount(@PathVariable Long userId){
        return followService.getFollowersCount(userId);
    }

    @GetMapping("/{userId}/following/count")
    public long getFollowingCount(@PathVariable Long userId){
        return followService.getFollowingCount(userId);
    }
    @GetMapping("/suggested")
    public List<String> suggestedUsers(){
        return followService.getSuggestedUsers();
    }
}
