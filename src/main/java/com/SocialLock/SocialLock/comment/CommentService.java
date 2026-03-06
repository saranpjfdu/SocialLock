package com.SocialLock.SocialLock.comment;

import com.SocialLock.SocialLock.dto.CommentRequest;
import com.SocialLock.SocialLock.dto.CommentResponse;
import com.SocialLock.SocialLock.dto.PageResponse;
import com.SocialLock.SocialLock.post.Post;
import com.SocialLock.SocialLock.post.PostRepo;
import com.SocialLock.SocialLock.user.User;
import com.SocialLock.SocialLock.user.UserPrinciple;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CommentService {

    @Autowired
    private PostRepo postRepo;

    @Autowired
    private CommentRepo commentRepo;

    @Autowired
    private CommentLikeRepo commentLikeRepo;

    public PageResponse<CommentResponse> getComments(Long postId, int page, int size){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
        User currentUser = userPrinciple.getUser();

        Pageable pageable = PageRequest.of(page, size);

        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Page<Comment> commentPage = commentRepo.findByPost(post, pageable);

        List<CommentResponse> responseList = new ArrayList<>();

        for(Comment comment : commentPage.getContent()){

            CommentResponse dto = new CommentResponse();

            dto.setId(comment.getId());
            dto.setContent(comment.getContent());
            dto.setUsername(comment.getUser().getUsername());
            dto.setCreatedAt(comment.getCreatedAt());

            dto.setLikeCount(
                    commentLikeRepo.countByComment(comment)
            );

            dto.setLikedByCurrentUser(
                    commentLikeRepo.existsByUserAndComment(currentUser, comment)
            );

            responseList.add(dto);
        }

        PageResponse<CommentResponse> response = new PageResponse<>();

        response.setContent(responseList);
        response.setPage(commentPage.getNumber());
        response.setSize(commentPage.getSize());
        response.setTotalElements(commentPage.getTotalElements());
        response.setTotalPages(commentPage.getTotalPages());

        return response;
    }

    public String deleteComment(Long commentId){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
        User currentUser = userPrinciple.getUser();

        Comment comment = commentRepo.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Comment not found"));

        if((comment.getUser().getId())!=(currentUser.getId())){
            throw new RuntimeException("You are not allowed to delete this comment");
        }

        commentRepo.delete(comment);

        return "Comment deleted successfully";
    }
    public String addComment(Long postId, CommentRequest request){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
        User currentUser = userPrinciple.getUser();

        Post post = postRepo.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = new Comment();

        comment.setContent(request.getContent());
        comment.setUser(currentUser);
        comment.setPost(post);
        comment.setCreatedAt(LocalDateTime.now());

        commentRepo.save(comment);

        return "Comment added successfully";
    }
}