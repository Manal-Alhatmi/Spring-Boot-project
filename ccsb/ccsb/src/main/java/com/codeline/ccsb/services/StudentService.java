package com.codeline.ccsb.services;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.RequestObjects.StudentCreateRequest;
import com.codeline.ccsb.ResponseObjects.StudentResponse;
import com.codeline.ccsb.entities.Address;
import com.codeline.ccsb.entities.PhoneNumber;
import com.codeline.ccsb.entities.Student;
import com.codeline.ccsb.repositories.AddressRepository;
import com.codeline.ccsb.repositories.PhoneNumberRepository;
import com.codeline.ccsb.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    PhoneNumberRepository phoneNumberRepository;

    @Autowired
    AddressRepository addressRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }


    public StudentResponse saveStudent(StudentCreateRequest request) throws Exception {
        Student student = StudentCreateRequest.convertToStudent(request);
        student.setCreatedDate(new Date());
        student.setIsActive(Boolean.TRUE);

        Address address = addressRepository.getAddressById(request.getAddressId());
        if (HelperUtils.isNotNull(address)) {
            student.setAddress(address);
        } else {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_ADDRESS_ID_NOT_VALID);
        }

        List<PhoneNumber> phoneNumbers = phoneNumberRepository.getPhoneNumbersByIds(request.getPhoneNumberIds());
        if (HelperUtils.isNotNull(phoneNumbers) && !phoneNumbers.isEmpty()) {
            student.setPhoneNumbers(phoneNumbers);
        } else {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_PHONE_NUMBER_ID_NOT_VALID);
        }

        return StudentResponse.convertToStudentResponse(studentRepository.save(student));
    }


    public Student updateStudent(Student student) throws Exception {
        Student existingStudent = studentRepository.findById(student.getId()).get();
        if (existingStudent != null && existingStudent.getIsActive()) {
            student.setUpdatedDate(new Date());
            return studentRepository.save(student);
        }
        else {
            throw new Exception(Constants.BAD_REQUEST);
        }
    }


    public void deleteStudent(Integer id) throws Exception {
        Student existingStudent = studentRepository.findById(id).get();
        if (existingStudent != null && existingStudent.getIsActive()) {
            existingStudent.setUpdatedDate(new Date());
            existingStudent.setIsActive(Boolean.FALSE);
            studentRepository.save(existingStudent);
        }
        else {
            throw new Exception(Constants.BAD_REQUEST);
        }
    }


    public Student getStudentById(Integer id) throws Exception {
        Student existingStudent = studentRepository.findById(id).get();
        if (existingStudent != null && existingStudent.getIsActive()) {
            return existingStudent;
        }
        else {
            throw new Exception(Constants.BAD_REQUEST);
        }
    }
}
