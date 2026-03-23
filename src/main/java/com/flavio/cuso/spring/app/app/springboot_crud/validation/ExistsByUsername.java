package com.flavio.cuso.spring.app.app.springboot_crud.validation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = ExistsByUsernameValidation.class)
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExistsByUsername {

String message() default "Este nombre de usuario ya esta elegido , escoja otro porfavor ";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };



}
