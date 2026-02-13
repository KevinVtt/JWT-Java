package com.kevin.curso.springboot.app.crud.app.springboot_crud.validation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.kevin.curso.springboot.app.crud.app.springboot_crud.services.ProductService;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class ExistsDbValidation implements ConstraintValidator<IsExistsDb, String> {

    private ProductService service;

    public ExistsDbValidation() {
    }

    @Autowired  
    public void setService(ProductService service) {
        this.service = service;
    }

    @Override
    public boolean isValid(String arg0, ConstraintValidatorContext arg1) {

        if (arg0 == null || arg0.isBlank()) {
            return true;
        }

        if(service == null){
            return true;
        }

        return !service.existsBySku(arg0);
    }

    
}
