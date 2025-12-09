package com.codeline.ccsb.services;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.RequestObjects.DepartmentCreateRequest;
import com.codeline.ccsb.ResponseObjects.DepartmentCreateResponse;
import com.codeline.ccsb.entities.Course;
import com.codeline.ccsb.entities.Department;
import com.codeline.ccsb.entities.Instructor;
import com.codeline.ccsb.repositories.CourseRepository;
import com.codeline.ccsb.repositories.DepartmentRepository;
import com.codeline.ccsb.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private CourseRepository courseRepository;

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public DepartmentCreateResponse saveDepartment(DepartmentCreateRequest departmentCreateRequest) throws Exception {
        DepartmentCreateRequest.validateDepartmentCreateRequest(departmentCreateRequest);

        Department department = DepartmentCreateRequest.convertToDepartment(departmentCreateRequest);
        department.setCreatedDate(new Date());
        department.setIsActive(Boolean.TRUE);

        List<Instructor> instructors = instructorRepository.getInstructorsByIds(departmentCreateRequest.getInstructorIds());
        if (HelperUtils.isNotNull(instructors) && !instructors.isEmpty()) {
            department.setInstructors(instructors);
        } else {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
        }

        List<Course> courses = courseRepository.getCoursesByIds(departmentCreateRequest.getCourseIds());
        if (HelperUtils.isNotNull(courses) && !courses.isEmpty()) {
            department.setCourses(courses);
        } else {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_COURSE_ID_NOT_VALID);
        }

        return DepartmentCreateResponse.convertToDepartmentResponse(departmentRepository.save(department));
    }



    public Department updateDepartment(Department department) throws Exception {
        Department existingDepartment = departmentRepository.findById(department.getDepartmentId()).get();

        if (existingDepartment != null && existingDepartment.getIsActive()) {
            department.setUpdatedDate(new Date());
            return departmentRepository.save(department);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteDepartment(Integer id) throws Exception {
        Department existingDepartment = departmentRepository.findById(id).get();

        if (existingDepartment != null && existingDepartment.getIsActive()) {
            existingDepartment.setUpdatedDate(new Date());
            existingDepartment.setIsActive(Boolean.FALSE);
            departmentRepository.save(existingDepartment);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Department getDepartmentById(Integer id) throws Exception {
        Department existingDepartment = departmentRepository.findById(id).get();

        if (existingDepartment != null && existingDepartment.getIsActive()) {
            return existingDepartment;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }
}
