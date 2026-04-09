package com.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.student.entity.Student;
import com.student.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student save(Student s){
        return repo.save(s);
    }

    public List<Student> getAll(){
        return repo.findAll();
    }

    public Student getById(int id){
        return repo.findById(id).orElse(null);
    }

    public Student update(int id, Student s){
        s.setId(id);
        return repo.save(s);
    }

    public void delete(int id){
        repo.deleteById(id);
    }
}