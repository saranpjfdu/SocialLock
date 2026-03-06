package com.SocialLock.SocialLock.user;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {

      Optional<User> findByEmail(String email);

    Optional<User> findByUsername(String username);
    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
    @Query("""
SELECT u
FROM User u
WHERE u.id != :currentUserId
AND u.id NOT IN (
    SELECT f.following.id
    FROM Follow f
    WHERE f.follower.id = :currentUserId
)
""")
    List<User> findSuggestedUsers(Long currentUserId);
}
