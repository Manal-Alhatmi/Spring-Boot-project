package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.Course;
import com.codeline.ccsb.entities.Marks;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CourseCreateResponse {
    Integer id;
    String courseName;
    String Description;
    Integer InstructorId;
    Integer DepartmentId;
    List<Integer> marksId;

    public static CourseCreateResponse convertToCourseResponse(Course entity) {
        return CourseCreateResponse.builder()
                .id(entity.getId())
                .courseName(entity.getCourseName())
                .Description(entity.getDescription())
                .InstructorId(entity.getInstructor().getId())
                .marksId(entity.getMarks().stream().map(Marks::getId).collect(Collectors.toList()))
                .build();
    }

}
