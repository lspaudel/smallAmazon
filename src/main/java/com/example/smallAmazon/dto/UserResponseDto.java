package com.example.smallAmazon.dto;

import com.example.smallAmazon.model.Users;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponseDto {
    private String firstName;
    private String lastName;
    private String  email;
    private String mobileNo;

    private String passwordHash;
    private Boolean emailVerified;
    private Boolean mobileVerified;

    private String id;

    public UserResponseDto(Users users){
        this.firstName = users.getFirstName();
        this.lastName = users.getLastName();
        this.email = users.getEmail();
        this.passwordHash = users.getPasswordHash();
        this.emailVerified = users.getEmailVerified();
        this.mobileVerified = users.getMobileVerified();
        this.id = users.getId();

    };

}

