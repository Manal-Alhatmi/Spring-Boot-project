package com.codeline.ccsb.entities;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private Date dateOfBirth;
    private String gender;
    private Boolean isActive;
    private Date createdDate;
    private Date updatedDate;

    @OneToMany(cascade = CascadeType.ALL)
    List<PhoneNumber> phoneNumbers;

    @OneToOne(cascade = CascadeType.ALL)
    Address address;
}
