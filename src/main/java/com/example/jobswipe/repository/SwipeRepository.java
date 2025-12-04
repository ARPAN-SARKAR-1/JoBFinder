package com.example.jobswipe.repository;

import com.example.jobswipe.model.Swipe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SwipeRepository extends JpaRepository<Swipe, Long> {
    Optional<Swipe> findBySwiperIdAndTargetIdAndTargetType(Long swiperId, Long targetId, String targetType);
}
