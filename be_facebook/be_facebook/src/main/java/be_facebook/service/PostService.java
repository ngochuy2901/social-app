package be_facebook.service;


import be_facebook.model.Post;
import be_facebook.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.dialect.unique.CreateTableUniqueDelegate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }
    public Optional<Post> getPostById(Long id) {
        return postRepository.findById(id);
    }
    public List<Post> getPostByUserId(Long userId) {
        return postRepository.findByUserId(userId);
    }
    public Post savePost(Post post) {
        return postRepository.save(post);
    }
    public Post updatePost(Long id, Post updatedPost) {
        return postRepository.findById(id).map(post -> {
            // Cập nhật nội dung
            post.setContent(updatedPost.getContent());

            // Cập nhật media
            post.setMediaUrls(updatedPost.getMediaUrls());

            // Cập nhật loại bài đăng
            post.setPostType(updatedPost.getPostType());

            // Cập nhật quyền riêng tư
            post.setPrivacy(updatedPost.getPrivacy());

            // updatedAt sẽ tự động cập nhật nếu dùng @PreUpdate trong entity
            return postRepository.save(post);
        }).orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    }

    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }


}
