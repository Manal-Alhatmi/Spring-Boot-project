package com.codeline.ccsb.RequestObjects;

import com.codeline.ccsb.Helper.Constants;
import com.codeline.ccsb.Helper.HelperUtils;
import com.codeline.ccsb.entities.PhoneNumber;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PhoneNumberCreateRequest {
    String number;
    String countryCode;
    Boolean isLandLine;
    Integer StudentId;


    public static PhoneNumber convertToPhoneNumber(PhoneNumberCreateRequest request) {
        PhoneNumber phoneNumber = new PhoneNumber();
        phoneNumber.setNumber(request.getNumber());
        phoneNumber.setCountryCode(request.getCountryCode());
        phoneNumber.setIsLandLine(request.getIsLandLine());
        return phoneNumber;
    }

    public static void validatePhoneNumberCreateRequest(PhoneNumberCreateRequest request) throws Exception {

        if (HelperUtils.isNull(request.getNumber()) || request.getNumber().isBlank()) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_NUMBER_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getCountryCode()) || request.getCountryCode().isBlank()) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_COUNTRY_CODE_NOT_VALID);
        }

        else if (HelperUtils.isNull(request.getIsLandLine())) {
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_IS_LANDLINE_NOT_VALID);
        }
        else if (HelperUtils.isNull(request.getStudentId())){
            throw new Exception(Constants.PHONE_NUMBER_CREATE_REQUEST_STUDENT_ID_NOT_VALID );
        }

    }
}
