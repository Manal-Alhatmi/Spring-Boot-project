package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.Address;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressResponse {

    Integer id;
    String houseNumber;
    String street;
    String city;
    String stateOrProvince;
    String country;
    String postalCode;

    public static AddressResponse convertToAddressResponse(Address address) {
        return AddressResponse.builder()
                .id(address.getId())
                .houseNumber(address.getHouseNumber())
                .street(address.getStreet())
                .city(address.getCity())
                .stateOrProvince(address.getStateOrProvince())
                .country(address.getCountry())
                .postalCode(address.getPostalCode())
                .build();
    }
}
