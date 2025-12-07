package com.example.schoolmangmentsoftware.controller;

import com.example.schoolmangmentsoftware.apiresponse.ApiResponse;
import com.example.schoolmangmentsoftware.model.Course;
import com.example.schoolmangmentsoftware.model.Student;
import com.example.schoolmangmentsoftware.repostiory.CourseRepository;
import com.example.schoolmangmentsoftware.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;



    @GetMapping("/get-all")
    public ResponseEntity<?>getallCourses(){

        return ResponseEntity.status(200).body(courseService.getAllCourses());

    }
    @GetMapping("/get")
    public ResponseEntity<?>getCourses(){

        return ResponseEntity.status(200).body(courseService.getCourses());

    }


    @PostMapping("/add")
    public ResponseEntity<?>addCourse(@RequestBody @Valid  Course course){
        courseService.AddCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Add successfully "));

    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?>updateCourse(@PathVariable Integer id,@RequestBody Course course ){
        courseService.updateCourse(id, course);
        return ResponseEntity.status(200).body(new ApiResponse("update successfully "));

    }


    @DeleteMapping("/delete/{course_id}")
    public ResponseEntity<?>deleteCourse(@PathVariable Integer course_id){
        courseService.deleteCourse(course_id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted successfully "));

    }
@PutMapping("/assign-course-to-teacher/{course_id}/{teacher_id}")
    public ResponseEntity<?>assignCourseForTeacher(@PathVariable Integer course_id , @PathVariable Integer teacher_id ){
    courseService.assignCourseForTeacher(course_id, teacher_id);
        return ResponseEntity.status(200).body(new ApiResponse("assigned successfully "));

    }

    @PutMapping("/assign-course-to-student/{course_id}/{student_id}")
    public ResponseEntity<?>assignCourseForStudent(@PathVariable Integer course_id , @PathVariable Integer student_id ){
        courseService.assignedCourseForStudent(course_id, student_id);
        return ResponseEntity.status(200).body(new ApiResponse("assigned successfully "));

    }



    @PutMapping("/chane-major/{student_id}/{major}")
    public ResponseEntity<?>changeMajor(@PathVariable  Integer student_id , @PathVariable String major ){
        courseService.changeMajor(student_id, major);
        return ResponseEntity.status(200).body(new ApiResponse("changed succfully successfully "));

    }




    @GetMapping("/find-student-by-course-id/{course_id}")
    public ResponseEntity<?> findStudentByCourseId(@PathVariable Integer course_id ){
        return ResponseEntity.status(200).body(courseService.findStudentByCourseId(course_id));

    }






















}
