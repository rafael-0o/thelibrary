package com.test.rafael.thelibrary.config;

import com.test.rafael.thelibrary.Entity.User;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TokenService {
    @Value("${spring.thelibrary.security.secret:defaultSecretKeyForDevOnly}")
    private String secret;

    public String generateToken(User user) {
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withSubject(user.getEmail())
                .withClaim("userid", user.getId())
                .withClaim("name", user.getUsername())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .withIssuedAt(Instant.now())
                .withIssuer("thelibrary")
                .sign(algorithm);
    }

    public Optional<JWTUserData> verifyUserToken(String token){
        try{
            Algorithm algorithm = Algorithm.HMAC256(secret);
            DecodeJWT decodeJWT = JWT.require(algorithm).build().verify(token);
            return Optional.of(JWTUserData.builder().id(decodeJWT.getClaim("UserId").asLong())
            .username(decodeJWT.getClaim("name").asString())
            .email(decodeJWT.getSubject())
            .build());
        } catch(JWTVerificationExeption ex){
            return Optional.empty();
        }
    }
}

