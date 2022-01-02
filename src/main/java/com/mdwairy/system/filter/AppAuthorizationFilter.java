package com.mdwairy.system.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mdwairy.system.exception.AppErrorResponse;
import com.mdwairy.system.jwt.JWTService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static com.mdwairy.system.constant.JWTConstant.TOKEN_PREFIX;
import static java.lang.System.currentTimeMillis;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Slf4j
@RequiredArgsConstructor
public class AppAuthorizationFilter extends OncePerRequestFilter {

    private final JWTService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String servletPath = request.getServletPath();
        try {
            if (!servletPath.equals("/login")) {
                String authorizationHeader = request.getHeader(AUTHORIZATION);
                if (isCorrectAuthorizationHeader(authorizationHeader)) {
                    authorizeUser(authorizationHeader);
                }
            }
            filterChain.doFilter(request, response);
        } catch (RuntimeException e) {
            SecurityContextHolder.clearContext();
            response.setStatus(FORBIDDEN.value());
            response.setContentType(APPLICATION_JSON_VALUE);
            AppErrorResponse errorResponse = new AppErrorResponse(FORBIDDEN.value(), e.getMessage(), currentTimeMillis());
            new ObjectMapper().writeValue(response.getOutputStream(), errorResponse);
        }
    }


    private boolean isCorrectAuthorizationHeader(String authorizationHeader) {
        return authorizationHeader != null && authorizationHeader.startsWith(TOKEN_PREFIX);
    }

    private void authorizeUser(String authorizationHeader) {
        String token = jwtService.removeTokenBearerPrefix(authorizationHeader);
        UsernamePasswordAuthenticationToken authenticationToken = jwtService.getAuthentication(token);
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
    }
}
