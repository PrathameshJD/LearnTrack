package com.jadi.learntrack.ui;

import com.jadi.learntrack.entity.Course;
import com.jadi.learntrack.entity.Enrollment;
import com.jadi.learntrack.entity.Student;
import com.jadi.learntrack.exception.EntityNotFoundException;
import com.jadi.learntrack.exception.InvalidInputException;
import com.jadi.learntrack.service.CourseService;
import com.jadi.learntrack.service.EnrollmentService;
import com.jadi.learntrack.service.StudentService;
import com.jadi.learntrack.util.IdGenerator;
import com.jadi.learntrack.util.InputValidator;

import java.util.Scanner;

public class Main {
    private static void studentMenu(
            Scanner scanner,
            StudentService studentService
    ) {

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("       STUDENT MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("0. Back");

            System.out.print("Enter your choice: ");

            try {

                int choice =
                        InputValidator.parseInt(
                                scanner.nextLine()
                        );

                switch (choice) {

                    case 1:

                        System.out.print("Enter first name: ");
                        String firstName =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter last name: ");
                        String lastName =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter email: ");
                        String email =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter batch: ");
                        String batch =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        int studentId =
                                IdGenerator.getNextStudentId();

                        Student student = new Student(
                                studentId,
                                firstName,
                                lastName,
                                email,
                                batch,
                                true
                        );

                        studentService.addStudent(student);

                        System.out.println(
                                "Student added successfully!"
                        );

                        System.out.println(
                                "Student ID: " + studentId
                        );

                        break;

                    case 2:

                        studentService.listStudents();

                        break;

                    case 3:

                        System.out.print("Enter student ID: ");

                        studentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        student =
                                studentService.findStudentById(
                                        studentId
                                );

                        System.out.println(
                                "ID: " + student.getId()
                        );

                        System.out.println(
                                "Name: " + student.getDisplayName()
                        );

                        System.out.println(
                                "Email: " + student.getEmail()
                        );

                        System.out.println(
                                "Batch: " + student.getBatch()
                        );

                        System.out.println(
                                "Active: " + student.isActive()
                        );

                        break;

                    case 4:

                        System.out.print("Enter student ID: ");

                        studentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        student =
                                studentService.findStudentById(
                                        studentId
                                );

                        System.out.print("Enter first name: ");
                        firstName =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter last name: ");
                        lastName =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter email: ");
                        email =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter batch: ");
                        batch =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        studentService.updateStudent(
                                studentId,
                                firstName,
                                lastName,
                                email,
                                batch
                        );

                        System.out.println(
                                "Student updated successfully!"
                        );

                        break;

                    case 5:

                        System.out.print("Enter student ID: ");

                        studentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        studentService.deactivateStudent(
                                studentId
                        );

                        System.out.println(
                                "Student deactivated successfully!"
                        );

                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid option."
                        );
                }

            } catch (EntityNotFoundException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    private static void courseMenu(
            Scanner scanner,
            CourseService courseService
    ) {

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("        COURSE MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Update Course");
            System.out.println("5. Deactivate Course");
            System.out.println("6. Activate Course");
            System.out.println("0. Back");

            System.out.print("Enter your choice: ");

            try {

                int choice =
                        InputValidator.parseInt(
                                scanner.nextLine()
                        );

                switch (choice) {

                    case 1:

                        System.out.print("Enter course name: ");
                        String courseName =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter description: ");
                        String description =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter duration in weeks: ");
                        int durationInWeeks =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        int courseId =
                                IdGenerator.getNextCourseId();

                        Course course = new Course(
                                courseId,
                                courseName,
                                description,
                                durationInWeeks,
                                true
                        );

                        courseService.addCourse(course);

                        System.out.println(
                                "Course added successfully!"
                        );

                        System.out.println(
                                "Course ID: " + courseId
                        );

                        break;

                    case 2:

                        courseService.listCourses();

                        break;

                    case 3:

                        System.out.print("Enter course ID: ");

                        courseId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        course =
                                courseService.findCourseById(courseId);

                        System.out.println(
                                "ID: " + course.getId()
                        );

                        System.out.println(
                                "Name: " + course.getCourseName()
                        );

                        System.out.println(
                                "Description: " + course.getDescription()
                        );

                        System.out.println(
                                "Duration: "
                                        + course.getDurationInWeeks()
                                        + " weeks"
                        );

                        System.out.println(
                                "Active: " + course.isActive()
                        );

                        break;

                    case 4:

                        System.out.print("Enter course ID: ");

                        courseId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        course =
                                courseService.findCourseById(courseId);

                        System.out.print("Enter course name: ");
                        courseName =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter description: ");
                        description =
                                InputValidator.requireNonEmpty(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter duration in weeks: ");
                        durationInWeeks =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        courseService.updateCourse(
                                courseId,
                                courseName,
                                description,
                                durationInWeeks
                        );

                        System.out.println(
                                "Course updated successfully!"
                        );

                        break;

                    case 5:

                        System.out.print("Enter course ID: ");

                        courseId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        courseService.deactivateCourse(courseId);

                        System.out.println(
                                "Course deactivated successfully!"
                        );

                        break;

                    case 6:

                        System.out.print("Enter course ID: ");

                        courseId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        courseService.activateCourse(courseId);

                        System.out.println(
                                "Course activated successfully!"
                        );

                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid option."
                        );
                }

            } catch (EntityNotFoundException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    private static void enrollmentMenu(
            Scanner scanner,
            EnrollmentService enrollmentService
    ) {

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("      ENROLLMENT MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Enroll Student");
            System.out.println("2. View Student Enrollments");
            System.out.println("3. Complete Enrollment");
            System.out.println("4. Cancel Enrollment");
            System.out.println("0. Back");

            System.out.print("Enter your choice: ");

            try {

                int choice =
                        InputValidator.parseInt(
                                scanner.nextLine()
                        );

                switch (choice) {

                    case 1:

                        System.out.print("Enter student ID: ");

                        int studentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        System.out.print("Enter course ID: ");

                        int courseId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        Enrollment enrollment =
                                enrollmentService.enrollStudent(
                                        studentId,
                                        courseId
                                );

                        if (enrollment == null) {

                            System.out.println(
                                    "Enrollment failed. "
                                            + "Student or course may be inactive."
                            );

                        } else {

                            System.out.println(
                                    "Student enrolled successfully!"
                            );

                            System.out.println(
                                    "Enrollment ID: "
                                            + enrollment.getId()
                            );

                            System.out.println(
                                    "Status: "
                                            + enrollment.getStatus()
                            );
                        }

                        break;

                    case 2:

                        System.out.print("Enter student ID: ");

                        studentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        enrollmentService.listEnrollmentsForStudent(
                                studentId
                        );

                        break;

                    case 3:

                        System.out.print("Enter enrollment ID: ");

                        int enrollmentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        boolean completed =
                                enrollmentService.completeEnrollment(
                                        enrollmentId
                                );

                        if (completed) {

                            System.out.println(
                                    "Enrollment marked as completed."
                            );

                        } else {

                            System.out.println(
                                    "Enrollment not found."
                            );
                        }

                        break;

                    case 4:

                        System.out.print("Enter enrollment ID: ");

                        enrollmentId =
                                InputValidator.parseInt(
                                        scanner.nextLine()
                                );

                        boolean cancelled =
                                enrollmentService.cancelEnrollment(
                                        enrollmentId
                                );

                        if (cancelled) {

                            System.out.println(
                                    "Enrollment cancelled."
                            );

                        } else {

                            System.out.println(
                                    "Enrollment not found."
                            );
                        }

                        break;

                    case 0:
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid option."
                        );
                }

            } catch (EntityNotFoundException e) {

                System.out.println(

                        "Error: " + e.getMessage()

                );

            } catch (InvalidInputException e) {

                System.out.println(

                        "Error: " + e.getMessage()

                );

            } catch (IllegalArgumentException e) {

                System.out.println(

                        "Error: " + e.getMessage()
                );
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();

        CourseService courseService = new CourseService();

        EnrollmentService enrollmentService =
                new EnrollmentService(
                        studentService,
                        courseService
                );

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("          LEARNTRACK");
            System.out.println("=================================");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            try {

                String input = scanner.nextLine();

                int choice =
                        InputValidator.parseInt(input);

                switch (choice) {

                    case 1:
                        studentMenu(scanner, studentService);
                        break;

                    case 2:
                        courseMenu(scanner, courseService);
                        break;

                    case 3:
                        enrollmentMenu(scanner, enrollmentService);
                        break;

                    case 0:
                        running = false;
                        System.out.println(
                                "Thank you for using LearnTrack!"
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid option. Please try again."
                        );
                }

            } catch (IllegalArgumentException e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }

        scanner.close();
    }
}