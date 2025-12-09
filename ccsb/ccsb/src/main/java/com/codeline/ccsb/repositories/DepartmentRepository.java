package com.codeline.ccsb.repositories;

import com.codeline.ccsb.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    @Query("SELECT dpt FROM Department dpt WHERE dpt.id = :deptId AND dpt.isActive = true")
    Department getDepartmentById(Integer deptId);

    @Query( "SELECT dpt FROM Department dpt WHERE dpt.isActive = true")
    List<Department> getAllActiveDepartments();
}
