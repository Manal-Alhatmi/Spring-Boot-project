package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.Address;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressCreateRequest {
    String houseNumber;
    String street;
    String city;
    String stateOrProvince;
    String country;
    String postalCode;

    public static Address convertToAddress(AddressCreateRequest request) {
        Address address = new Address();
        address.setHouseNumber(request.getHouseNumber());
        address.setStreet(request.getStreet());
        address.setCity(request.getCity());
        address.setStateOrProvince(request.getStateOrProvince());
        address.setCountry(request.getCountry());
        address.setPostalCode(request.getPostalCode());
        return address;
    }

    public static void validateAddressCreateRequest(AddressCreateRequest request) throws Exception {

        if (HelperUtils.isNull(request.getHouseNumber()) || request.getHouseNumber().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_HOUSE_NUMBER_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getStreet()) || request.getStreet().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_STREET_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getCity()) || request.getCity().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_CITY_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getStateOrProvince()) || request.getStateOrProvince().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_STATE_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getCountry()) || request.getCountry().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_COUNTRY_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getPostalCode()) || request.getPostalCode().isBlank()) {
            throw new Exception(Constants.ADDRESS_CREATE_REQUEST_POSTAL_CODE_NOT_VALID);
        }
    }
}
