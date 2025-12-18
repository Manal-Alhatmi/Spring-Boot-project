package com.codeline.ccsb.controllers;

import com.codeline.ccsb.RequestObjects.PhoneNumberCreateRequest;
import com.codeline.ccsb.ResponseObjects.PhoneNumberResponse;
import com.codeline.ccsb.entities.PhoneNumber;
import com.codeline.ccsb.services.PhoneNumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/phoneNumber")
public class PhoneNumberController {

    @Autowired
    PhoneNumberService phoneNumberService;


    @PostMapping("create")
    public PhoneNumberResponse createPhoneNumber(@RequestBody PhoneNumberCreateRequest requestObj) throws Exception {
        PhoneNumberCreateRequest.validatePhoneNumberCreateRequest(requestObj);
        return phoneNumberService.savePhoneNumber(requestObj);
    }


    @GetMapping("getAll")
    public List<PhoneNumber> getAllPhoneNumbers() {
        List<PhoneNumber> phoneNumberList = phoneNumberService.getAllPhoneNumbers();
        return phoneNumberList;
    }


    @GetMapping("getById")
    public PhoneNumber getPhoneNumber(@RequestParam int id) throws Exception {
        return phoneNumberService.getPhoneNumberById(id);
    }


    @PutMapping("update")
    public PhoneNumber updatePhoneNumber(@RequestBody PhoneNumber updateObjFromUser) throws Exception {
        return phoneNumberService.updatePhoneNumber(updateObjFromUser);
    }


    @DeleteMapping("delete/{id}")
    public String deletePhoneNumber(@PathVariable int id) throws Exception {
        phoneNumberService.deletePhoneNumber(id);
        return "SUCCESS";
    }

}
