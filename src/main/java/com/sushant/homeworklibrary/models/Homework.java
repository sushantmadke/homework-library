package com.sushant.homeworklibrary.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Homework {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long homeworkId;


    private String title;
    private String description;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;


    @OneToMany(
            mappedBy = "homework",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<HomeworkAttachment> attachments = new ArrayList<>();

}
