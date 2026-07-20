package com.ecom.app.service;

import com.ecom.app.entity.Users;
import com.ecom.app.repository.UsersRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer {

    @Bean
    public CommandLineRunner createAdminUser(UsersRepository usersRepository , PasswordEncoder passwordEncoder){
        return args -> {
            if(usersRepository.findByUserName("admin").isEmpty()){
                Users admin = new Users();
                admin.setUserName("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ROLE_ADMIN");

                usersRepository.save(admin);
                System.out.println("DEfault admin user created!");
            }
        };
    }

}
