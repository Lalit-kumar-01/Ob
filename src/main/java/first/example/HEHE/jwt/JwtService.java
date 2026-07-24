package first.example.HEHE.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
     @Value("${jwt.secret}")
    private String secret;


    private SecretKey getSignInKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    public String generateToken(String username){

           return Jwts.builder()
                   .subject(username)
                   .issuedAt(new Date())
                   .expiration(new Date(System.currentTimeMillis()+1000*60*30)) // 1sec =1000ms so 1 min is 60000ms and 30 min is 6000*30
                   .signWith(getSignInKey())
                   .compact();

    }
}
