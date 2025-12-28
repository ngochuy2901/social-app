package be_facebook.service;


import be_facebook.model.Reaction;
import be_facebook.repository.ReactionRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ReactionService {
    private final ReactionRepository reactionRepository;

    public Reaction saveReaction(Reaction reaction) {
        return reactionRepository.save(reaction);
    }

    public void deleteReaction(Long id) {
        reactionRepository.deleteById(id);
    }
    @Transactional
    public void deleteReactionByUserIdAndPostId(Long userId, Long postId) {
        reactionRepository.deleteByUserIdAndPostId(userId, postId);
    }

    public Optional<Reaction> getReactionByUserIdAndPostId(Long userId, Long postId) {
        return reactionRepository.findByUserIdAndPostId(userId, postId);
    }

    public long countReactionsByPostId(Long postId) {
        return reactionRepository.countByPostId(postId);
    }
}