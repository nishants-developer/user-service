package com.myorganisation.userservice.service;

import com.myorganisation.userservice.config.SecurityConfig;
import com.myorganisation.userservice.dto.UserInputDto;
import com.myorganisation.userservice.entity.User;
import com.myorganisation.userservice.repsitory.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private SecurityConfig securityConfig;

    public String addUser(UserInputDto userInputDto){
        User user = new User();
        user.setFirstName(userInputDto.getFirstName());
        user.setLastName(userInputDto.getLastName());
        user.setMobile(userInputDto.getMobile());
        user.setEmail(userInputDto.getEmail());

        String username = String.valueOf(userInputDto.getFirstName().charAt(0)) +
                String.valueOf(userInputDto.getLastName().charAt(0));
        Integer count = userRepo.countByUsernameStartingWith(username);
        username = (username+(1001 + count)).toLowerCase();
        user.setPassword(securityConfig.passwordEncoder().encode(userInputDto.getPassword()));

        userRepo.save(user);
        return "User Created!! User Id: " + username;
    }

    public String getUsername(Principal principal){
        User user = userRepo.findByUsername(principal.getName()).orElse(null);
        return user.getFirstName().toUpperCase() + " "+ user.getLastName().toUpperCase();
    }
}
