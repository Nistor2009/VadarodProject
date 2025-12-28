package com.example.VadarodProject.mapper;

import com.example.VadarodProject.dto.UserDto;
import com.example.VadarodProject.entity.User;
import com.example.VadarodProject.model.AuthentificationRequest;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);

    User toEntity(UserDto userDto);

    List<UserDto> toUserDtoList(List<User> users);

    List<User> toUserList(List<UserDto> Dtos);

    UserDto AuthentificationRequestToDto(AuthentificationRequest user);
}
