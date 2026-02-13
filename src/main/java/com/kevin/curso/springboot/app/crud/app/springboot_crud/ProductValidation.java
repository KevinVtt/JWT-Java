package com.kevin.curso.springboot.app.crud.app.springboot_crud;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

import com.kevin.curso.springboot.app.crud.app.springboot_crud.models.Product;

@Component
public class ProductValidation implements Validator {

    @Override
    public boolean supports(Class<?> clazz) {
        return Product.class.isAssignableFrom(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        Product product = (Product) target;
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "name", null,"name es requerido");

        if(product.getDescription() == null || product.getDescription().isBlank()){
            errors.rejectValue("description", null, "description del producto es requerida");
        }

        if(product.getPrice() == null){
            errors.rejectValue("price", null, "precio del producto no puede ser nulo");
        }else if (product.getPrice() < 500) {
            errors.rejectValue("price", null, "precio debe ser mayor o igual a 500");
        }
    }

    

}
