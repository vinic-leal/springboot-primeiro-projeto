package com.project.log.domain.validators.interfaces;

import com.project.log.domain.validators.MaiorQueZeroValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = MaiorQueZeroValidator.class)
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface MaiorQueZero {

    String message() default "O valor deve ser maior que 0.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
