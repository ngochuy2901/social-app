package be_facebook.service;


import be_facebook.model.User;
import be_facebook.repository.UserRepository;
import be_facebook.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
                    Map<String, Object> claims = new HashMap<>();
                    claims.put("userId", user.getId());
                    claims.put("username", user.getUsername());
                    claims.put("fullname", user.getFullName());
                    claims.put("email", user.getEmail());
                    claims.put("phonenumber", user.getPhoneNumber());
                    claims.put("birthday", user.getDateOfBirth().toString());
                    claims.put("profilepictureurl", user.getProfilePictureUrl());
                    System.out.println(jwtService.generateToken(claims));
                    return jwtService.generateToken(claims);
                });
    }

}
