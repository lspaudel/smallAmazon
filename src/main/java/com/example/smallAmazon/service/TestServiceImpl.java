package com.example.smallAmazon.service;

import com.example.smallAmazon.dto.UserRequestDto;
import com.example.smallAmazon.dto.UserResponseDto;
import com.example.smallAmazon.dto.UserResponseProjection;
import com.example.smallAmazon.model.Users;
import com.example.smallAmazon.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TestServiceImpl implements TestService {
    @Autowired
    private UserRepo userRepo;

    @Override
    public String addUser(UserRequestDto userRequestDto) {
        Users user = Users.builder()
                .firstName(userRequestDto.getFirstName())
                .lastName(userRequestDto.getLastName())
                .email(userRequestDto.getEmail())
                .mobileNo(userRequestDto.getEmail())
                .emailVerified(userRequestDto.getEmailVerified())
                .mobileVerified(userRequestDto.getMobileVerified())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        userRepo.save(user);
        return "User added successfully";
    }

    @Override
    public String updateUser(UserRequestDto userRequestDto) {
        Optional<Users> users = userRepo.findById(userRequestDto.getId());
        if (users.isPresent()){
            Users user = users.get();
            user.setFirstName(userRequestDto.getFirstName());
            user.setLastName(userRequestDto.getLastName());
            user.setEmail(userRequestDto.getEmail());
            user.setMobileNo(userRequestDto.getMobileNo());
            user.setUpdatedAt(LocalDateTime.now());
            user.setEmailVerified(userRequestDto.getEmailVerified());
            user.setMobileVerified(userRequestDto.getMobileVerified());
            userRepo.save(user);
            return "User update successfully";
        }
        return "User doesn't exist";
    }

    @Override
    public UserResponseProjection getById(String id) {
        Optional<Users> users = userRepo.findById(id);
        if (users.isPresent()) {
            Users user = users.get();
            return userRepo.getUserDataById(id);
        }
        return null;
    }

    @Override
    public String deleteById(String id) {
        Optional<Users> users = userRepo.findById(id);
        if (users.isPresent()) {
            Users user = users.get();
            userRepo.delete(user);
            return "User is deleted";
        }
        return "User does not exist";
    }

    @Override
    public List<UserResponseDto> getAll() {
        return userRepo.findAll().stream().map(UserResponseDto::new).toList();
    }

}
