package be_facebook.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "posts")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


//    @JoinColumn(name = "user_id", nullable = false)
    private Long userId;

    // Nội dung chữ
    @Column(columnDefinition = "TEXT")
    private String content;

    // List media (ảnh/video), lưu dưới dạng JSON string
    @ElementCollection
    @CollectionTable(name = "post_media", joinColumns = @JoinColumn(name = "post_id"))
    @Column(name = "media_url")
    private List<String> mediaUrls;

    // Loại bài đăng: TEXT, IMAGE, VIDEO
    @Enumerated(EnumType.STRING)
    private PostType postType;

    // Quyền riêng tư: PUBLIC, FRIENDS, ONLY_ME
    @Enumerated(EnumType.STRING)
    private Privacy privacy;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Enum định nghĩa loại bài đăng
    public enum PostType {
        TEXT,
        IMAGE,
        VIDEO
    }

    // Enum quyền riêng tư
    public enum Privacy {
        PUBLIC,
        FRIENDS,
        ONLY_ME
    }
}
