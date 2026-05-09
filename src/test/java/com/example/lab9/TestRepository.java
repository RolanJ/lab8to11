package com.example.lab9;

import com.example.lab9.entity.User;
import com.example.lab9.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class TestRepository {

    @Autowired
    private UserRepository userRepository;

    @Test
    void saveUser_persistsToDatabase() {
        User user = User.builder()
                .name("Rolan")
                .email("rdzmailbox1@gmail.com")
                .build();

        User saved = userRepository.save(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Rolan");
        assertThat(saved.getEmail()).isEqualTo("rdzmailbox1@gmail.com");
    }

    @Test
    void findByEmail_returnsUser() {
        User user = User.builder()
                .name("Rolan")
                .email("rdzmailbox1@gmail.com")
                .build();
        userRepository.save(user);

        Optional<User> result = userRepository.findByEmail("rdzmailbox1@gmail.com");

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Rolan");
    }
}