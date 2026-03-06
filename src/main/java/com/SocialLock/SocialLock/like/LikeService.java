package com.SocialLock.SocialLock.like;

import com.SocialLock.SocialLock.post.Post;
import com.SocialLock.SocialLock.post.PostRepo;
import com.SocialLock.SocialLock.user.User;
import com.SocialLock.SocialLock.user.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LikeService {

    @Autowired
    private LikeRepo likeRepo;

    @Autowired
    private PostRepo postRepo;

    public String likePost(Long postId){

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        UserPrinciple userPrinciple =
                (UserPrinciple) auth.getPrincipal();

        User user = userPrinciple.getUser();

        Post post = postRepo.findById(postId)
                .orElseThrow();

        if(likeRepo.findByUserAndPost(user,post).isPresent()){
            return "Already liked";
        }

        Like like = new Like();
        like.setUser(user);
        like.setPost(post);
        like.setCreatedAt(LocalDateTime.now());

        likeRepo.save(like);

        return "Post liked";
    }
}
