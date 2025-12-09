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
public class Instructor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer instructorId;
    private String instructorName;
    private Date createdDate;
    private Date updatedDate;
    private Boolean isActive;

    @ManyToOne
    @JoinColumn(name = "department_id")
     Department department;

    @OneToMany(mappedBy = "instructor")
     List<Course> courses;

}
