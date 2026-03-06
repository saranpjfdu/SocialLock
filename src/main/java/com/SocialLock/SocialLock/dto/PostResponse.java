package com.SocialLock.SocialLock.dto;
public class PostResponse {

    private Long id;
    private String content;
    private String imageUrl;
    private String username;

    private long likeCount;
    private boolean likedByCurrentUser;

    private long commentCount;   // NEW

    public PostResponse(){}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getLikeCount() {
        return likeCount;
    }

    public void setLikeCount(long likeCount) {
        this.likeCount = likeCount;
    }

    public boolean isLikedByCurrentUser() {
        return likedByCurrentUser;
    }

    public void setLikedByCurrentUser(boolean likedByCurrentUser) {
        this.likedByCurrentUser = likedByCurrentUser;
    }

    public long getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(long commentCount) {
        this.commentCount = commentCount;
    }

    public PostResponse(Long id, String content, String imageUrl,
                        String username, long likeCount,
                        boolean likedByCurrentUser, long commentCount) {

        this.id = id;
        this.content = content;
        this.imageUrl = imageUrl;
        this.username = username;
        this.likeCount = likeCount;
        this.likedByCurrentUser = likedByCurrentUser;
        this.commentCount = commentCount;
    }


}