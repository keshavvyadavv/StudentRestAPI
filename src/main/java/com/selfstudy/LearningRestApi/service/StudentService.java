package com.selfstudy.LearningRestApi.service;

import com.selfstudy.LearningRestApi.dto.AddStudentRequestDto;
import com.selfstudy.LearningRestApi.dto.StudentDto;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

public interface StudentService {

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartailStudent(Long id, Map<String, Object> updates);
}
