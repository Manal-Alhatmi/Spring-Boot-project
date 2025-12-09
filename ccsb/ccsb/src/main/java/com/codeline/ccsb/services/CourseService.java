package com.codeline.ccsb.services;

import com.codeline.ccsb.RequestObjects.CourseCreateRequest;
import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.ResponseObjects.CourseCreateResponse;
import com.codeline.ccsb.entities.Course;
import com.codeline.ccsb.entities.Instructor;
import com.codeline.ccsb.entities.Marks;
import com.codeline.ccsb.repositories.CourseRepository;
import com.codeline.ccsb.repositories.DepartmentRepository;
import com.codeline.ccsb.repositories.InstructorRepository;
import com.codeline.ccsb.repositories.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepository courseRepository;

    @Autowired
    MarksRepository marksRepository;

    @Autowired
    InstructorRepository InstructorRepository;

    @Autowired
    DepartmentRepository departmentRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public CourseCreateResponse saveCourse(CourseCreateRequest courseCreateRequest) throws Exception {
        Course course = CourseCreateRequest.convertToCourse(courseCreateRequest);
        course.setCreatedDate(new Date());
        course.setIsActive(Boolean.TRUE);

        Instructor instructor = InstructorRepository.getInstructorById(courseCreateRequest.getInstructorId());
        if (HelperUtils.isNotNull(instructor)){
            course.setInstructor(instructor);
    } else {
        throw new Exception(Constants.COURSE_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
    }

    List<Marks> marks = marksRepository.getMarksById(courseCreateRequest.getMarksId());
    if (HelperUtils.isNotNull(marks) && !marks.isEmpty()){
        course.setMarks(marks);
    } else {
        throw new Exception(Constants.COURSE_CREATE_REQUEST_MARKS_ID_NOT_VALID);
    }
    return CourseCreateResponse.convertToCourseResponse(courseRepository.save(course));
    }



    public Course updateCourse(Course course) throws Exception {
        Course existingCourse = courseRepository.findById(course.getCourseId()).get();

        if (existingCourse != null && existingCourse.getIsActive()) {
            course.setUpdatedDate(new Date());

            return courseRepository.save(course);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteCourse(Integer id) throws Exception {
        Course existingCourse = courseRepository.findById(id).get();
        if (existingCourse != null && existingCourse.getIsActive()) {
            existingCourse.setUpdatedDate(new Date());
            existingCourse.setIsActive(Boolean.FALSE);
            courseRepository.save(existingCourse);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }


    public Course getCourseById(Integer id) throws Exception{
        Course existingCourse = courseRepository.findById(id).get();
        if (existingCourse != null && existingCourse.getIsActive()){
            return existingCourse;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }
}
