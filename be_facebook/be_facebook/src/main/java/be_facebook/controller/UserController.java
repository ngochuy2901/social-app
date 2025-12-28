package be_facebook.controller;


import be_facebook.dto.AuthResponse;
import be_facebook.dto.LoginRequest;
import be_facebook.model.User;
import be_facebook.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        return userService.login(loginRequest.getUsername(), loginRequest.getPassword()).<ResponseEntity<?>>map(token -> ResponseEntity.ok(new AuthResponse(token))).orElse(ResponseEntity.status(401).body("Invalid username or password"));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("find_by_full_name")
    public ResponseEntity<List<User>> findByFullName(@RequestParam String fullName) {
        List<User> users = userService.findByFullName(fullName);
        return ResponseEntity.ok(users);
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return userService.getUserById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.registerUser(user));
    }

    @PutMapping("{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        return ResponseEntity.ok(userService.updateUser(id, updatedUser));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("upload_avatar")
    public ResponseEntity<?> uploadAvatar(@RequestParam("avatar") MultipartFile file, @RequestHeader("Authorization") String authHeader) throws IOException {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }

        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Paths.get("uploads", filename);

        Files.createDirectories(path.getParent());
        Files.write(path, file.getBytes());

        return userService.updateUserAvatar(authHeader, filename).map(user -> ResponseEntity.ok(Map.of("message", "Upload avatar success", "avatar", user.getProfilePictureUrl()))).orElse(ResponseEntity.status(401).body(Map.of("Error", "Invalid token")));
    }

    @GetMapping("load_user_profile")
    public ResponseEntity<User> loadUserProfile(@RequestHeader("Authorization") String authHeader) {
        return userService.loadUserProfile(authHeader).map(ResponseEntity::ok).orElse(ResponseEntity.status(401).build());
//        return userService.loadUserProfile(authHeader)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.status(401).build());
    }
}
