package com.example.lab9.service;


import com.example.lab9.dto.UserCreateDTO;
import com.example.lab9.dto.UserDTO;
import com.example.lab9.entity.User;
import com.example.lab9.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserDTO getUserById(Long id){
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("doesnt exist"));
        return UserDTO.builder()
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    public UserDTO createUser(UserCreateDTO dto){
        log.debug("Creating user...");
        if (userRepository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("email already exists");
        }

        User savedUser = userRepository.save(User.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .build());
        log.info("User created successfully");

        return UserDTO.builder()
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .build();

    }

}
