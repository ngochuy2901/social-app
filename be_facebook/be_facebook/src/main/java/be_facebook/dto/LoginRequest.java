package be_facebook.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
