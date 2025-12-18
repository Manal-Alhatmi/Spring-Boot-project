package com.codeline.ccsb.services;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.RequestObjects.MarkCreateRequest;
import com.codeline.ccsb.ResponseObjects.MarkCreateResponse;
import com.codeline.ccsb.entities.Course;
import com.codeline.ccsb.entities.Marks;
import com.codeline.ccsb.repositories.CourseRepository;
import com.codeline.ccsb.repositories.MarksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MarksService {

    @Autowired
    MarksRepository marksRepository;
    @Autowired
    CourseRepository courseRepository;


    public List<Marks> getAllMarks() {
        return marksRepository.findAll();
    }

    public MarkCreateResponse saveMarks(MarkCreateRequest marksCreateRequest) throws Exception {
        MarkCreateRequest.validateMarksCreateRequest(marksCreateRequest);

        Marks marks = MarkCreateRequest.convertToMarks(marksCreateRequest);
        marks.setCreatedDate(new Date());
        marks.setIsActive(Boolean.TRUE);

//        Course course = courseRepository.getCourseById(marksCreateRequest.getCourseId());
//        if (HelperUtils.isNotNull(course)) {
//            marks.setCourse(course);
//        } else {
//            throw new Exception(Constants.MARKS_CREATE_REQUEST_COURSE_ID_NOT_VALID);
//        }

        return MarkCreateResponse.convertToMarksResponse(marksRepository.save(marks));
    }


    public Marks updateMarks(Marks marks) throws Exception {
        Marks existingMarks = marksRepository.findById(marks.getId()).get();

        if (existingMarks != null && existingMarks.getIsActive()) {
            marks.setUpdatedDate(new Date());
            return marksRepository.save(marks);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }

    public void deleteMarks(Integer id) throws Exception {
        Marks existingMarks = marksRepository.findById(id).get();

        if (existingMarks != null && existingMarks.getIsActive()) {
            existingMarks.setUpdatedDate(new Date());
            existingMarks.setIsActive(Boolean.FALSE);
            marksRepository.save(existingMarks);
        } else {
            throw new Exception("BAD REQUEST");
        }
    }


    public Marks getMarksById(Integer id) throws Exception {
        Marks existingMarks = marksRepository.findById(id).get();

        if (existingMarks != null && existingMarks.getIsActive()) {
            return existingMarks;
        } else {
            throw new Exception("BAD REQUEST");
        }
    }
}


