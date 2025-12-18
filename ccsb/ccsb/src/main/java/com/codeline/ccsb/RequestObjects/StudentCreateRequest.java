package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.Student;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentCreateRequest {
    String firstName;
    String lastName;
    String email;
    Date dateOfBirth;
    String gender;
    Integer addressId;
    List<Integer> phoneNumberIds;

    public static Student convertToStudent(StudentCreateRequest request) {
        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setGender(request.getGender());
        return student;
    }

    public static void validateStudentCreateRequest(StudentCreateRequest request) throws Exception {

        if (HelperUtils.isNull(request.getFirstName()) || request.getFirstName().isBlank()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_FIRST_NAME_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getLastName()) || request.getLastName().isBlank()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_LAST_NAME_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getEmail()) || request.getEmail().isBlank()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_EMAIL_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getDateOfBirth())) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_DATE_OF_BIRTH_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getGender()) || request.getGender().isBlank()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_GENDER_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getAddressId()) || request.getAddressId() <= 0) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_ADDRESS_ID_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getPhoneNumberIds()) || request.getPhoneNumberIds().isEmpty()) {
            throw new Exception(Constants.STUDENT_CREATE_REQUEST_PHONE_NUMBER_ID_NOT_VALID);
        }
    }
}
