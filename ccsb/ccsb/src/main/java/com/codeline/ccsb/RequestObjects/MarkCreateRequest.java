package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.Marks;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MarkCreateRequest {

    private Integer markId;
    private String studentName;
    private String grade;
    private Integer courseId;


    public static Marks convertToMarks(MarkCreateRequest req) {
        Marks marks = new Marks();
        marks.setStudentName(req.getStudentName());
        marks.setGrade(req.getGrade());
        return marks;
    }

    public static void validateMarksCreateRequest(MarkCreateRequest req) throws Exception {

        if (HelperUtils.isNull(req.getStudentName()) || req.getStudentName().isBlank() || req.getStudentName().isEmpty()) {

            throw new Exception(Constants.MARKS_CREATE_REQUEST_STUDENT_NAME_NOT_VALID);
        }

        else if (HelperUtils.isNull(req.getGrade()) || req.getGrade().isBlank() || req.getGrade().isEmpty()) {

            throw new Exception(Constants.MARKS_CREATE_REQUEST_GRADE_NOT_VALID);
        }

        else if (HelperUtils.isNull(req.getCourseId()) || req.getCourseId() <= 0) {

            throw new Exception(Constants.MARKS_CREATE_REQUEST_COURSE_ID_NOT_VALID);
        }
    }
}
