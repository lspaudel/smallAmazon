package com.example.smallAmazon.model;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "users" )
@Builder
@Data
public class Users {
    @Id
    private String id;

    private String firstName;
    private String lastName;
    private String  email;
    private String mobileNo;

    private String passwordHash;
    private Boolean emailVerified;
    private Boolean mobileVerified;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
