package com.fitness.userservice.service;

import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.models.User;
import com.fitness.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse register(RegisterRequest req) {
        if(userRepository.existsByEmail(req.getEmail())){
            throw new RuntimeException("user already Exist");
        }
        User user=new User();
        user.setEmail(req.getEmail());
        user.setFirstName(req.getFirstName());
        user.setLastName(req.getLastName());
        user.setPassword(req.getPassword());

       User res= userRepository.save(user);

       UserResponse userResponse=new UserResponse();
       userResponse.setId(res.getId());
       userResponse.setFirstName(res.getFirstName());
       userResponse.setEmail(res.getEmail());
       userResponse.setLastName(res.getLastName());
       userResponse.setPassword(res.getPassword());
       userResponse.setCreatedAt(res.getCreatedAt());
       userResponse.setUpdatedAt(res.getUpdatedAt());
       return userResponse;
    }

}

