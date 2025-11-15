package com.example.smallAmazon.repository;

import com.example.smallAmazon.dto.UserResponseDto;
import com.example.smallAmazon.dto.UserResponseProjection;
import com.example.smallAmazon.model.Users;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends MongoRepository<Users, String> {
    @Query(value = "{ '_id': ?0 }", fields = "{ firstName: 1, lastName: 1, email: 1 }")
    UserResponseProjection getUserDataById(String id);
}
