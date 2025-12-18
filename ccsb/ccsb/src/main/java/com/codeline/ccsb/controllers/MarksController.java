package com.codeline.ccsb.controllers;

import com.codeline.ccsb.RequestObjects.MarkCreateRequest;
import com.codeline.ccsb.ResponseObjects.MarkCreateResponse;
import com.codeline.ccsb.entities.Marks;
import com.codeline.ccsb.services.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/marks")

public class MarksController {

    @Autowired
    MarksService marksService;

    @PostMapping("create")
    public MarkCreateResponse createMarks(@RequestBody MarkCreateRequest requestObj) throws Exception {
        MarkCreateRequest.validateMarksCreateRequest(requestObj);
        return marksService.saveMarks(requestObj);
    }


    @GetMapping("/getAll")
    public List<Marks> getAllMarks() {
        List<Marks> marksList = marksService.getAllMarks();
        return marksList;
    }

    @GetMapping("/getById")
    public Marks getMarks(@RequestParam int id) throws Exception {
        return marksService.getMarksById(id);
    }

    @PutMapping("/update")
    public Marks updateMarks(@RequestBody Marks updateObjFromUser) throws Exception {
        return marksService.updateMarks(updateObjFromUser);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteMarks(@PathVariable int id) throws Exception {
        marksService.deleteMarks(id);
        return "SUCCESS";
    }
}
