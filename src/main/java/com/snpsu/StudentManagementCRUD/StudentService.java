package com.snpsu.StudentManagementCRUD;
import org.springframework.stereotype.Service;

import java.util.List;

//
@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }
    public List<Student> getAll(){
        return repo.findAll(); // Same as --> SELECT * FROM student;
    }
    public Student getById(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
    }
    // This method will save the student into the database
    public void save(Student student){
        repo.save(student);
    }
    // This method will delete a student based on his/her id
    public void delete(Long id){
        repo.deleteById(id);
    }
}
