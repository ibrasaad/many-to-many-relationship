package com.example.schoolmangmentsoftware.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;
@NoArgsConstructor
@Setter
@Getter
@Entity
public class Student {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

@NotEmpty(message = "Name should be not Empty")
private String name;

@NotNull(message = "Age Cant be null")
private Integer age;

@NotEmpty(message = "Email should be not Empty")
@Email(message = "Email should be valid")
private String email;
@NotEmpty(message = "major should be not Empty")
private String major;

@ManyToMany (mappedBy = "students")
@JsonIgnore
private Set<Course> courses;




}
