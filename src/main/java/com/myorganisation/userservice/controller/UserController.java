package com.myorganisation.userservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @GetMapping("/first")
    public ResponseEntity<?> firstMapping(){
        return  ResponseEntity.ok("hello");
    }
}
