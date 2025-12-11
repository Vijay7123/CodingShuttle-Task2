package com.mavericks.tasks.Task2.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {DeptValidator.class})
public @interface DeptValidation {

    String message() default "Invalid Department";

    Class<?> [] groups() default {};

    Class<? extends Payload>[] payload() default{};

}
