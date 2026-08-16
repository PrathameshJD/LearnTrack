package com.jadi.learntrack.service;

import com.jadi.learntrack.entity.Course;
import com.jadi.learntrack.entity.Enrollment;
import com.jadi.learntrack.entity.EnrollmentStatus;
import com.jadi.learntrack.entity.Student;
import com.jadi.learntrack.exception.InvalidInputException;
import com.jadi.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollments;
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(
            StudentService studentService,
            CourseService courseService
    ) {
        this.studentService = studentService;
        this.courseService = courseService;
        this.enrollments = new ArrayList<>();
    }

    public Enrollment enrollStudent(int studentId, int courseId) {

        Student student = studentService.findStudentById(studentId);

        if (!student.isActive()) {
            throw new InvalidInputException(
                    "Student with ID " + studentId + " is inactive."
            );
        }

        Course course = courseService.findCourseById(courseId);

        if (!course.isActive()) {
            throw new InvalidInputException(
                    "Course with ID " + courseId + " is inactive."
            );
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId,
                LocalDate.now(),
                EnrollmentStatus.ACTIVE
        );

        enrollments.add(enrollment);

        return enrollment;
    }

    public void listEnrollmentsForStudent(int studentId) {

        boolean found = false;

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudentId() == studentId) {

                System.out.println(
                        "Enrollment ID: " + enrollment.getId()
                                + ", Course ID: " + enrollment.getCourseId()
                                + ", Date: " + enrollment.getEnrollmentDate()
                                + ", Status: " + enrollment.getStatus()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No enrollments found for this student.");
        }
    }

    public boolean completeEnrollment(int enrollmentId) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId() == enrollmentId) {
                enrollment.markCompleted();
                return true;
            }
        }

        return false;
    }

    public boolean cancelEnrollment(int enrollmentId) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId() == enrollmentId) {
                enrollment.cancel();
                return true;
            }
        }

        return false;
    }
}