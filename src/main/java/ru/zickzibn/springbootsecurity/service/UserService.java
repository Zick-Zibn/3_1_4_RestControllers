package ru.zickzibn.springbootsecurity.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import ru.zickzibn.springbootsecurity.entity.User;

import java.util.List;

public interface UserService extends UserDetailsService{
    List<User> findAll();
    User findById(Long id);
    void save(User user, Long[] roleIds);
    void update(User user, Long[] roleIds);
    void delete(Long id);
}
