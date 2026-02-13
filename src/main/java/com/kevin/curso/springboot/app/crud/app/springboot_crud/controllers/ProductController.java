package com.kevin.curso.springboot.app.crud.app.springboot_crud.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// import com.kevin.curso.springboot.app.crud.app.springboot_crud.ProductValidation;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.models.Product;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.services.ProductService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http.localhost:4200", originPatterns = "*")
public class ProductController {

    @Autowired
    private ProductService service;

    // @Autowired
    // private ProductValidation productValidation;

    @GetMapping
    public List<Product> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> view(@PathVariable Long id){
        Optional<Product> prodOptional = service.findById(id);
        if(prodOptional.isPresent()){
            return ResponseEntity.ok().body(prodOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Product product, BindingResult result){
        // productValidation.validate(product, result);
        if(result.hasErrors()){
            return validator(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(product));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody Product product, BindingResult result){
        // productValidation.validate(product, result);
        if(result.hasErrors()){
            return validator(result);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.update(id, product).orElseThrow());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Product> delete(@PathVariable Long id){
        Optional<Product> prOptional = service.deleteById(id);
        if(prOptional.isPresent()){
            return ResponseEntity.ok().body(prOptional.orElseThrow());
        }
        return ResponseEntity.notFound().build();
    }

    
    private ResponseEntity<?> validator(BindingResult result) {
        Map<String,String> errors = new HashMap<>();
        result.getFieldErrors().forEach(err ->{
            errors.put(err.getField(), "El campo " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

}
