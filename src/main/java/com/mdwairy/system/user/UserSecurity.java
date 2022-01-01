package com.mdwairy.system.user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserSecurity {

    private final HttpServletRequest httpServletRequest;
    private final RedisTemplate<String, String> redisTemplate;
    public static final String USERS_SET_NAME = "users";

    public boolean isSafeHttpRequest() {
        log.info(httpServletRequest.getMethod());
        log.info("IS USER IN ROLE_USER: {}", httpServletRequest.isUserInRole("ROLE_USER"));
        return httpServletRequest.getMethod().equals("GET");
    }

    @Transactional
    public UserPrincipal getUserPrinciple() {
        return (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    public void addUserToBlacklist(String username) {
        redisTemplate.opsForSet().add(USERS_SET_NAME, username);
    }

    public void removeUserFromBlacklist(String username) {
        redisTemplate.opsForSet().remove(USERS_SET_NAME, username);
    }

    public boolean isUserBlacklisted(String username) {
        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember(USERS_SET_NAME, username));
    }
}
