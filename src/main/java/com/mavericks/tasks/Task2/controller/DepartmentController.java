package com.mavericks.tasks.Task2.controller;

import com.mavericks.tasks.Task2.advices.ApiResponse;
import com.mavericks.tasks.Task2.dto.DepartmentDTO;
import com.mavericks.tasks.Task2.services.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    // injecting the dependency via Constructor of the DepartmentController class.
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService){
        this.departmentService = departmentService;
    }

    //get request to get all the department's data from the database.
    @GetMapping
    public ResponseEntity<List<DepartmentDTO>> getAllDepartments(){
        List<DepartmentDTO> listOfDepartments = departmentService.getAllDepartments();
        return ResponseEntity.ok(listOfDepartments);
    }


    //get request to get one particular department by department id.
    @GetMapping("/{deptId}")
    public ResponseEntity<DepartmentDTO> getDepartmentById(@PathVariable Long deptId){
        DepartmentDTO departmentDTO = departmentService.getDepartmentById(deptId);
        return ResponseEntity.ok(departmentDTO);
    }

    //post request to add a new department into the database.
    @PostMapping("/addNewDepartment")
    public ResponseEntity<DepartmentDTO> addNewDepartment(@RequestBody @Valid DepartmentDTO departmentDTO)
    {
        DepartmentDTO savedDepartment = departmentService.addNewDepartment(departmentDTO);
        return new ResponseEntity<>(savedDepartment, HttpStatus.CREATED);
    }


    //put request to change the fields in the existing department in the database.
    @PutMapping("/{deptId}")
    public ResponseEntity<DepartmentDTO> updateDepartment(@PathVariable Long deptId, @RequestBody @Valid DepartmentDTO departmentDTO){
        return ResponseEntity.ok(departmentService.updateDepartment(deptId,departmentDTO));
    }


    //delete request to delete the department permanently from the database.
    @DeleteMapping("/{deptId}")
    public ResponseEntity<Boolean> deleteDepartmentById(@PathVariable Long deptId){
        boolean isDeleted = departmentService.deleteDepartmentById(deptId);
        if(isDeleted){
            return ResponseEntity.ok(true);
        }
        return ResponseEntity.notFound().build();
    }


}
