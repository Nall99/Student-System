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
    public ResponseEntity<StudentModel> register(@RequestBody StudentModel studentModel){
        try{
            StudentModel student = this.studentService.register(studentModel);
            return new ResponseEntity<StudentModel>(student, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentModel> update(@PathVariable Long id, @RequestBody StudentModel studentModel){
        try{
            StudentModel student = this.studentService.update(id, studentModel);

            return new ResponseEntity<StudentModel>(student, HttpStatus.OK);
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
