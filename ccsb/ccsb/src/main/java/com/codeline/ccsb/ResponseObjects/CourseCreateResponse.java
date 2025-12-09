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
    Integer courseId;
    String courseName;
    String Description;
    Integer InstructorId;
    Integer DepartmentId;
    List<Integer> marksId;

    public static CourseCreateResponse convertToCourseResponse(Course entity) {
        return CourseCreateResponse.builder()
                .courseId(entity.getCourseId())
                .courseName(entity.getCourseName())
                .Description(entity.getDescription())
                .InstructorId(entity.getInstructor().getInstructorId())
                .marksId(entity.getMarks().stream().map(Marks::getMarkId).collect(Collectors.toList()))
                .build();
    }

}
