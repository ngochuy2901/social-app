package be_facebook.service;


import be_facebook.model.User;
import be_facebook.repository.UserRepository;
import be_facebook.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<User> findByFullName(String fullName) {
        return userRepository.findByFullName(fullName);
    }
    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    public User updateUser(Long id, User updatedUser) {
        return userRepository.findById(id)
                .map(user -> {
                    user.setFullName(updatedUser.getFullName());
                    user.setPhoneNumber(updatedUser.getPhoneNumber());
                    user.setGender(updatedUser.getGender());
                    user.setDateOfBirth(updatedUser.getDateOfBirth());
                    user.setProfilePictureUrl(updatedUser.getProfilePictureUrl());
                    return userRepository.save(user);
                }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }


    public Optional<String> login(String username, String rawPassword) {
        return userRepository.findByUsername(username)
                .filter(user -> passwordEncoder.matches(rawPassword, user.getPassword()))
                .map(user -> {
//                    Map<String, Object> claims = new HashMap<>();
//                    claims.put("userId", user.getId());
//                    claims.put("username", user.getUsername());
//                    claims.put("fullname", user.getFullName());
//                    claims.put("email", user.getEmail());
//                    claims.put("phonenumber", user.getPhoneNumber());
//                    claims.put("birthday", user.getDateOfBirth().toString());
//                    claims.put("profilepictureurl", user.getProfilePictureUrl());
//                    System.out.println(jwtService.generateToken(claims));
                    return jwtService.generateToken(user.getUsername());
                });
    }

    public Optional<User> updateUserAvatar(String authHeader, String fileName) {
        // 1. Lấy token từ header
        String token = jwtService.extractTokenFromAuthHeader(authHeader);
        if (token == null || !jwtService.isTokenValid(token)) {
            return Optional.empty();
        }

        // 2. Lấy username từ token
        String username = jwtService.extractUsername(token);
        System.out.println("AuthHeader = " + authHeader);
        System.out.println("Extracted token = " + token);
        System.out.println("Username from token = " + username);

        // 3. Tìm user theo username
        return userRepository.findByUsername(username)
                .map(user -> {
                    // 4. Update avatar
                    user.setProfilePictureUrl(fileName);
                    // 5. Save DB
                    return userRepository.save(user);
                });
    }


    public Optional<User> loadUserProfile(String authHeader) {
        String token = jwtService.extractTokenFromAuthHeader(authHeader);
        if (token == null || !jwtService.isTokenValid(token)) {
            return Optional.empty();
        }
        String username = jwtService.extractUsername(token);
        return userRepository.findByUsername(username);
    }

}
