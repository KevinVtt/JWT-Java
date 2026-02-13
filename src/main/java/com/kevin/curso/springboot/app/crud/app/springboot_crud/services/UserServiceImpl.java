package com.kevin.curso.springboot.app.crud.app.springboot_crud.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kevin.curso.springboot.app.crud.app.springboot_crud.models.Role;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.models.User;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.repositories.RoleRepository;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
        return (List<User>) repository.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    @Transactional
    public User save(User user) {

        Optional<Role> role = roleRepository.findByName("ROLE_USER");
        List<Role> roles = new ArrayList<>();
        role.ifPresent(roles::add);

        if(user.isAdmin()){
            Optional<Role> roleAdmin = roleRepository.findByName("ROLE_ADMIN");
            roleAdmin.ifPresent(roles::add);
        }
        
        user.setRoles(roles);
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        return repository.save(user);
    }
    
    @Override
    @Transactional
    public Optional<User> update(Long id, User user) {
        Optional<User> userDb = repository.findById(id);
        userDb.ifPresentOrElse(u ->{
            u.setUsername(user.getUsername());
            u.setPassword(user.getPassword());
            u.setEnabled(user.isEnabled());
            repository.save(u);
        },() -> new Exception("No encontrado"));
        return userDb;
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    
    

}
