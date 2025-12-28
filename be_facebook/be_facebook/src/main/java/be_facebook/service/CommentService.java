package be_facebook.service;


import be_facebook.model.Comment;
import be_facebook.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;

    public List<Comment> getCommentsByPostId(Long postId) {
        return commentRepository.getCommentsByPostId(postId);
    }

    public Comment addNewComment(Comment newComment) {
        return commentRepository.save(newComment);
    }
}
