package ru.zickzibn.springbootsecurity.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import ru.zickzibn.springbootsecurity.entity.User;

import java.util.List;

public interface UserService extends UserDetailsService{
    List<User> findAll();
    User findById(Long id);
    User findByUsername(String username);
    void save(User user);
    void update(User user);
    void delete(Long id);
}
