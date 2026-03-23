package com.flavio.cuso.spring.app.app.springboot_crud.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flavio.cuso.spring.app.app.springboot_crud.entities.User;
import com.flavio.cuso.spring.app.app.springboot_crud.repositories.UserRepositroty;

//esta es una interfaz(UserDetailsService ) que es parte de spring securityt y su funcion es cargar al usuario desde la BD cuando alguien intenta hacer login
@Service
public class JpaUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepositroty repository;

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<User> userOptional = repository.findByUsername(username);

        if (!userOptional.isPresent()) {

            throw new UsernameNotFoundException(String.format("username %s no existe en el sistema", username));
        }

        User user = userOptional.orElseThrow();

        List<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
                user.isEnabled(), true, true, true, authorities);

        // La cuenta no está expirada.

        // La contraseña no está expirada.

        // La cuenta no está bloqueada.

    }

}
