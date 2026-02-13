package com.kevin.curso.springboot.app.crud.app.springboot_crud.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RequiredValidation implements ConstraintValidator<IsRequired,String> {

    @Override
    public boolean isValid(String arg0, ConstraintValidatorContext arg1) {
        return arg0 != null && !arg0.isEmpty() && !arg0.isBlank();
    }
    
}
