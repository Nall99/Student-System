package com.example.system.services;

import com.example.system.dtos.StudentDto;
import com.example.system.models.StudentModel;
import com.example.system.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public String register(StudentModel studentModel){
        this.studentRepository.save(studentModel);
        return "Student registered!";
    }

    public String update(Long id, StudentModel updateStudentModel){
        Optional<StudentModel> student = this.studentRepository.findById(id);
        if (student.isPresent()){
            updateStudentModel.setId(id);
            this.studentRepository.save(updateStudentModel);
            return "Student updated!";
        }
        return null;
    }

    public String delete(Long id){
        Optional<StudentModel> student = this.studentRepository.findById(id);
        if (student.isPresent()){
            this.studentRepository.delete((student.get()));
            return "Student deleted successfully!";
        }
        return null;
    }
    public List<StudentDto> listStudents(){
            List<StudentModel> students = this.studentRepository.findAll();
        return students.stream()
                .map(StudentDto::fromModel)
                .collect(Collectors.toList());
    }
    public StudentDto getStudent(Long id){
        Optional<StudentModel> student = this.studentRepository.findById(id);
        return student.map(StudentDto::fromModel).orElse(null);
    }


}
