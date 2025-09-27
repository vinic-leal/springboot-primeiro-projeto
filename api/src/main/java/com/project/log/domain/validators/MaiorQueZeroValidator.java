package com.project.log.domain.validators;

import com.project.log.domain.validators.interfaces.MaiorQueZero;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MaiorQueZeroValidator implements ConstraintValidator<MaiorQueZero, Double> {

    @Override
    public void initialize(MaiorQueZero constraint) {
    }

    @Override
    public boolean isValid(Double valor, ConstraintValidatorContext context) {
        return valor != null && valor > 0;
    }
}