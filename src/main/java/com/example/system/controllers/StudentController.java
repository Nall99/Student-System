package com.example.system.controllers;

import com.example.system.dtos.StudentDto;
import com.example.system.models.StudentModel;
import com.example.system.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.lang.Long;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/")
    public ResponseEntity<String> register(@RequestBody StudentModel studentModel){
        try{
            if (studentModel.getGrade() > 10 || studentModel.getGrade() < 0){
                return new ResponseEntity<>("The student's grade must be between 0 and 10", HttpStatus.BAD_REQUEST);
            }
            String message = this.studentService.register(studentModel);
            return new ResponseEntity<String>(message, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, @RequestBody StudentModel studentModel){
        try{
            if (studentModel.getGrade() > 10 || studentModel.getGrade() < 0){
                return new ResponseEntity<>("The student's grade must be between 0 and 10", HttpStatus.BAD_REQUEST);
            }
            String message = this.studentService.update(id, studentModel);
            return new ResponseEntity<String>(message, HttpStatus.OK);
        } catch (Exception e){
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        try {
            String message = this.studentService.delete(id);
            return new ResponseEntity<String>(message, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/")
    public ResponseEntity<List<StudentDto>> getStudents(){
        try {
            List<StudentDto> students = this.studentService.listStudents();
            return new ResponseEntity<List<StudentDto>>(students, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudent(@PathVariable Long id){
        try{
            StudentDto student = this.studentService.getStudent(id);
            return new ResponseEntity<>(student, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
}
