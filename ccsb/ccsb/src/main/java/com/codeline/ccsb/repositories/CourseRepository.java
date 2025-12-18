package com.codeline.ccsb.repositories;

import com.codeline.ccsb.entities.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    @Query("SELECT c FROM Course c WHERE c.id = :id AND c.isActive = true")
    Course getCourseById(Integer id);

    @Query("SELECT c FROM Course c WHERE c.id IN (:id) AND c.isActive = true")
    List<Course> getCoursesByIds(List<Integer> id);

    @Query("SELECT c FROM Course c WHERE c.courseName = :name AND c.isActive = true")
    Course getActiveCourseByName(String name);
}

