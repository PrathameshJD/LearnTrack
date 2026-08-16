package com.jadi.learntrack.service;

import com.jadi.learntrack.entity.Student;
import com.jadi.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students;

    public StudentService() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void listStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(
                    "ID: " + student.getId()
                            + ", Name: " + student.getDisplayName()
                            + ", Batch: " + student.getBatch()
                            + ", Active: " + student.isActive()
            );
        }
    }

    public Student findStudentById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        throw new EntityNotFoundException(
                "Student with ID " + id + " not found."
        );
    }

    public void deactivateStudent(int id) {

        Student student = findStudentById(id);

        student.deactivate();
    }

    public void updateStudent(
            int id,
            String firstName,
            String lastName,
            String email,
            String batch
    ) {

        Student student = findStudentById(id);

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }

    public void removeStudent(int id) {
        deactivateStudent(id);
    }
}