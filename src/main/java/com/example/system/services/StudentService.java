package com.example.system.services;

import com.example.system.models.StudentModel;
import com.example.system.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    public List<StudentModel> listStudents(){
        return this.studentRepository.findAll();
    }
    public StudentModel getStudent(Long id){
        Optional<StudentModel> student = this.studentRepository.findById(id);
        return student.orElse(null);
    }
}
