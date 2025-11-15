package com.example.smallAmazon.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserRequestDto {
    private String firstName;
    private String lastName;
    private String  email;
    private String mobileNo;

    private String passwordHash;
    private Boolean emailVerified;
    private Boolean mobileVerified;

    private String id;

}
