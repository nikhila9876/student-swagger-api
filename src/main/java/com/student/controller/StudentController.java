package com.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.student.entity.Student;
import com.student.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

@RestController
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentService service;

    @Operation(summary = "Add new student")
    @ApiResponse(responseCode = "200", description = "Student added successfully")
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student s){
        return service.save(s);
    }

    @Operation(summary = "Get all students")
    @GetMapping("/students")
    public List<Student> getAll(){
        return service.getAll();
    }

    @Operation(summary = "Get student by ID")
    @GetMapping("/students/{id}")
    public Student getById(@PathVariable int id){
        return service.getById(id);
    }

    @Operation(summary = "Update student")
    @PutMapping("/students/{id}")
    public Student update(@PathVariable int id, @RequestBody Student s){
        return service.update(id, s);
    }

    @Operation(summary = "Delete student")
    @DeleteMapping("/students/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "Deleted Successfully";
    }
}