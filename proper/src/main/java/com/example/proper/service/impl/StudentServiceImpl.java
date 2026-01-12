package com.example.proper.service.impl;

import com.example.proper.dto.AddStudentRequestDto;
import com.example.proper.dto.StudentDto;
import com.example.proper.entity.Student;
import com.example.proper.repository.StudentRepository;
import com.example.proper.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final org.modelmapper.ModelMapper modelMapper;

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with this id"));
        StudentDto studentDto = modelMapper.map(student,StudentDto.class);
        return studentDto;
    }

    @Override
    public List<StudentDto> getAllStudent(){
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtoList = students.stream().map(student-> new StudentDto(student.getId(),student.getEmail(),student.getEmail())).toList();
        return studentDtoList;
    }

    @Override
    public String getEmailById(Long id){
        return studentRepository.findById(id).map(student -> student.getEmail() ).orElseThrow(()->new IllegalArgumentException("No Student found")).toString();
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto,Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
      if(!studentRepository.existsById(id)){
          throw new IllegalArgumentException("Student doesnot exists by id: "+id);
      }
      studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("No id found of such type"));
        modelMapper.map(addStudentRequestDto, student);
        student = studentRepository.save(student);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("NO Student found of such id."));
        updates.forEach((key,value)->{
        switch (key){
            case "email":student.setEmail((String) value);
                break;
            case "name": student.setName((String) value);
                break;
            default:
                new IllegalArgumentException("Enter the correct key value pair.");
        }
        }
        );
        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent,StudentDto.class);
    }


}
