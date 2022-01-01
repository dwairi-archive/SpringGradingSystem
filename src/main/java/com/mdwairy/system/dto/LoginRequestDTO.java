package com.mdwairy.system.dto;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String number = "";
    private String password = "";
}
