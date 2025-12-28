package be_facebook.controller;


import be_facebook.model.Friend;
import be_facebook.service.FriendService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relation")
@RequiredArgsConstructor
public class FriendController {

    private final FriendService friendService;

    @PostMapping("/addfriend")
    public ResponseEntity<Friend> addFriend(@RequestBody Friend friend) {
        return ResponseEntity.ok(friendService.addFriend(friend));
    }
}
