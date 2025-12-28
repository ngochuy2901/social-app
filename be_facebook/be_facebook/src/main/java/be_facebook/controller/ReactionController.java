package be_facebook.controller;


import be_facebook.model.Reaction;
import be_facebook.repository.ReactionRepository;
import be_facebook.service.ReactionService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/reaction")
public class ReactionController {
    private final ReactionService reactionService;

    // Thêm reaction mới
    @PostMapping
    public ResponseEntity<Reaction> saveReaction(@RequestBody Reaction reaction) {
        Reaction savedReaction = reactionService.saveReaction(reaction);
        return ResponseEntity.ok(savedReaction);
    }
    // Bỏ reaction (Unlike)
    @DeleteMapping("/{userId}/{postId}")
    public ResponseEntity<Void> deleteReaction(
            @PathVariable Long userId,
            @PathVariable Long postId) {
        reactionService.deleteReactionByUserIdAndPostId(userId, postId);
        return ResponseEntity.noContent().build();
    }



    // Đếm số reaction theo postId
    @GetMapping("/countbypostid/{postId}")
    public Map<String, Long> countReactionsByPostId(@PathVariable Long postId) {
        long numberOfReactions = reactionService.countReactionsByPostId(postId);
        return Map.of("numberOfReactions", numberOfReactions);
    }

    // Lấy reaction của 1 user với 1 post
    @GetMapping("/{userId}/{postId}")
    public ResponseEntity<Reaction> getReactionByUserAndPost(
            @PathVariable Long userId,
            @PathVariable Long postId) {
        Optional<Reaction> reaction = reactionService.getReactionByUserIdAndPostId(userId, postId);
        return reaction.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }



    // Đổi reaction (LIKE -> LOVE, LOVE -> HAHA, …)
    @PutMapping("/{userId}/{postId}")
    public ResponseEntity<Reaction> updateReaction(
            @PathVariable Long userId,
            @PathVariable Long postId,
            @RequestBody Reaction.ReactionType newType) {

        Optional<Reaction> optionalReaction = reactionService.getReactionByUserIdAndPostId(userId, postId);
        if (optionalReaction.isPresent()) {
            Reaction reaction = optionalReaction.get();
            reaction.setType(newType);
            Reaction updated = reactionService.saveReaction(reaction);
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
