package com.example.smallAmazon.service;


import com.example.smallAmazon.dto.UserRequestDto;
import com.example.smallAmazon.dto.UserResponseDto;
import com.example.smallAmazon.dto.UserResponseProjection;
import com.example.smallAmazon.model.Users;

import java.util.List;

public interface TestService {
     String addUser(UserRequestDto userRequestDto);
     String updateUser(UserRequestDto userRequestDto);
     UserResponseProjection getById(String id);
     String deleteById(String id);

     List<UserResponseDto> getAll();
}


