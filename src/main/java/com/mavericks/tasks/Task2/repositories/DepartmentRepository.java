package com.mavericks.tasks.Task2.repositories;

import com.mavericks.tasks.Task2.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {

    boolean existsByCode(String code);
}
