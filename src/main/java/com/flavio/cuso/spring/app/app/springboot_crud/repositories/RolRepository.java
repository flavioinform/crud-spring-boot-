package com.flavio.cuso.spring.app.app.springboot_crud.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.Role;

public interface RolRepository  extends JpaRepository<Role,Long> {


Optional <Role> findByName(String name);
}
