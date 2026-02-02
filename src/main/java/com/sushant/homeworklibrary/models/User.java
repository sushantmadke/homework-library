package com.sushant.homeworklibrary.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String Name;
    private String email;
    private Role role;
    @OneToMany(mappedBy = "user")
    private List<Homework> homeworkList;

}
