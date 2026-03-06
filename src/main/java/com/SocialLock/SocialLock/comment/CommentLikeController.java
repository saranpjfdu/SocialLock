package com.SocialLock.SocialLock.comment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/comments")
public class CommentLikeController {
    @Autowired
    private CommentLikeService commentLikeService;
    @PostMapping("/{commentId}/like")
    public String likeComment(@PathVariable Long commentId){
        return commentLikeService.likeComment(commentId);
    }
}