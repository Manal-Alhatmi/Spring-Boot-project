package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.Department;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentCreateRequest {
    private Integer departmentId;
    private String departmentName;
    private List<Integer> instructorIds;
    private List<Integer> courseIds;

    public static Department convertToDepartment(DepartmentCreateRequest req) {
        Department department = new Department();
        department.setDepartmentName(req.getDepartmentName());
        return department;
    }

    public static void validateDepartmentCreateRequest(DepartmentCreateRequest req) throws Exception {
        if (HelperUtils.isNull(req.getDepartmentName()) || req.getDepartmentName().isBlank()) {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_DEPARTMENT_NAME_NOT_VALID);
        }
        if (HelperUtils.isNull(req.getInstructorIds()) || req.getInstructorIds().isEmpty()) {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_INSTRUCTOR_ID_NOT_VALID);
        }
        if (HelperUtils.isNull(req.getCourseIds()) || req.getCourseIds().isEmpty()) {
            throw new Exception(Constants.DEPARTMENT_CREATE_REQUEST_COURSE_ID_NOT_VALID);
        }
    }
}
