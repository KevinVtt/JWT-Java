package com.kevin.curso.springboot.app.crud.app.springboot_crud.validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.kevin.curso.springboot.app.crud.app.springboot_crud.services.UserService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class ExistsByUsernameValidation implements ConstraintValidator<ExistsByUsername, String> {

   private UserService userService;
    
    // Constructor sin argumentos requerido por Hibernate Validator
    public ExistsByUsernameValidation() {
    }
    
    // Inyección por setter (alternativa cuando no se puede usar constructor)
    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }
    
    @Override
    public boolean isValid(String username, ConstraintValidatorContext context) {
        if (username == null || username.isBlank()) {
            return true;
        }
        
        // Validación adicional por si acaso
        if (userService == null) {
            return true; // O lanzar una excepción más descriptiva
        }
        
        return !userService.existsByUsername(username);
    }
}
