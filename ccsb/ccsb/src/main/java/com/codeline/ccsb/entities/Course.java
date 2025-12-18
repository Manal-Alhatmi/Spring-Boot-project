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

public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String courseName;
    private String Description;
    private Date createdDate;
    private Date updatedDate;
    private Boolean isActive;

    @OneToOne(cascade = CascadeType.ALL)
     Instructor instructor;

    @OneToMany(cascade = CascadeType.ALL)
    List<Marks> marks;
}
