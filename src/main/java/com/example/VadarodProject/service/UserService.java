package com.example.VadarodProject.service;

import com.example.VadarodProject.dto.UserDto;
import com.example.VadarodProject.entity.User;
import com.example.VadarodProject.mapper.UserMapper;
import com.example.VadarodProject.model.AuthentificationRequest;
import com.example.VadarodProject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder byCriptPasswordEncoder;

    public UserDto addUser(UserDto user) {
        if(findByUsername(user.getUsername()).getUsername() != null){
            throw new IllegalArgumentException("Пользователь с именем " + user.getUsername() + " уже существует.");
        }
        if(user.getRoles()==null || user.getRoles().isEmpty()){
            user.setRoles(List.of("client"));
        }
        user.setPassword(byCriptPasswordEncoder.encode(user.getPassword()));
        User entity = userMapper.toEntity(user);
        return userMapper.toDto(userRepository.save(entity));
    }

    public UserDto deleteUser(UserDto user) {
        userRepository.delete(userMapper.toEntity(user));
        return user;
    }

    @Secured({"admin"})
    public UserDto findById(Long id) {
        Optional<User> user = userRepository.findById(id);
        return userMapper.toDto(user.orElse(new User()));
    }

    public UserDto findByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return userMapper.toDto(user.orElse(new User()));
    }

    public List<UserDto> findAll(
            int page,
            int size,
            String sort,
            Sort.Direction sortDirection) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        Page<User> pageUser = userRepository.findAll(pageable);
        return userMapper.toUserDtoList(pageUser.get().toList());
    }

    public UserDetails getUserInfo(String username) {
        Optional<User> optionalUser =userRepository.findByUsername(username);
        User user = optionalUser.orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return user;
    }

//    public User addUser(AuthentificationRequest createRequest){
//        User user = (User) getUserInfo(createRequest.getUsername());
//        user.setPassword(byCriptPasswordEncoder.encode(user.getPassword()));
//        user.setRoles(List.of("user"));
//        return userRepository.save(user);
//    }
}
