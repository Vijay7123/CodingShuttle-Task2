package com.mavericks.tasks.Task2.advices;

import com.mavericks.tasks.Task2.exceptions.DepartmentNotFoundException;
import com.mavericks.tasks.Task2.exceptions.DuplicateDepartmentCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleDepartmentNotFoundException(DepartmentNotFoundException exception){

        ApiError error = ApiError.builder()
                .status(HttpStatus.NOT_FOUND)
                .exception(exception.getClass().getSimpleName())
                .message(exception.getMessage())
                .build();
        return errorResponse(error);
    }

    @ExceptionHandler(DuplicateDepartmentCode.class)
    public ResponseEntity<ApiResponse<?>> handleDuplicateDepartment(Exception e){
        ApiError error = ApiError.builder()
                .status(HttpStatus.CONFLICT)
                .message(e.getMessage())
                .exception(e.getClass().getSimpleName())
                .build();
        return errorResponse(error);
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerErrorException(Exception exception){
        ApiError error = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .exception(exception.getClass().getSimpleName())
                .message(exception.getMessage())
                .build();
        return errorResponse(error);
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleInputValidations(MethodArgumentNotValidException exception){
        List<String> errors = exception.getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.toList());

        ApiError error = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .exception(exception.getClass().getSimpleName())
                .message("Invalid input")
                .subErrors(errors)
                .build();
        return errorResponse(error);
    }

    private ResponseEntity<ApiResponse<?>> errorResponse(ApiError error)
    {
        return new ResponseEntity<>(new ApiResponse<>(error), error.getStatus());
    }



}
