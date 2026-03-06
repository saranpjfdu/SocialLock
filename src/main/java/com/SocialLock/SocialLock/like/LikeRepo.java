package com.SocialLock.SocialLock.like;

import com.SocialLock.SocialLock.post.Post;
import com.SocialLock.SocialLock.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface LikeRepo extends JpaRepository<Like,Long> {

    Optional<Like> findByUserAndPost(User user, Post post);

    long countByPost(Post post);
    boolean existsByUserAndPost(User user,Post post);
    @Query("""
SELECT l.post.id, COUNT(l)
FROM Like l
WHERE l.post.id IN :postIds
GROUP BY l.post.id
""")
    List<Object[]> countLikesByPostIds(List<Long> postIds);

    @Query("""
SELECT l.post.id
FROM Like l
WHERE l.user.id = :userId AND l.post.id IN :postIds
""")
    List<Long> findLikedPostIds(Long userId, List<Long> postIds);

}