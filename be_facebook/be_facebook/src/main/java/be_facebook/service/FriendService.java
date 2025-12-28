package be_facebook.service;

import be_facebook.model.Friend;
import be_facebook.repository.FriendRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FriendService {
    private final FriendRepository friendRepository;

    public Optional<Friend> findByUserId(Long userId) {
        return friendRepository.findByUserId(userId);
    }

    public Friend addFriend(Friend friend) {
        return friendRepository.save(friend);
    }
}
