package com.selfstudy.LearningRestApi.service.impl;

import com.selfstudy.LearningRestApi.dto.AddStudentRequestDto;
import com.selfstudy.LearningRestApi.dto.StudentDto;
import com.selfstudy.LearningRestApi.entity.Student;
import com.selfstudy.LearningRestApi.repository.StudentRepository;
import com.selfstudy.LearningRestApi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
//@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService{
//final must if requiredArgsconstructor there
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public StudentServiceImpl(StudentRepository studentRepository,ModelMapper modelMapper){
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtoList = students
                .stream()
                .map(student->new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
        return studentDtoList;
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student no found with id" + id));
        StudentDto studentDto = modelMapper.map(student , StudentDto.class);
        return studentDto;
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto , Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student does not exists by id "+id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        modelMapper.map(addStudentRequestDto , student);

        student = studentRepository.save(student);
        return modelMapper.map(student , StudentDto.class);
    }

    @Override
    public StudentDto updatePartailStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        updates.forEach((field , value)->{
            switch (field){
                case "name" : student.setName((String)value);
                break;
                case "email" : student.setEmail((String)value);
                break;
                default:
                    throw new IllegalArgumentException("field is not supported");
            }
        });

            Student saveStudent = studentRepository.save(student);
            return modelMapper.map(saveStudent, StudentDto.class);

    }


}
