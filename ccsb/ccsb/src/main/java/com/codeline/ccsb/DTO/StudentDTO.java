package com.codeline.ccsb.DTO;

import com.codeline.ccsb.entities.Address;
import com.codeline.ccsb.entities.PhoneNumber;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    private Integer studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String gender;
    private Date dateOfBirth;
    private Address address;
    private List<PhoneNumber> phoneNumbers;

}
