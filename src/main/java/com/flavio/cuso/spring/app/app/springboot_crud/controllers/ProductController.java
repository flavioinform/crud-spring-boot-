package com.flavio.cuso.spring.app.app.springboot_crud.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.flavio.cuso.spring.app.app.springboot_crud.ProductValidation;
import com.flavio.cuso.spring.app.app.springboot_crud.entities.Product;
import com.flavio.cuso.spring.app.app.springboot_crud.services.ProductServices;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

//para la comunicacion asy
@CrossOrigin(originPatterns = "*")

@RequestMapping("/api/products")
@RestController
public class ProductController {

    @Autowired
private ProductServices servicios;

@Autowired  
private ProductValidation validate;


@GetMapping("")
public List <Product> list(){

    return servicios.findAll();
}

@GetMapping("/{id}")
public  ResponseEntity<?> view(@PathVariable Long id){

   Optional<Product>productoption=servicios.findById(id) ;
   if(productoption.isPresent()){
      return ResponseEntity.ok(productoption.orElseThrow());
   }
   return ResponseEntity.notFound().build();
}

@PostMapping
public ResponseEntity<?>create(@Valid  @RequestBody Product product,BindingResult result){
      
    validate.validate(product, result);

    if(result.hasFieldErrors()){
        return validation(result);
    }
    Product productnew=servicios.save(product);
    return ResponseEntity.status(HttpStatus.CREATED).body(productnew);

}

@PutMapping("/{id}")
public ResponseEntity<?>update( @Valid @RequestBody Product product,BindingResult result,  @PathVariable Long id){
   
       validate.validate(id, result);

        if(result.hasFieldErrors()){
        return validation(result);
    }
   

    Optional<Product>productoptional=servicios.update(id,product);
    if(productoptional.isPresent()){

        return ResponseEntity.status(HttpStatus.CREATED).body(productoptional.orElseThrow());

    }
     return ResponseEntity.notFound().build();

}



@DeleteMapping("/{id}")
public ResponseEntity<?>delete(@PathVariable Long id){
 
    
    Optional<Product>productOption=servicios.delete(id);
      
     if(productOption.isPresent()){

        return ResponseEntity.ok(productOption.orElseThrow());
     }
       return ResponseEntity.notFound().build();

}

private ResponseEntity<?> validation(BindingResult result) {
  
    Map<String,String>errors=new HashMap<>();

    result.getFieldErrors().forEach(err->{

        errors.put(err.getField(),"el campo "+err.getField()+" "+ err.getDefaultMessage());
    });
    return ResponseEntity.badRequest().body(errors);

}


}
