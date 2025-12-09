package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.Course;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CourseCreateRequest {
     Integer courseId;
     String courseName;
     String Description;
    Integer InstructorId;
    Integer DepartmentId;
    List<Integer> marksId;


    public static Course convertToCourse(CourseCreateRequest courseCreateRequest) {
        Course course = new Course();
        course.setCourseName(courseCreateRequest.getCourseName());
        course.setDescription(courseCreateRequest.getDescription());
        return course;
    }

    public static void validateCourseCreateRequest(CourseCreateRequest courseCreateRequest) throws Exception {

        if (HelperUtils.isNull(courseCreateRequest.getCourseName()) || courseCreateRequest.getCourseName().isBlank() || courseCreateRequest.getCourseName().isEmpty()) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_COURSE_NAME_NOT_VALID);
        }

        else if (HelperUtils.isNull(courseCreateRequest.getDescription()) || courseCreateRequest.getDescription().isBlank() || courseCreateRequest.getDescription().isEmpty()) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_COURSE_DESCRIPTION_NOT_VALID);
        }

       else if (HelperUtils.isNull(courseCreateRequest.getMarksId()) || courseCreateRequest.getMarksId().isEmpty()) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_MARKS_ID_NOT_VALID);
        }

        else if (HelperUtils.isNull(courseCreateRequest.getInstructorId()) || courseCreateRequest.getInstructorId() <= 0) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
        }

        else if (HelperUtils.isNull(courseCreateRequest.getDepartmentId()) || courseCreateRequest.getDepartmentId() <= 0) {
            throw new Exception(Constants.COURSE_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
        }

    }
}


