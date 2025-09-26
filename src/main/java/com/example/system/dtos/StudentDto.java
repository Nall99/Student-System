package com.example.system.dtos;

import com.example.system.models.StudentModel;

import java.util.HashMap;
import java.util.Map;

public record StudentDto(Long id,
                         String name,
                         Float grades,
                         Character firstNonRepeatingLetter
) {

    public static StudentDto fromModel(StudentModel student){
        return new StudentDto(
                student.getId(),
                student.getName(),
                student.getGrade(),
                calculateFirstNonRepeatingLetter(student.getName())
        );
    }

    private static Character calculateFirstNonRepeatingLetter(String name){
        name = name.toLowerCase();
        Map<Character, Integer> freq = new HashMap();
        for (char c : name.toCharArray()){
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        for (char c : name.toCharArray()){
            if (freq.get(c) == 1){
                return c;
            }
        }
        return '_';
    }

}
