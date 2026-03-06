package com.SocialLock.SocialLock.post;

import com.SocialLock.SocialLock.dto.PageResponse;
import com.SocialLock.SocialLock.dto.PostRequest;
import com.SocialLock.SocialLock.dto.PostResponse;
import com.SocialLock.SocialLock.user.UserPrinciple;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/post")
@Tag(name = "Post APIs", description = "Operations related to posts")
public class PostController {
    @Autowired
    private PostService postService;

    @PostMapping("/create")
    public String createPost(@RequestBody PostRequest postRequest){
        return postService.createPost(postRequest);
    }
    @GetMapping("/getAllPost")
    public PageResponse<PostResponse> getAll(@RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "5") int size){
        return postService.findAll(page,size);
    }
    @GetMapping("/user/{id}")
    public PageResponse<PostResponse> getPostsByUser(@PathVariable Long id, @RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "5") int size){
        return postService.findByID(id,page,size);
    }
    @GetMapping("/me")
    public PageResponse<PostResponse> getMyPost(@RequestParam(defaultValue = "0") int page,
                                        @RequestParam(defaultValue = "5") int size){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            UserPrinciple userPrinciple =
                    (UserPrinciple) authentication.getPrincipal();

            Long userId = userPrinciple.getUser().getId();

            return postService.findByID(userId,page,size);
    }
    @GetMapping("/feed")
    public PageResponse<PostResponse> getFeed(
            @RequestParam int page,
            @RequestParam int size){

        return postService.getFeed(page,size);
    }
}
