package com.flavio.cuso.spring.app.app.springboot_crud.repositories;

import org.springframework.data.repository.CrudRepository;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.Product;

public interface ProductRepositorie extends CrudRepository<Product,Long> {



}
