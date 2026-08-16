# LearnTrack

LearnTrack is a console-based Student & Course Management System built using Core Java.

The application allows administrators to manage:

- Students
- Courses
- Enrollments

All data is stored in memory using Java collections. No external database is used.

---

## Features

### Student Management

- Add a new student
- View all students
- Search student by ID
- Update student details
- Activate/deactivate students

### Course Management

- Add a new course
- View all courses
- Search course by ID
- Update course details
- Activate/deactivate courses

### Enrollment Management

- Enroll a student in a course
- View enrollments for a student
- Complete an enrollment
- Cancel an enrollment
- Prevent enrollment of inactive students/courses
- Prevent duplicate active enrollments

---

## Technologies Used

- Java
- JDK
- ArrayList
- Java OOP
- Exception Handling
- Java Enums
- LocalDate
- Scanner
- Git
- GitHub

---

## Java Concepts Demonstrated

This project was created to practice fundamental Java concepts:

- Classes and objects
- Constructors
- Constructor overloading
- Encapsulation
- Inheritance
- Method overriding
- Runtime polymorphism
- `super`
- `static`
- Packages
- Access modifiers
- ArrayList
- Loops
- Conditional statements
- Switch statements
- Exception handling
- Custom exceptions

---

## Project Structure

```text
src/
└── com/jadi/learntrack/
│
├── entity/
│ ├── Person.java
│ ├── Student.java
│ ├── Course.java
│ ├── Enrollment.java
│ └── EnrollmentStatus.java
│
├── service/
│ ├── StudentService.java
│ ├── CourseService.java
│ └── EnrollmentService.java
│
├── exception/
│ ├── EntityNotFoundException.java
│ └── InvalidInputException.java
│
├── util/
│ ├── IdGenerator.java
│ └── InputValidator.java
│
└── ui/
└── Main.java
```
---

## Class Diagram

```mermaid
classDiagram

Person <|-- Student

Enrollment --> Student : studentId
Enrollment --> Course : courseId
Enrollment --> EnrollmentStatus

StudentService --> Student
CourseService --> Course

EnrollmentService --> Enrollment
EnrollmentService --> StudentService
EnrollmentService --> CourseService

class Person {
-int id
-String firstName
-String lastName
-String email
+getDisplayName()
}

class Student {
-String batch
-boolean active
+getBatch()
+setBatch(String)
+isActive()
+setActive(boolean)
+activate()
+deactivate()
+getDisplayName()
}

class Course {
-int id
-String courseName
-String description
-int durationInWeeks
-boolean active
+getCourseName()
+setCourseName(String)
+getDescription()
+setDescription(String)
+getDurationInWeeks()
+setDurationInWeeks(int)
+isActive()
+activate()
+deactivate()
}

class Enrollment {
-int id
-int studentId
-int courseId
-LocalDate enrollmentDate
-EnrollmentStatus status
+markCompleted()
+cancel()
}

class EnrollmentStatus {
<<enumeration>>
ACTIVE
COMPLETED
CANCELLED
}

class StudentService {
-List~Student~ students
+addStudent(Student)
+listStudents()
+findStudentById(int)
+updateStudent(...)
+deactivateStudent(int)
+removeStudent(int)
}

class CourseService {
-List~Course~ courses
+addCourse(Course)
+listCourses()
+findCourseById(int)
+updateCourse(...)
+activateCourse(int)
+deactivateCourse(int)
}

class EnrollmentService {
-List~Enrollment~ enrollments
-StudentService studentService
-CourseService courseService
+enrollStudent(int, int)
+listEnrollmentsForStudent(int)
+completeEnrollment(int)
+cancelEnrollment(int)
}

class IdGenerator {
-static int studentIdCounter
-static int courseIdCounter
-static int enrollmentIdCounter
+static getNextStudentId()
+static getNextCourseId()
+static getNextEnrollmentId()
}

class EntityNotFoundException
class InvalidInputException

```
---

## How to Run

### Prerequisites

LearnTrack requires:

- JDK 17 or later
- IntelliJ IDEA or another Java IDE
- Git (only required if cloning the repository)

Verify your Java installation:

java -version

Verify the Java compiler:

javac -version

---

### Running from IntelliJ IDEA

1. Open the LearnTrack project in IntelliJ IDEA.
2. Make sure the project SDK is configured to JDK 17.
3. Navigate to:

src/com/jadi/learntrack/ui/Main.java

4. Right-click Main.java.
5. Select "Run 'Main.main()'".

The LearnTrack console menu should appear:

=================================
LEARNTRACK
=================================
1. Student Management
2. Course Management
3. Enrollment Management
0. Exit

Enter your choice:

---

### Running from the Terminal

From the root directory of the project, compile all Java source files:

javac -d out $(find src -name "*.java")

Then run the application:

java -cp out com.jadi.learntrack.ui.Main

### Windows

If the `find` command is not available on Windows, the project can be run directly from IntelliJ IDEA or compiled using another Java IDE.

---


### Data Storage

LearnTrack currently uses in-memory storage using Java `ArrayList`.

StudentService -->
ArrayList<Student>

CourseService -->
ArrayList<Course>

EnrollmentService -->
ArrayList<Enrollment>

No database or external storage is used.

All data is lost when the application terminates.

---

## Testing

The application was tested using a clean compilation from the terminal to verify that it can be built independently of the IDE.

The following workflows were tested:

- Adding and viewing students
- Searching students by ID
- Updating student details
- Activating and deactivating students
- Adding and viewing courses
- Searching courses by ID
- Updating course details
- Activating and deactivating courses
- Enrolling students in courses
- Viewing student enrollments
- Completing enrollments
- Cancelling enrollments
- Preventing enrollment of inactive students
- Preventing enrollment in inactive courses
- Preventing duplicate active enrollments
- Handling non-existent student and course IDs
- Handling invalid numeric input
- Gracefully handling application-specific exceptions

The project was successfully compiled and executed from the terminal using JDK 17.