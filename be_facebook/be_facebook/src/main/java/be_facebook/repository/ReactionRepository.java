package be_facebook.repository;

import be_facebook.model.Reaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReactionRepository extends JpaRepository<Reaction, Long> {
    long countByPostId(Long postId);
    void deleteByUserIdAndPostId(Long userId, Long postId);
    Optional<Reaction> findByUserIdAndPostId(Long userId, Long postId);
}
