package ru.zickzibn.springbootsecurity.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import ru.zickzibn.springbootsecurity.entity.User;

import java.util.List;

public interface UserService extends UserDetailsService{
    List<User> findAll();
    void save(User user);
    void delete(Long id);
}
