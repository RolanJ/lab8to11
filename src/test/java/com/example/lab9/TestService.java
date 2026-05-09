package com.example.lab9;

import com.example.lab9.dto.UserCreateDTO;
import com.example.lab9.dto.UserDTO;
import com.example.lab9.entity.User;
import com.example.lab9.repository.UserRepository;
import com.example.lab9.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestService {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;
    private UserCreateDTO createDTO;

    @BeforeEach
    void setUp() {
        user = User.builder()
                .id(1L)
                .name("Rolan")
                .email("rdzmailbox1@gmail.com")
                .build();

        createDTO = new UserCreateDTO();
        createDTO.setName("Rolan");
        createDTO.setEmail("rdzmailbox1@gmail.com");
    }

    @Test
    void createUser_newEmail_returnsUserDTO() {
        when(userRepository.existsByEmail("rdzmailbox1@gmail.com")).thenReturn(false);
        when(userRepository.save(any(User.class))).thenReturn(user);

        UserDTO result = userService.createUser(createDTO);

        assertThat(result.getName()).isEqualTo("Rolan");
        assertThat(result.getEmail()).isEqualTo("rdzmailbox1@gmail.com");

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void createUser_duplicateEmail_throwsException() {
        when(userRepository.existsByEmail("rdzmailbox1@gmail.com")).thenReturn(true);

        assertThatThrownBy(() -> userService.createUser(createDTO))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("email already exists");
        verify(userRepository, never()).save(any());
    }
}