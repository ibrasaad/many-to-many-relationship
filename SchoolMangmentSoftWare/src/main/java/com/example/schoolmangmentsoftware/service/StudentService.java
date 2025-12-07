package com.example.schoolmangmentsoftware.service;

import com.example.schoolmangmentsoftware.apiresponse.ApiException;
import com.example.schoolmangmentsoftware.model.Student;
import com.example.schoolmangmentsoftware.repostiory.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {


    private final StudentRepository studentRepository;


    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public void addStudent(Student student){
       Student student1 =  studentRepository.findStudentByEmail(student.getEmail());
       if(student1 != null){
           throw new ApiException("Email Already Exsits");
       }
       studentRepository.save(student);


    }


    public void updateStudent(Integer student_id , Student student){
       Student oldstudent = studentRepository.findStudentById(student_id);

       if(oldstudent == null){
           throw new ApiException("Student Not Found ");
       }

       oldstudent.setName(student.getName());
       oldstudent.setMajor(student.getMajor());
       oldstudent.setEmail(student.getEmail());
       oldstudent.setAge(student.getAge());
       studentRepository.save(oldstudent);
    }


    public void deleteStudent(Integer student_id){
        Student student = studentRepository.findStudentById(student_id);

        if(student == null){
            throw new ApiException("Student Not found");
        }
        studentRepository.delete(student);
    }


}
