package com.codeline.ccsb.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer departmentId;
    private String departmentName;
    private Date createdDate;
    private Date updatedDate;
    private Boolean isActive;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
     List<Instructor> instructors;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
     List<Course> courses;
}
