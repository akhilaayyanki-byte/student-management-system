package com.akhila.studentapi;

import org.springframework.stereotype.Service;

import java.util.List;

import com.akhila.studentapi.exception.StudentNotFoundException;
@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }
    public List<Student> getAllStudents() {
        return repository.findAll();
    }
    public Student getStudentById(Long id){
        return repository.findById(id).orElseThrow(() ->new StudentNotFoundException("Student not found"));
    }
    public void deleteStudent(Long id){
        repository.deleteById(id);
    }
    public Student updateStudent(Long id, Student updatedStudent) {

        Student existing = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));

        existing.setName(updatedStudent.getName());
        existing.setAge(updatedStudent.getAge());

        return repository.save(existing);
    }
}
