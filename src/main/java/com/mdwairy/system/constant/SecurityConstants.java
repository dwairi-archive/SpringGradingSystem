package com.mdwairy.system.constant;

public class SecurityConstants {
    public static final String[] PUBLIC_ENDPOINTS = {"/login"};
    public static final String USER_ENDPOINTS_SPEL_ACCESS = "@userSecurity.checkOwnership(#username) or @userSecurity.isSafeHttpRequest()";
}
