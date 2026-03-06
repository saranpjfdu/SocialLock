package com.SocialLock.SocialLock.follow;

import com.SocialLock.SocialLock.user.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FollowRepo extends JpaRepository<Follow,Long> {
    boolean existsByFollowerAndFollowing(User follower, User following);

    long countByFollowing(User following);   // followers count

    long countByFollower(User follower);     // following count

    List<Follow> findByFollower(User follower);

    void deleteByFollowerAndFollowing(User follower, User following);

}
