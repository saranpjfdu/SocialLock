package com.SocialLock.SocialLock.comment;

import com.SocialLock.SocialLock.user.User;
import com.SocialLock.SocialLock.user.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
@Service
public class CommentLikeService {
    @Autowired
    private CommentLikeRepo commentLikeRepo;
    @Autowired
    private CommentRepo commentRepo;
    public String likeComment(Long commentId){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();

        User currentUser = userPrinciple.getUser();

        Comment comment = commentRepo.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if(commentLikeRepo.existsByUserAndComment(currentUser, comment)){
            return "Already liked";
        }

        CommentLike like = new CommentLike();
        like.setUser(currentUser);
        like.setComment(comment);
        like.setCreatedAt(LocalDateTime.now());

        commentLikeRepo.save(like);

        return "Comment liked";
    }
}