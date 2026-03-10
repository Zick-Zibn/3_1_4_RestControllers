package ru.zickzibn.springbootsecurity.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.zickzibn.springbootsecurity.entity.Role;
import ru.zickzibn.springbootsecurity.entity.User;
import ru.zickzibn.springbootsecurity.repository.RoleRepository;
import ru.zickzibn.springbootsecurity.repository.UserRepository;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found");
        }
        if (user.getRoles() != null) {
            user.getRoles().size();
        }
        return user;
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save(User user, Long[] roleIds) {
        this.setUserRoles(user, roleIds);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void update(User user, Long[] roleIds) {

        User existing = userRepository.findById(user.getId()).orElse(null);
        if (existing != null) {
            // Если пароль не введён, оставляем старый
            if (user.getPassword() == null || user.getPassword().isEmpty()) {
                user.setPassword(existing.getPassword());
            } else {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }
        }
        this.setUserRoles(user, roleIds);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    public void setUserRoles(User user, Long[] roleIds) {
        if (roleIds != null) {
            Set<Role> roles = new HashSet<>();
            for (Long id : roleIds) {
                roleRepository.findAll().stream()
                        .filter(r -> r.getId().equals(id))
                        .findFirst()
                        .ifPresent(roles::add);
            }
            user.setRoles(roles);
        }
    }
}
