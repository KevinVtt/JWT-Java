package com.kevin.curso.springboot.app.crud.app.springboot_crud.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = ExistsDbValidation.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface IsExistsDb {

    String message() default "ya existe en la bd";

   Class<?>[] groups() default {};

   Class<? extends Payload>[] payload() default {};
}
