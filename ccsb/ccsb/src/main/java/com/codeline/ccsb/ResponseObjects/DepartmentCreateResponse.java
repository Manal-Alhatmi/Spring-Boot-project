package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.Department;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentCreateResponse {

    Integer id;
    String departmentName;
    Integer instructorId;
    Integer courseId;

    public static DepartmentCreateResponse convertToDepartmentResponse(Department entity) {
        return DepartmentCreateResponse.builder()
                .id(entity.getId())
                .departmentName(entity.getDepartmentName())
                .build();
    }
}
