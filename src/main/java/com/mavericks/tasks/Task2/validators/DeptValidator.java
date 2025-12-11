package com.mavericks.tasks.Task2.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;
import java.util.Locale;

public class DeptValidator implements ConstraintValidator<DeptValidation,String> {
    @Override
    public boolean isValid(String s, ConstraintValidatorContext constraintValidatorContext) {
        if(s == null || s.isEmpty()) return false;
        String lowerCaseTitle = s.toLowerCase(Locale.ROOT);
        List<String> departments = List.of("cse","ece","eee","mech","civil","computer science and engineering","computer science & engineering","electronics and communication engineering","electronics & communication engineering","electrical and electronics engineering","electrical & electronics engineering","mechanical engineering","civil engineering");
        return departments.contains(lowerCaseTitle);
    }
}
