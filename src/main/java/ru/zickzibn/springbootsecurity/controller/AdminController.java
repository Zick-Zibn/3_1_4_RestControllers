package ru.zickzibn.springbootsecurity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.zickzibn.springbootsecurity.entity.Role;
import ru.zickzibn.springbootsecurity.entity.User;
import ru.zickzibn.springbootsecurity.service.RoleService;
import ru.zickzibn.springbootsecurity.service.UserService;

import java.util.HashSet;
import java.util.Set;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    @Autowired
    public AdminController(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "admin/index";
    }

    @GetMapping("/new")
    public String newUserForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("allRoles", roleService.findAll());
        return "admin/new";
    }

    @PostMapping("/new")
    public String createUser(@ModelAttribute("user") User user,
                             @RequestParam(value = "roleIds", required = false) Long[] roleIds) {
        if (roleIds != null) {
            Set<Role> roles = new HashSet<>();
            for (Long id : roleIds) {
                roleService.findAll().stream()
                        .filter(r -> r.getId().equals(id))
                        .findFirst()
                        .ifPresent(roles::add);
            }
            user.setRoles(roles);
        }
        userService.save(user);
        return "redirect:/admin";
    }

    @GetMapping("/edit/{id}")
    public String editUserForm(@PathVariable Long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        model.addAttribute("allRoles", roleService.findAll());
        return "admin/edit";
    }

    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable Long id,
                             @ModelAttribute("user") User user,
                             @RequestParam(value = "roleIds", required = false) Long[] roleIds) {
        user.setId(id);
        if (roleIds != null) {
            Set<Role> roles = new HashSet<>();
            for (Long rid : roleIds) {
                roleService.findAll().stream()
                        .filter(r -> r.getId().equals(rid))
                        .findFirst()
                        .ifPresent(roles::add);
            }
            user.setRoles(roles);
        } else {
            user.setRoles(new HashSet<>());
        }
        userService.update(user);
        return "redirect:/admin";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return "redirect:/admin";
    }
}
