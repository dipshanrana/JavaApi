package com.example.proper.service;

import com.example.proper.dto.AddStudentRequestDto;
import com.example.proper.dto.StudentDto;
import com.example.proper.entity.Student;

import java.util.List;
import java.util.Map;

public interface StudentService {

     StudentDto getStudentById(Long id) ;

    List<StudentDto> getAllStudent();

    String getEmailById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
