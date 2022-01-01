package com.mdwairy.system.config;

import com.mdwairy.system.filter.AppAuthenticationEntryPoint;
import com.mdwairy.system.filter.AppAuthenticationFilter;
import com.mdwairy.system.filter.AppAuthorizationFilter;
import com.mdwairy.system.handler.AppAccessDeniedHandler;
import com.mdwairy.system.handler.AppAuthenticationFailureHandler;
import com.mdwairy.system.handler.AppAuthenticationSuccessHandler;
import com.mdwairy.system.jwt.JWTService;
import com.mdwairy.system.service.student.StudentService;
import com.mdwairy.system.user.UserSecurity;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.mdwairy.system.constant.SecurityConstants.PUBLIC_ENDPOINTS;
import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    private final JWTService jwtService;
    private final UserSecurity userSecurity;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.csrf().disable();
        http.headers().frameOptions().disable();
        http.authorizeRequests().antMatchers(PUBLIC_ENDPOINTS).permitAll();
        http.authorizeRequests().anyRequest().authenticated();
        http.exceptionHandling().accessDeniedHandler(accessDeniedHandler());
        http.exceptionHandling().authenticationEntryPoint(authenticationEntryPoint());
        http.addFilter(getAuthenticationFilter());
        http.addFilterBefore(getAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class);
        http.sessionManagement().sessionCreationPolicy(STATELESS);
    }

    @Bean
    public PasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    @Override
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Bean
    public AuthenticationFailureHandler authenticationFailureHandler() {
        return new AppAuthenticationFailureHandler();
    }

    @Bean
    public AuthenticationSuccessHandler authenticationSuccessHandler() {
        return new AppAuthenticationSuccessHandler(jwtService, userSecurity);
    }

    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return new AppAuthenticationEntryPoint();
    }

    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new AppAccessDeniedHandler();
    }

    private AppAuthenticationFilter getAuthenticationFilter() throws Exception {
        return new AppAuthenticationFilter(authenticationManagerBean(), authenticationSuccessHandler(), authenticationFailureHandler());
    }

    private AppAuthorizationFilter getAuthorizationFilter() {
        return new AppAuthorizationFilter(jwtService, userSecurity);
    }
}
