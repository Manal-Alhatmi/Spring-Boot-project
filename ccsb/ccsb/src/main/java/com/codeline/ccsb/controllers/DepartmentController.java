package com.codeline.ccsb.controllers;

import com.codeline.ccsb.RequestObjects.DepartmentCreateRequest;
import com.codeline.ccsb.ResponseObjects.DepartmentCreateResponse;
import com.codeline.ccsb.entities.Department;
import com.codeline.ccsb.services.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/department")

public class DepartmentController {

    @Autowired
    DepartmentService departmentService;


    @PostMapping("create")
    public DepartmentCreateResponse createDepartment(@RequestBody DepartmentCreateRequest requestObj) throws Exception {
        DepartmentCreateRequest.validateDepartmentCreateRequest(requestObj);
        return departmentService.saveDepartment(requestObj);
    }


    @GetMapping("/getAll")
    public List<Department> getAllDepartments() {
        List<Department> departmentList = departmentService.getAllDepartments();
        return departmentList;
    }


    @GetMapping("/getById")
    public Department getDepartment(@RequestParam int id) throws Exception {
        return departmentService.getDepartmentById(id);
    }


    @PutMapping("/update")
    public Department updateDepartment(@RequestBody Department updateObjFromUser) throws Exception {
        return departmentService.updateDepartment(updateObjFromUser);
    }


    @DeleteMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id) throws Exception {
        departmentService.deleteDepartment(id);
        return "SUCCESS";
    }
}
