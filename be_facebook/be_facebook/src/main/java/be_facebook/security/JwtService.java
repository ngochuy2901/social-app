package be_facebook.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {
    private static final long EXPIRATION_TIME = 86400000; // 1 ngày
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);


    public String generateToken(Map<String, Object> claims) {
        return Jwts.builder()
                .setClaims(claims) // payload
                .setIssuedAt(new Date()) // thời điểm tạo token
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // hết hạn
                .signWith(key) // ký token
                .compact(); // trả về chuỗi
    }

    public String extractUsername(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}
