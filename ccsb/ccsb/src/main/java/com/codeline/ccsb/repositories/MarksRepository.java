package com.codeline.ccsb.repositories;

import com.codeline.ccsb.entities.Marks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Integer> {

    @Query("SELECT m FROM Marks m WHERE m.id IN (:id) AND m.isActive")
     List<Marks> getMarksById(List<Integer> marksId);

    @Query("SELECT m FROM Marks m WHERE m.isActive = true")
    List<Marks> getAllActiveMarks();

}
