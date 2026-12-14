package com.ravi.GlobalException.controller;

import com.ravi.GlobalException.dto.CreateStudentRequestDto;
import com.ravi.GlobalException.dto.CreateStudentResponseDto;;
import com.ravi.GlobalException.dto.UpdateStudentRequestDto;
import com.ravi.GlobalException.dto.UpdateStudentResponseDto;
import com.ravi.GlobalException.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {


    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto createStudentRequestDto) {
        CreateStudentResponseDto responseDto = studentService.createStudent(createStudentRequestDto);

        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@PathVariable Long id) {
        CreateStudentResponseDto studentResponse = studentService.getStudent(id);
        // Exception are handled by global Exception handler in service layer
        return ResponseEntity.ok(studentResponse);

    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent() {
        List<CreateStudentResponseDto> studentList = studentService.getAll();
        return ResponseEntity.ok(studentList);
    }

    @PutMapping
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestParam Long id, @RequestBody UpdateStudentRequestDto requestDto) {
        UpdateStudentResponseDto studentResponse = studentService.updateStudent(id, requestDto);
        return ResponseEntity.ok(studentResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.status(204).build();
    }

    @PatchMapping("/delete-Soft")
    public ResponseEntity<String> deleteStudentSoftlt(@RequestParam Long id) {
        studentService.deleteStudentSoftly(id);
        return ResponseEntity.status(204).build();
    }


}
