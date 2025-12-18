package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.Marks;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MarkCreateResponse {

    Integer id;
    String studentName;
    String grade;
    Integer courseId;

    public static MarkCreateResponse convertToMarksResponse(Marks entity) {
        return MarkCreateResponse.builder()
                .id(entity.getId())
                .studentName(entity.getStudentName())
                .grade(entity.getGrade())
//                .courseId(entity.getCourse().getId())
                .build();
    }
}
