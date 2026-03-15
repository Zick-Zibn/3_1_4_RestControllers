package ru.zickzibn.springbootsecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.zickzibn.springbootsecurity.entity.Role;
import ru.zickzibn.springbootsecurity.entity.User;
import ru.zickzibn.springbootsecurity.service.RoleService;
import ru.zickzibn.springbootsecurity.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiRestController {

    private final UserService userService;
    private final RoleService roleService;

    @Autowired
    public ApiRestController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.findAll();
    }

    @GetMapping("/roles")
    public List<Role> getRoles() {
        return roleService.findAll();
    }

    @PostMapping("/users")
    public void addUser(@RequestBody User user) {
        userService.save(user);
    }

    @PutMapping("/users")
    public void updateUser(@RequestBody User user) {
        userService.save(user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable long id) {
        userService.delete(id);
    }

    @GetMapping("/current-user")
    public User getCurrentUser(@AuthenticationPrincipal User user) {
        return user;
    }
}
