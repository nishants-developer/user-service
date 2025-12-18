package com.myorganisation.userservice.controller;

import com.myorganisation.userservice.dto.UserInputDto;
import com.myorganisation.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<String> addUser(@RequestBody UserInputDto userInputDto){
        return ResponseEntity.ok(userService.addUser(userInputDto));
    }

    @GetMapping("/getusername")
    public ResponseEntity<String> getUsername(Principal principal){
        return ResponseEntity.ok(userService.getUsername(principal));
    }
}
