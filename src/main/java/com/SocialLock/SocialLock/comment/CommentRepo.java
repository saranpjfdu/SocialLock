package com.SocialLock.SocialLock.comment;

import com.SocialLock.SocialLock.post.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepo extends JpaRepository<Comment,Long> {
    Page<Comment> findByPost(Post post, Pageable pageable);

    long countByPost(Post post);
    @Query("""
SELECT c.post.id, COUNT(c)
FROM Comment c
WHERE c.post.id IN :postIds
GROUP BY c.post.id
""")
    List<Object[]> countCommentsByPostIds(List<Long> postIds);
}
