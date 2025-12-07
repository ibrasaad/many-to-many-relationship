package com.example.schoolmangmentsoftware.controller;

import com.example.schoolmangmentsoftware.apiresponse.ApiResponse;
import com.example.schoolmangmentsoftware.model.Student;
import com.example.schoolmangmentsoftware.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor

public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?>getAllStudents(){
       return ResponseEntity.status(200).body(studentService.getAllStudent());
    }

    @PostMapping("/add")
    public ResponseEntity<?>addStudents(@RequestBody @Valid Student student){
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("add Succffully"));
    }


    @PutMapping("/update/{student_id}")
    public ResponseEntity<?>updateStudents(@PathVariable Integer student_id ,@RequestBody @Valid Student student){
        studentService.updateStudent(student_id, student);
        return ResponseEntity.status(200).body(new ApiResponse("Update Succffully"));
    }


    @DeleteMapping("/delete/{student_id}")
    public ResponseEntity<?>deleteStudents(@PathVariable Integer student_id){
        studentService.deleteStudent(student_id);
        return ResponseEntity.status(200).body(new ApiResponse("delete Succffully"));
    }




}
