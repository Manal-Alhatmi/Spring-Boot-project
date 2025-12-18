package com.codeline.ccsb.services;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.RequestObjects.InstructorCreateRequest;
import com.codeline.ccsb.ResponseObjects.InstructorCreateResponse;
import com.codeline.ccsb.entities.Department;
import com.codeline.ccsb.entities.Instructor;
import com.codeline.ccsb.repositories.DepartmentRepository;
import com.codeline.ccsb.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class InstructorService {

    @Autowired
    InstructorRepository instructorRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public InstructorCreateResponse saveInstructor(InstructorCreateRequest instructorCreateRequest) throws Exception {
        InstructorCreateRequest.validateInstructorCreateRequest(instructorCreateRequest);

        Instructor instructor = InstructorCreateRequest.convertToInstructor(instructorCreateRequest);
        instructor.setCreatedDate(new Date());
        instructor.setIsActive(Boolean.TRUE);

//        Department department = departmentRepository.getDepartmentById(instructorCreateRequest.getDepartmentId());
//        if (HelperUtils.isNotNull(department)) {
//            instructor.setDepartment(department);
//        } else {
//            throw new Exception(Constants.INSTRUCTOR_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
//        }

        return InstructorCreateResponse.convertToInstructorResponse(instructorRepository.save(instructor));
    }


    public Instructor updateInstructor(Instructor instructor) throws Exception {
        Instructor existingInstructor = instructorRepository.findById(instructor.getId()).get();

        if (existingInstructor != null && existingInstructor.getIsActive()) {
            instructor.setUpdatedDate(new Date());
            return instructorRepository.save(instructor);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteInstructor(Integer id) throws Exception {
        Instructor existingInstructor = instructorRepository.findById(id).get();

        if (existingInstructor != null && existingInstructor.getIsActive()) {
            existingInstructor.setUpdatedDate(new Date());
            existingInstructor.setIsActive(Boolean.FALSE);
            instructorRepository.save(existingInstructor);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public Instructor getInstructorById(Integer id) throws Exception {
        Instructor existingInstructor = instructorRepository.findById(id).get();

        if (existingInstructor != null && existingInstructor.getIsActive()) {
            return existingInstructor;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }
}
