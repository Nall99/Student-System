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

    public StudentModel register(StudentModel studentModel){
        return this.studentRepository.save(studentModel);
    }

    public StudentModel update(Long id, StudentModel updateStudentModel){
        Optional<StudentModel> student = this.studentRepository.findById(id);
        if (student.isPresent()){
            updateStudentModel.setId(id);
            return this.studentRepository.save(updateStudentModel);
        }
        return null;
    }

    public String delete(Long id){
        Optional<StudentModel> student = this.studentRepository.findById(id);
        if (student.isPresent()){
            this.studentRepository.delete((student.get()));
            return "Student deleted succelly!!";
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
