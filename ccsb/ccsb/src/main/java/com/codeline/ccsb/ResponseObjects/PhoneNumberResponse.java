package com.codeline.ccsb.ResponseObjects;

import com.codeline.ccsb.entities.PhoneNumber;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PhoneNumberResponse {

    Integer id;
    String number;
    String countryCode;
    Boolean isLandLine;

    public static PhoneNumberResponse convertToPhoneNumberResponse(PhoneNumber phoneNumber) {
        return PhoneNumberResponse.builder()
                .id(phoneNumber.getId())
                .number(phoneNumber.getNumber())
                .countryCode(phoneNumber.getCountryCode())
                .isLandLine(phoneNumber.getIsLandLine())
                .build();
    }
}
