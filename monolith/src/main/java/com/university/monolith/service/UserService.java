package com.university.monolith.service;

import org.springframework.stereotype.Service;
import com.university.monolith.repository.UserRepository;
import com.university.monolith.model.Users;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.repository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // CRUD operations for User entity
    public List<Users> findAllUsers() {
        return repository.findAll();
    }

    public Users saveUser(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return repository.save(user);
    }

    public Users findByUsername(String username) {
        return repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Users updateUser(@PathVariable Long id, @RequestBody Users user) {
        return repository.findById(id).map(u -> {
            u.setName(user.getName());
            u.setUsername(user.getUsername());
            u.setAge(user.getAge());
            u.setEmail(user.getEmail());
            u.setPassword(passwordEncoder.encode(user.getPassword()));
            u.setRole(user.getRole());
            return repository.save(u);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void deleteByIdUser(@PathVariable Long id) {
        repository.deleteById(id);
    }

    // Implementation of UserDetailsService for Spring Security
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users usuario = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
        return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(usuario.getRole())
                .build();
    }
}
