package com.SocialLock.SocialLock.post;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PostRepo extends JpaRepository<Post,Long> {
    public Page<Post> findByUserId(Long id, Pageable pageable);
    @Query("""
SELECT p
FROM Post p
WHERE p.user.id IN :userIds
ORDER BY p.createdAt DESC
""")
    Page<Post> findFeedPosts(List<Long> userIds, Pageable pageable);
}
