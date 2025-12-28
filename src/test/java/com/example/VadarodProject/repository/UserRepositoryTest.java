package com.example.VadarodProject.repository;

import com.example.VadarodProject.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    public void checkFindByUsername(){
        userRepository.save(getUser("Olav_test"));
        User user = userRepository.findByUsername("Olav_test").orElse(null);
        assertNotNull(user);
    }

    @Test
    public void checkFindAll(){
        userRepository.save(getUser("Olav_test1"));
        Pageable pageable = PageRequest.of(0, 10, Sort.Direction.ASC);
        Page<User> pageUser = userRepository.findAll(pageable);
        List<User> users =pageUser.get().toList();
        assertFalse(users.isEmpty());
    }

    private User getUser(String username){
        User user = new User();
        user.setUsername(username);
        user.setPassword("123456");
        return user;
    }
}
