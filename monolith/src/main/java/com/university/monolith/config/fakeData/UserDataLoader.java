package com.university.monolith.config.fakeData;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.university.monolith.model.Users;
import com.university.monolith.repository.UserRepository;
import com.university.monolith.service.UserService;
import org.springframework.boot.CommandLineRunner;


@Configuration
public class UserDataLoader {
    @Bean
    CommandLineRunner loadUserData(UserRepository userRepository, UserService userService) {
        return args -> {
            if (userRepository.findByUsername("professor").isEmpty()) {
                Users professor = new Users();
                professor.setUsername("professor");
                professor.setName("nome de professor");
                professor.setAge(1000000);
                professor.setEmail("professor@gmail.com");
                professor.setPassword("123");
                professor.setRole("PROFESSOR");
                userService.saveUser(professor);
                System.out.println("✅ Professor user created");
            }

            if (userRepository.findByUsername("student").isEmpty()) {
                Users student = new Users();
                student.setUsername("student");
                student.setName("nome de student");
                student.setAge(-22213123);
                student.setEmail("student@gmail.com");
                student.setPassword("123");
                student.setRole("STUDENT");
                userService.saveUser(student);
                System.out.println("✅ Student user created");
            }

            if (userRepository.findByUsername("admin").isEmpty()) {
                Users admin = new Users();
                admin.setUsername("admin");
                admin.setName("nome de admin");
                admin.setAge(67);
                admin.setEmail("admin@gmail.com");
                admin.setPassword("123");
                admin.setRole("ADMIN");
                userService.saveUser(admin);
                System.out.println("✅ Admin user created");
            }
        };
    }
}
