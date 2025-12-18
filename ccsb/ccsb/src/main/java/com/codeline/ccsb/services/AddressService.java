package com.codeline.ccsb.services;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.RequestObjects.AddressCreateRequest;
import com.codeline.ccsb.ResponseObjects.AddressResponse;
import com.codeline.ccsb.entities.Address;
import com.codeline.ccsb.repositories.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class AddressService {

    @Autowired
    AddressRepository addressRepository;


    public List<Address> getAllAddresses() {
        return addressRepository.findAll();
    }

    public AddressResponse saveAddress(AddressCreateRequest request) throws Exception {
        Address address = AddressCreateRequest.convertToAddress(request);
        address.setCreatedDate(new Date());
        address.setIsActive(Boolean.TRUE);

        return AddressResponse.convertToAddressResponse(addressRepository.save(address));
    }

    public Address updateAddress(Address address) throws Exception {
        Address existingAddress = addressRepository.findById(address.getId()).get();
        if (existingAddress != null && existingAddress.getIsActive()) {
            address.setUpdatedDate(new Date());
            return addressRepository.save(address);
        }
        else {
            throw new Exception(Constants.BAD_REQUEST);
        }
    }

    public void deleteAddress(Integer id) throws Exception {
        Address existingAddress = addressRepository.findById(id).get();
        if (existingAddress != null && existingAddress.getIsActive()) {
            existingAddress.setUpdatedDate(new Date());
            existingAddress.setIsActive(Boolean.FALSE);
            addressRepository.save(existingAddress);
        }
        else {
            throw new Exception(Constants.BAD_REQUEST);
        }
    }


    public Address getAddressById(Integer id) throws Exception {
        Address existingAddress = addressRepository.findById(id).get();
        if (existingAddress != null && existingAddress.getIsActive()) {
            return existingAddress;
        }
        else {
            throw new Exception(Constants.BAD_REQUEST);
        }
    }
}
