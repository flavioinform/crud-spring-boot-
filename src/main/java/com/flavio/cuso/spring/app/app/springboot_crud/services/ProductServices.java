package com.flavio.cuso.spring.app.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.Product;

public interface ProductServices {

    List<Product> findAll();

    Optional<Product>findById(Long id);
    
    Product save(Product product);
    
    Optional<Product> update(Long id,Product product);

  Optional<Product> delete(Long id);
    

}
