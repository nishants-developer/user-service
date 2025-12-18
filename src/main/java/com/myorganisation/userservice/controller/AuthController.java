package com.myorganisation.userservice.controller;

import com.myorganisation.userservice.dto.AuthInputDto;
import com.myorganisation.userservice.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;
    @PostMapping("/login")
    public ResponseEntity<?> generateToken(@RequestBody AuthInputDto authInputDto){
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    authInputDto.getUsername(),
                    authInputDto.getPassword()
            ));
            return ResponseEntity.ok(jwtUtils.generateToken(authInputDto.getUsername()));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
