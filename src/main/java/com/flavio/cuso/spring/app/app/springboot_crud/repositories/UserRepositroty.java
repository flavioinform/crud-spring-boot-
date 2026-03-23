package com.flavio.cuso.spring.app.app.springboot_crud.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.User;

public interface UserRepositroty extends JpaRepository<User,Long> {

Optional<User> findByUsername(String username);



}
