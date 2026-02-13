package com.kevin.curso.springboot.app.crud.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.models.Product;
import com.kevin.curso.springboot.app.crud.app.springboot_crud.repositories.ProductRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository repository;

    @Override
    @Transactional
    public Optional<Product> deleteById(Long id) {
        Optional<Product> productDb = repository.findById(id);
        productDb.ifPresentOrElse(p ->{
            repository.deleteById(p.getId());
        },() -> new Exception("Not found"));
        return productDb;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public Product save(Product product) {
        return repository.save(product);
    }

    @Override
    @Transactional
    public Optional<Product> update(Long id, Product product) {
        Optional<Product> productDb = repository.findById(id);
        productDb.ifPresentOrElse(p ->{
            p.setPrice(product.getPrice());
            p.setSku(product.getSku());
            p.setName(product.getName());
            p.setDescription(product.getDescription());
            repository.save(p);
        },() -> new Exception("Not found"));
        return productDb;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsBySku(String sku) {
        return repository.existsBySku(sku);
    }

}
