package com.codeline.ccsb.controllers;

import com.codeline.ccsb.RequestObjects.AddressCreateRequest;
import com.codeline.ccsb.ResponseObjects.AddressResponse;
import com.codeline.ccsb.entities.Address;
import com.codeline.ccsb.services.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/address")
public class AddressController {

    @Autowired
    AddressService addressService;


    @PostMapping("create")
    public AddressResponse createAddress(@RequestBody AddressCreateRequest requestObj) throws Exception {
        AddressCreateRequest.validateAddressCreateRequest(requestObj);
        return addressService.saveAddress(requestObj);
    }


    @GetMapping("getAll")
    public List<Address> getAllAddresses() {
        List<Address> addressList = addressService.getAllAddresses();
        return addressList;
    }


    @GetMapping("getById")
    public Address getAddress(@RequestParam int id) throws Exception {
        return addressService.getAddressById(id);
    }


    @PutMapping("update")
    public Address updateAddress(@RequestBody Address updateObjFromUser) throws Exception {
        return addressService.updateAddress(updateObjFromUser);
    }


    @DeleteMapping("delete/{id}")
    public String deleteAddress(@PathVariable int id) throws Exception {
        addressService.deleteAddress(id);
        return "SUCCESS";
    }

}
