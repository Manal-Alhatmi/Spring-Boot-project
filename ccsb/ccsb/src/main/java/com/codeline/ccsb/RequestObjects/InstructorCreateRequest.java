package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.Instructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InstructorCreateRequest {

    private Integer instructorId;
    private String instructorName;
    private Integer departmentId;


    public static Instructor convertToInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor();
        instructor.setInstructorName(req.getInstructorName());
        return instructor;
    }

    public static void validateInstructorCreateRequest(InstructorCreateRequest req) throws Exception {

        if (HelperUtils.isNull(req.getInstructorName()) || req.getInstructorName().isBlank() || req.getInstructorName().isEmpty()) {

            throw new Exception(Constants.INSTRUCTOR_CREATE_REQUEST_INSTRUCTOR_NAME_NOT_VALID);
        }

        else if (HelperUtils.isNull(req.getDepartmentId()) || req.getDepartmentId() <= 0) {

            throw new Exception(Constants.INSTRUCTOR_CREATE_REQUEST_DEPARTMENT_ID_NOT_VALID);
        }
    }
}
