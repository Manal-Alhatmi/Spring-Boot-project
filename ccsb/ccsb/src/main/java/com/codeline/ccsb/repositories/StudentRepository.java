package com.codeline.ccsb.repositories;

import com.codeline.ccsb.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("SELECT s FROM Student s WHERE s.id = :id AND s.isActive = true")
    Student getStudentById(Integer id);

    @Query("SELECT s FROM Student s WHERE s.id IN (:id) AND s.isActive = true")
    List<Student> getStudentsByIds(List<Integer> id);

    @Query("SELECT s FROM Student s WHERE s.firstName = :firstName AND s.lastName = :lastName AND s.isActive = true")
    List<Student> getActiveStudentsByName(String firstName, String lastName);
}
