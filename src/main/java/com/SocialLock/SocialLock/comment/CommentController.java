package com.SocialLock.SocialLock.comment;

import com.SocialLock.SocialLock.dto.CommentRequest;
import com.SocialLock.SocialLock.dto.CommentResponse;
import com.SocialLock.SocialLock.dto.PageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api")
public class CommentController {
    @Autowired
    private CommentService commentService;

    // Add comment
    @PostMapping("/posts/{postId}/comments")
    public String addComment(
            @PathVariable Long postId,
            @RequestBody CommentRequest request){

        return commentService.addComment(postId,request);
    }

    // Get comments with pagination
    @GetMapping("/posts/{postId}/comments")
    public PageResponse<CommentResponse> getComments(
            @PathVariable Long postId,
            @RequestParam int page,
            @RequestParam int size){

        return commentService.getComments(postId,page,size);
    }// Delete comment
    @DeleteMapping("/comments/{commentId}")
    public String deleteComment(@PathVariable Long commentId){

        return commentService.deleteComment(commentId);
    }
}