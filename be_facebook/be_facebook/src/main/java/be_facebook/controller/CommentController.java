package be_facebook.controller;


import be_facebook.model.Comment;
import be_facebook.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comment")
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/addcomment")
    public ResponseEntity<Comment> addComment(@RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.addNewComment(comment));
    }

    //lấy danh sách comment của bài post
    @GetMapping("/{id}")
    public List<Comment> getCommentsByPostId(@PathVariable Long id) {
        return commentService.getCommentsByPostId(id);
    }
}
