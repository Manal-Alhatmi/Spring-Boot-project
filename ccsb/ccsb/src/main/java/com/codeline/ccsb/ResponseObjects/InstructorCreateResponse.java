package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.Instructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InstructorCreateResponse {

    Integer instructorId;
    String instructorName;
    Integer departmentId;

    public static InstructorCreateResponse convertToInstructorResponse(Instructor entity) {
        return InstructorCreateResponse.builder()
                .instructorId(entity.getInstructorId())
                .instructorName(entity.getInstructorName())
                .departmentId(entity.getDepartment().getDepartmentId())
                .build();
    }
}
