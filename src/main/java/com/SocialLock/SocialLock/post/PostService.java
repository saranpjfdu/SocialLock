package com.SocialLock.SocialLock.post;

import com.SocialLock.SocialLock.dto.PageResponse;
import com.SocialLock.SocialLock.dto.PostRequest;
import com.SocialLock.SocialLock.dto.PostResponse;
import com.SocialLock.SocialLock.follow.Follow;
import com.SocialLock.SocialLock.follow.FollowRepo;
import com.SocialLock.SocialLock.like.LikeRepo;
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
import java.util.*;
@Service
public class PostService {
    @Autowired
    private PostRepo postRepo;
    @Autowired
    private LikeRepo likeRepo;
    public String createPost(PostRequest postRequest){

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if(!authentication.isAuthenticated()){
            return "Not Logged In";
        }

        UserPrinciple userPrinciple = (UserPrinciple) authentication.getPrincipal();
        User user = userPrinciple.getUser();

        Post post = new Post();

        post.setUser(user);
        post.setCreatedAt(LocalDateTime.now());
        post.setUpdatedAt(LocalDateTime.now());
        post.setContent(postRequest.getContent());
        post.setImageUrl(postRequest.getImageUrl());

        postRepo.save(post);

        return "Posted Successfully";
    }

    public PageResponse<PostResponse> findAll(int page, int size){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
        User currentUser = userPrinciple.getUser();

        Pageable pageable = PageRequest.of(page,size);

        Page<Post> postPage = postRepo.findAll(pageable);

        List<Post> posts = postPage.getContent();

        List<Long> postIds = posts.stream()
                .map(Post::getId)
                .toList();

        // ---------- Like Counts ----------
        Map<Long,Long> likeCountMap = new HashMap<>();

        for(Object[] row : likeRepo.countLikesByPostIds(postIds)){
            likeCountMap.put((Long) row[0], (Long) row[1]);
        }

        // ---------- Posts Liked By Current User ----------
        List<Long> likedPostIds =
                likeRepo.findLikedPostIds(currentUser.getId(), postIds);

        // ---------- Build Response ----------
        List<PostResponse> responseList = new ArrayList<>();

        for(Post post : posts){

            PostResponse dto = new PostResponse();

            dto.setId(post.getId());
            dto.setContent(post.getContent());
            dto.setImageUrl(post.getImageUrl());
            dto.setUsername(post.getUser().getUsername());

            dto.setLikeCount(
                    likeCountMap.getOrDefault(post.getId(),0L)
            );

            dto.setLikedByCurrentUser(
                    likedPostIds.contains(post.getId())
            );

            responseList.add(dto);
        }

        PageResponse<PostResponse> response = new PageResponse<>();

        response.setContent(responseList);
        response.setPage(postPage.getNumber());
        response.setSize(postPage.getSize());
        response.setTotalElements(postPage.getTotalElements());
        response.setTotalPages(postPage.getTotalPages());

        return response;
    }

    public PageResponse<PostResponse> findByID(Long id,int page,int size){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();
        User currentUser = userPrinciple.getUser();
        Pageable pageable = PageRequest.of(page,size);
        Page<Post> postPage = postRepo.findByUserId(id,pageable);
        List<Post> posts = postPage.getContent();
        List<Long> postIds = posts.stream()
                .map(Post::getId)
                .toList();
        Map<Long,Long> likeCountMap = new HashMap<>();

        for(Object[] row : likeRepo.countLikesByPostIds(postIds)){
            likeCountMap.put((Long) row[0], (Long) row[1]);
        }
        List<Long> likedPostIds =
                likeRepo.findLikedPostIds(currentUser.getId(), postIds);

        List<PostResponse> responseList = new ArrayList<>();

        for(Post post : posts){

            PostResponse dto = new PostResponse();

            dto.setId(post.getId());
            dto.setContent(post.getContent());
            dto.setImageUrl(post.getImageUrl());
            dto.setUsername(post.getUser().getUsername());

            dto.setLikeCount(
                    likeCountMap.getOrDefault(post.getId(),0L)
            );

            dto.setLikedByCurrentUser(
                    likedPostIds.contains(post.getId())
            );

            responseList.add(dto);
        }
        PageResponse<PostResponse> response = new PageResponse<>();
        response.setContent(responseList);
        response.setPage(postPage.getNumber());
        response.setSize(postPage.getSize());
        response.setTotalElements(postPage.getTotalElements());
        response.setTotalPages(postPage.getTotalPages());
        return response;
    }
    @Autowired
    private FollowRepo followRepo;

    public PageResponse<PostResponse> getFeed(int page, int size){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrinciple userPrinciple = (UserPrinciple) auth.getPrincipal();

        User currentUser = userPrinciple.getUser();

        // Get users current user follows
        List<Follow> follows = followRepo.findByFollower(currentUser);

        List<Long> userIds = new ArrayList<>();

        for(Follow follow : follows){
            userIds.add(follow.getFollowing().getId());
        }

        // include current user's posts
        userIds.add(currentUser.getId());

        Pageable pageable = PageRequest.of(page, size);

        Page<Post> postPage = postRepo.findFeedPosts(userIds, pageable);

        List<PostResponse> responseList = new ArrayList<>();

        for(Post post : postPage.getContent()){

            PostResponse dto = new PostResponse();

            dto.setId(post.getId());
            dto.setContent(post.getContent());
            dto.setImageUrl(post.getImageUrl());
            dto.setUsername(post.getUser().getUsername());

            dto.setLikeCount(likeRepo.countByPost(post));

            dto.setLikedByCurrentUser(
                    likeRepo.existsByUserAndPost(currentUser, post)
            );

            responseList.add(dto);
        }

        PageResponse<PostResponse> response = new PageResponse<>();

        response.setContent(responseList);
        response.setPage(postPage.getNumber());
        response.setSize(postPage.getSize());
        response.setTotalElements(postPage.getTotalElements());
        response.setTotalPages(postPage.getTotalPages());

        return response;
    }
}