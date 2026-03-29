package com._AML3A.Rest_Api.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com._AML3A.Rest_Api.Repository.StudentRepository;
import com._AML3A.Rest_Api.model.Student;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    // GET ALL STUDENTS
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // CREATE STUDENT
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // GET STUDENT BY ID
    @SuppressWarnings("deprecation")
    public Student getStudentById(int id) {
        return repository.getById(id);
    }

    // UPDATE STUDENT
    public Student updateStudent(int id, Student studentDetails) {

        Student student = repository.findById(id).orElse(null);

        if (student != null) {
            student.setName(studentDetails.getName());
            student.setCourse(studentDetails.getCourse());

            return repository.save(student);
        }

        return null;
    }

    // DELETE STUDENT
    public String deleteStudent(int id) {
        repository.deleteById(id);
        return "Student deleted with id: " + id;
    }
}