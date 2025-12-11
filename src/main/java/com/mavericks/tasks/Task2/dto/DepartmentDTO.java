package com.mavericks.tasks.Task2.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mavericks.tasks.Task2.validators.DeptValidation;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DepartmentDTO {

    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min=3,max=35, message = "Title must be between 5 and 35 characters")
    @Pattern(regexp = "^[a-zA-Z\\s]*$",message = "Title must contain only letters and spaces")
    @DeptValidation(message = "Title must be a valid department")
    private String title;

    @NotBlank(message = "Department code is required.")
    private String code;

    @NotNull(message = "Department status is required.")
    @JsonProperty("isActive")
    private boolean isActive;

    @NotNull(message = "Created At is required")
    @PastOrPresent(message = "we can't create a department in future")
    private LocalDate createdAt;

    @JsonIgnore
    public boolean getActive() {
        return isActive;
    }
}
