package com.flavio.cuso.spring.app.app.springboot_crud.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.Role;
import com.flavio.cuso.spring.app.app.springboot_crud.entities.User;
import com.flavio.cuso.spring.app.app.springboot_crud.repositories.RolRepository;
import com.flavio.cuso.spring.app.app.springboot_crud.repositories.UserRepositroty;


@Service
public class UserSerivceImpl implements UserService {
   
     @Autowired
    private UserRepositroty useRepo;
    @Autowired
    private RolRepository roleRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public List<User> findAll() {
       return useRepo.findAll();
    }

    @Transactional
    @Override
    public User save(User user) {
         
      
        Optional<Role> optionalROleUser= roleRepo.findByName("ROLE_USER");
        List<Role> roles=new ArrayList<>();
        optionalROleUser.ifPresent(role->roles.add(role));

        if(user.isAdmin()){
            Optional<Role>optionalRoleAdmin=roleRepo.findByName("ROLE_ADMIN");
            optionalRoleAdmin.ifPresent(role->roles.add(role));
        }

        user.setRoles(roles);

      if (existsByUsername(user.getUsername())) {
       throw new RuntimeException("usuario ya existe");
}


        String passwordEncoded=passwordEncoder.encode(user.getPassword()); 
        user.setPassword(passwordEncoded);
        
        return useRepo.save(user); 
        
    }

    //metodo para validar la existencia 

    @Override
    public boolean existsByUsername(String username) {
        return useRepo.findByUsername(username).isPresent();
    }

   
 

}
