package com.coddingshuttle.arpit.SpringBoot.annotation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeRoleValidation,String> {
    @Override
    public boolean isValid(String inputRole, ConstraintValidatorContext constraintValidatorContext) {

        List<String> role= List.of("USER","ADMIN");
        return role.contains(inputRole);

    }
}
