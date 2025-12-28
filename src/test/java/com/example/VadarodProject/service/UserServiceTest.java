package com.example.VadarodProject.service;

import com.example.VadarodProject.dto.UserDto;
import com.example.VadarodProject.entity.User;
import com.example.VadarodProject.mapper.UserMapper;
import com.example.VadarodProject.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private UserMapper userMapper;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private UserService userService;

    private String name;
    private UserDto userDto;
    private User userEntity;

    @BeforeEach
    void setUp() {
//        MockitoAnnotations.openMocks(this);
        userDto = new UserDto();
        userDto.setUsername("testUser");
        userDto.setPassword("plainPassword");
        userEntity = new User();
        userEntity.setUsername("testUser");
        userEntity.setPassword("encodedPassword");
    }

    @Test
    void testAddUser_withNoRoles_setsDefaultRoleAndEncodesPassword() {
        when(passwordEncoder.encode("plainPassword")).thenReturn("encodedPassword");
        when(userMapper.toEntity(userDto)).thenReturn(userEntity);
        when(userRepository.save(userEntity)).thenReturn(userEntity);
        when(userMapper.toDto(userEntity)).thenReturn(userDto);
        UserDto result = userService.addUser(userDto);
        assertEquals("testUser", result.getUsername());
        assertEquals(List.of("client"), result.getRoles());
        verify(passwordEncoder).encode("plainPassword");
        verify(userRepository).save(userEntity);
    }

    @Test
    void testDeleteUser_callsRepositoryDelete() {
        when(userMapper.toEntity(userDto)).thenReturn(userEntity);
        UserDto result = userService.deleteUser(userDto);
        assertEquals(userDto, result);
        verify(userRepository).delete(userEntity);
    }

    @Test
    void testFindById_returnsUserDto() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        when(userMapper.toDto(userEntity)).thenReturn(userDto);
        UserDto result = userService.findById(1L);
        assertEquals("testUser", result.getUsername());
        verify(userRepository).findById(1L);
    }

    @Test
    void testFindByUsername_returnsUserDto() {
        when(userRepository.findByUsername("testUser")).thenReturn(Optional.of(userEntity));
        when(userMapper.toDto(userEntity)).thenReturn(userDto);
        UserDto result = userService.findByUsername("testUser");
        assertEquals("testUser", result.getUsername());
        verify(userRepository).findByUsername("testUser");
    }

    @Test
    void testFindAll_returnsListOfUserDtos() {
        Page<User> page = new PageImpl<>(List.of(userEntity));
        when(userRepository.findAll(any())).thenReturn(page);
        when(userMapper.toUserDtoList(List.of(userEntity))).thenReturn(List.of(userDto));
        List<UserDto> result = userService.findAll(0, 10, "username", Sort.Direction.ASC);
        assertEquals(1, result.size());
        assertEquals("testUser", result.get(0).getUsername());
        verify(userRepository).findAll(any());
    }

    @Test
    void testGetUserInfo_returnsUserDetails() {
        when(userRepository.findByUsername("testUser")).thenReturn(Optional.of(userEntity));
        User result = (User) userService.getUserInfo("testUser");
        assertEquals("testUser", result.getUsername());
        verify(userRepository).findByUsername("testUser");
    }

    @Test
    void testGetUserInfo_userNotFound_throwsException() {
        when(userRepository.findByUsername("unknown")).thenReturn(Optional.empty());
        assertThrows(UsernameNotFoundException.class, () -> userService.getUserInfo("unknown"));
    }

    @Test
    public void addUser_when_userIsNew() {
        name = "Vasya";
        init();
        UserDto userDto = getUserDto(name);
        UserDto actualUserDto = userService.addUser(getUserDto(name));
        verify(userMapper).toEntity(any());
        verify(userRepository, times(1)).save(any());
        UserDto expectedUserDto = expectedUser(name);
        assertEquals(actualUserDto.getUsername(), expectedUserDto.getUsername());
    }

    private void init() {
        lenient().when(userMapper.toEntity(any())).thenReturn(new User()); //eq(userDto)
        lenient().when(userMapper.toDto(any())).thenReturn(expectedUser(name));
        lenient().when(userRepository.save(any())).thenReturn(new User());
        lenient().when(passwordEncoder.encode(any())).thenReturn("");
    }

    private UserDto expectedUser(String username) {
        UserDto userDto = new UserDto();
        userDto.setUsername(username);
        userDto.setPassword("123456");
        return userDto;
    }

    private UserDto getUserDto(String username) {
        UserDto userDto = new UserDto();
        userDto.setUsername(username);
        userDto.setPassword("123456");
        return userDto;
    }
}
