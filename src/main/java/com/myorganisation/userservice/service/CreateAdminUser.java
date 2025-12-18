package com.myorganisation.userservice.service;

import com.myorganisation.userservice.config.SecurityConfig;
import com.myorganisation.userservice.entity.User;
import com.myorganisation.userservice.repsitory.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class CreateAdminUser {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private SecurityConfig config;

    @Bean
    public CommandLineRunner createAdminTest(){
        return args -> {
            if(userRepo.findByUsername("admin").isEmpty()){
                User user = new User();
                user.setUsername("admin");
                user.setPassword(config.passwordEncoder().encode("admin"));
                userRepo.save(user);
                System.out.println("Admin Created!!");
            }
        };
    }
}
