package com.codeline.ccsb.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Marks {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer markId;
    private String studentName;
    private String grade;
    private Date createdDate;
    private Date updatedDate;
    private Boolean isActive;


    @ManyToOne
    @JoinColumn(name = "course_id")
     Course course;
}
