package com.example.VadarodProject.controller;

import com.example.VadarodProject.dto.UserDto;
import com.example.VadarodProject.logging.LoggingControllerAnnotation;
import com.example.VadarodProject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserRestController {
    private final UserService userService;

    @LoggingControllerAnnotation
    @PostMapping("/add")
    public UserDto addUser(@RequestBody @Validated UserDto userDto) {
        return userService.addUser(userDto);
    }

    @LoggingControllerAnnotation
    @PostMapping("/find/{id}")
    public UserDto addUser(@PathVariable("id") Long id) {
        return userService.findById(id);
    }
}
