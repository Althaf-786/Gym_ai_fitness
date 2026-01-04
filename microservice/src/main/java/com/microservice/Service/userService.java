package com.microservice.Service;

import com.microservice.Dto.RegisterRequest;
import com.microservice.Dto.UserResponse;
import com.microservice.model.User;
import com.microservice.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class userService {

    @Autowired
    private UserRepository repository;

    public UserResponse register( RegisterRequest request) {

        if(repository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exist");
        }

        User user = new User();
    user.setEmail(request.getEmail());
    user.setPassword(request.getPassword());
    user.setFirstname(request.getFirstname());
    user.setLastName(request.getLastName());

    User savedUser = repository.save(user);

    UserResponse userResponse = new UserResponse();

    userResponse.setId(savedUser.getId());
    userResponse.setPassword(savedUser.getPassword());
    userResponse.setEmail(savedUser.getEmail());
    userResponse.setFirstname(savedUser.getFirstname());
    userResponse.setLastName(savedUser.getLastName());
    userResponse.setCreatedAt(savedUser.getCreatedAt());
    userResponse.setUpdatedAt(savedUser.getUpdatedAt());

    return  userResponse;

    }
    public UserResponse getUserProfile(String userId){
        User savedUser = repository.findById(userId)
                .orElseThrow(()->new RuntimeException("User Not Found"));

        UserResponse userResponse = new UserResponse();

        userResponse.setId(savedUser.getId());
        userResponse.setPassword(savedUser.getPassword());
        userResponse.setEmail(savedUser.getEmail());
        userResponse.setFirstname(savedUser.getFirstname());
        userResponse.setLastName(savedUser.getLastName());
        userResponse.setCreatedAt(savedUser.getCreatedAt());
        userResponse.setUpdatedAt(savedUser.getUpdatedAt());

        return  userResponse;
    }

    public Boolean existByUserId(String userId) {
        log.info("Calling User Validation API for userId: {}",userId);
        return repository.existsById(userId);
    }
}
