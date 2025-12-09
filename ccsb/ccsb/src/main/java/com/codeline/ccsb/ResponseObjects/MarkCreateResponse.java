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

    Integer markId;
    String studentName;
    String grade;
    Integer courseId;

    public static MarkCreateResponse convertToMarksResponse(Marks entity) {
        return MarkCreateResponse.builder()
                .markId(entity.getMarkId())
                .studentName(entity.getStudentName())
                .grade(entity.getGrade())
                .courseId(entity.getCourse().getCourseId())
                .build();
    }
}
