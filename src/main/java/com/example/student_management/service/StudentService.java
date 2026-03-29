package com.example.student_management.service;

import com.example.student_management.model.Student;
import com.example.student_management.repository.StudentRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }
    
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    // ===============================
    // Data Structure Examples
    // ===============================

    // Array of names
    public String[] getStudentNamesArray() {

        List<Student> students = repository.findAll();
        String[] names = new String[students.size()];

        for (int i = 0; i < students.size(); i++) {
            names[i] = students.get(i).getName();
        }

        return names;
    }

    // Set of unique courses
    public Set<String> getUniqueCourses() {

        List<Student> students = repository.findAll();
        Set<String> courses = new HashSet<>();

        for (Student s : students) {
            courses.add(s.getCourse());
        }

        return courses;
    }

    // Map of id → student
    public Map<Long, Student> getStudentMap() {

        List<Student> students = repository.findAll();
        Map<Long, Student> map = new HashMap<>();

        for (Student s : students) {
            map.put(s.getId(), s);
        }

        return map;
    }

    // Queue example 
    public Queue<Student> getStudentQueue() {

        List<Student> students = repository.findAll();
        Queue<Student> queue = new LinkedList<>();

        queue.addAll(students);

        return queue;
    }

    // String manipulation example  
    public List<String> getUpperCaseNames() {

        List<Student> students = repository.findAll();
        List<String> names = new ArrayList<>();

        for (Student s : students) {
            names.add(s.getName().toUpperCase());
        }

        return names;
    }
}
