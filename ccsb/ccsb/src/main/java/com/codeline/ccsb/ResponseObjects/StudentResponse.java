package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.PhoneNumber;
import com.codeline.ccsb.entities.Student;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponse {

    Integer id;
    String firstName;
    String lastName;
    String email;
    String gender;
    java.util.Date dateOfBirth;
    Integer addressId;
    List<Integer> phoneNumberIds;

    public static StudentResponse convertToStudentResponse(Student student) {
        List<Integer> phoneIds = new ArrayList<>();
        if (student.getPhoneNumbers() != null && !student.getPhoneNumbers().isEmpty()) {
            for (PhoneNumber p : student.getPhoneNumbers()) {
                phoneIds.add(p.getId());
            }
        }

        Integer addrId = null;
        if (student.getAddress() != null) {
            addrId = student.getAddress().getId();
        }

        StudentResponse response = StudentResponse.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .email(student.getEmail())
                .gender(student.getGender())
                .dateOfBirth(student.getDateOfBirth())
                .addressId(addrId)
                .phoneNumberIds(phoneIds)
                .build();

        return response;
    }
}
