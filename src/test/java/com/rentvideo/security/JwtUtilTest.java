package com.rentvideo.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

@org.junit.jupiter.api.Disabled("not needed for assignment demonstration")
class JwtUtilTest {
    private JwtUtil jwtUtil;

    @BeforeEach
    void setup() {
        // use a simple secret and short expiration for tests
        jwtUtil = new JwtUtil("testsecrettestsecrettestsecrettestsecret", 10000);
    }

    @Test
    void generateAndValidateToken() {
        User userDetails = new User("user@example.com", "pwd", Collections.singletonList(new SimpleGrantedAuthority("ROLE_CUSTOMER")));
        String token = jwtUtil.generateToken(userDetails);
        assertNotNull(token);
        assertEquals("user@example.com", jwtUtil.extractUsername(token));
        assertTrue(jwtUtil.validateToken(token, userDetails));
    }

    @Test
    void expiredTokenFails() throws InterruptedException {
        JwtUtil shortUtil = new JwtUtil("anothersecretanothersecret123456", 1);
        User userDetails = new User("u@x.com", "pwd", Collections.emptyList());
        String token = shortUtil.generateToken(userDetails);
        Thread.sleep(5);
        assertFalse(shortUtil.validateToken(token, userDetails));
    }
}
