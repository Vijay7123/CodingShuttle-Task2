package com.mavericks.tasks.Task2.services;

import com.mavericks.tasks.Task2.config.MapperConfig;
import com.mavericks.tasks.Task2.dto.DepartmentDTO;
import com.mavericks.tasks.Task2.entities.DepartmentEntity;
import com.mavericks.tasks.Task2.exceptions.DepartmentNotFoundException;
import com.mavericks.tasks.Task2.exceptions.DuplicateDepartmentCode;
import com.mavericks.tasks.Task2.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;


@Service
public class DepartmentService {
    // business logic for getDepartmentById

    private final DepartmentRepository departmentRepository;
    ModelMapper mapper;

    public DepartmentService(DepartmentRepository departmentRepository, ModelMapper mapper){
        this.departmentRepository = departmentRepository;
        this.mapper = mapper;
    }

    public DepartmentDTO getDepartmentById(Long deptId) {
        DepartmentEntity departmentEntity = departmentRepository.findById(deptId)
                                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + deptId));
        return mapper.map(departmentEntity, DepartmentDTO.class);

    }

    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentEntity -> mapper.map(departmentEntity,DepartmentDTO.class))
                .toList();
    }

    public DepartmentDTO addNewDepartment(DepartmentDTO departmentDTO) {
       boolean exits = departmentRepository.existsByCode(departmentDTO.getCode());
       if(exits){
           throw new DuplicateDepartmentCode(departmentDTO.getCode()+" already this code is available use different code");
       }
       DepartmentEntity departmentEntity  = mapper.map(departmentDTO,DepartmentEntity.class);
       DepartmentEntity savedDepartment = departmentRepository.save(departmentEntity);
       return mapper.map(savedDepartment, DepartmentDTO.class);
    }

    public DepartmentDTO updateDepartment(Long id,DepartmentDTO departmentDTO){
        DepartmentEntity existingEntity = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException("Department not found with id: " + id));

        // Check if code is being changed and if new code already exists for different department
        if(!existingEntity.getCode().equals(departmentDTO.getCode())){
            boolean codeExists = departmentRepository.existsByCode(departmentDTO.getCode());
            if(codeExists){
                throw new DuplicateDepartmentCode(departmentDTO.getCode()+" already this code is available use different code");
            }
        }
        DepartmentEntity departmentEntity = mapper.map(departmentDTO,DepartmentEntity.class);
        departmentEntity.setId(id);
        DepartmentEntity updatedEntity = departmentRepository.save(departmentEntity);
        return mapper.map(updatedEntity, DepartmentDTO.class);
    }

    public boolean deleteDepartmentById(Long id) {
        boolean exists = isDepartmentExists(id);
        if(!exists){
             throw new DepartmentNotFoundException("Department in not found with "+id);
        }
        departmentRepository.deleteById(id);
        return true;
    }

    private boolean isDepartmentExists(Long id) {
        return departmentRepository.existsById(id);
    }
}
