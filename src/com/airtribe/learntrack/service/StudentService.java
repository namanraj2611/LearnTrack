package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentService {

    private StudentRepository repository;

    public StudentService() {
        this.repository = new StudentRepository();
    }

    public void addStudent(String firstName, String lastName, String batch) {
        Student student = new Student(IdGenerator.nextStudentId(), firstName, lastName, batch);
        repository.add(student);
    }

    public void listStudents() {
        for (Student student : repository.findAll()) {
            System.out.println(student.getId() + " ~ " + student.getDisplayName() + " ~ Active: " + student.isActive());
        }
    }

    public Student searchById(int id) throws EntityNotFoundException {
        Student student = repository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student not found with Id: " + id);
        }
        return student;
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student deactivatedStudent = searchById(id);
        deactivatedStudent.deactivate();
        System.out.println(deactivatedStudent.getDisplayName() + " ~ Student Active Status: " + deactivatedStudent.isActive());
    }
}
