package com.flavio.cuso.spring.app.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.Product;
import com.flavio.cuso.spring.app.app.springboot_crud.repositories.ProductRepositorie;

@Service
public class ProductServiceImpl implements ProductServices {

@Autowired
private ProductRepositorie pRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Product> findAll() {
     return (List<Product>) pRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Product> findById(Long id) {
        return pRepository.findById(id);

    }

    @Transactional
    @Override
    public Product save(Product product) {
        return pRepository.save(product);

    }

    @Transactional
    @Override
    public Optional<Product>delete(Long id) {

        Optional<Product> productdb=pRepository.findById(id); 

        productdb.ifPresent(p->{

            pRepository.delete(p);
        });

        return productdb;


    }
    
    @Transactional
    @Override
    public Optional <Product> update(Long id, Product product) {
      
         Optional<Product> productdb=pRepository.findById(id); 

         if(productdb.isPresent()){
            Product p =productdb.orElseThrow();
           
            p.setName(product.getName());
            p.setDescription(product.getDescription());
            p.setPrice(product.getPrice());
            return Optional.of(pRepository.save(p));
         }

        



        return productdb;

    }

}
