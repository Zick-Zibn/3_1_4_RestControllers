package ru.zickzibn.springbootsecurity.service;

import ru.zickzibn.springbootsecurity.entity.Role;

import java.util.List;

public interface RoleService {
    List<Role> findAll();
    Role findByName(String name);
}
