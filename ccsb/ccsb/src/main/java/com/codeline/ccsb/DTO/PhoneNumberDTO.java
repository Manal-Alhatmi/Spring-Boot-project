package com.codeline.ccsb.DTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PhoneNumberDTO {
    private Integer phoneNumberId;
    private String number;
    private String countryCode;
    private Boolean isLandLine;

}
