package com.kevin.curso.springboot.app.crud.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;

import com.kevin.curso.springboot.app.crud.app.springboot_crud.models.User;

public interface UserService {
    List<User> findAll();

    Optional<User> findById(Long id);

    User save(User user);

    Optional<User> update(Long id, User user);

    boolean existsByUsername(String username);

}
