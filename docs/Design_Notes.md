# LearnTrack - Design Notes

## 1. Why did we use ArrayList instead of an Array?

LearnTrack uses `ArrayList` to store Students, Courses, and Enrollments.

An array has a fixed size. For example:

    Student[] students = new Student[10];

This array can store only 10 Student objects unless a new larger array is created.

In LearnTrack, the number of students, courses, and enrollments is not known when the application starts. Therefore, `ArrayList` is more suitable because it can dynamically grow as new objects are added.

For example:

    ArrayList<Student> students = new ArrayList<>();

The project uses:

    StudentService
        |
        +-- ArrayList<Student>

    CourseService
        |
        +-- ArrayList<Course>

    EnrollmentService
        |
        +-- ArrayList<Enrollment>

Therefore, `ArrayList` provides more flexibility for this application than a fixed-size array.

---

## 2. Where did we use static members and why?

Static members are used in the `IdGenerator` utility class.

The class contains static ID counters such as:

    private static int studentIdCounter;
    private static int courseIdCounter;
    private static int enrollmentIdCounter;

The counters are static because there should be only one shared counter for each type of entity.

For example, when a new student is created, the application calls:

    IdGenerator.getNextStudentId();

The method is also static because it does not depend on a particular `IdGenerator` object.

This means we can call:

    IdGenerator.getNextStudentId();

directly without creating an object like:

    IdGenerator generator = new IdGenerator();

`InputValidator` also contains static methods because the validation operations do not require object-specific data.

For example:

    InputValidator.parseInt(input);

Using static methods in these utility classes keeps their usage simple and avoids creating unnecessary objects.

---

## 3. Where did we use inheritance?

Inheritance is used between the `Person` and `Student` classes.

The relationship is:

    Person
       |
       | extends
       v
    Student

`Person` is the parent class and contains common information:

    id
    firstName
    lastName
    email

`Student` extends `Person` and adds student-specific information:

    batch
    active

This allows `Student` to reuse the fields and methods defined in `Person` instead of duplicating them.

The Student constructor uses `super()` to initialize the parent class:

    super(id, firstName, lastName, email);

---

## 4. What did we gain from inheritance?

Inheritance provides code reuse and represents an "is-a" relationship.

A Student is a Person, so it makes sense for Student to inherit common Person properties and behavior.

Without inheritance, we would need to duplicate these fields in Student:

    id
    firstName
    lastName
    email

With inheritance, they are defined once in `Person` and reused by `Student`.

Inheritance also allows method overriding.

The `Person` class provides:

    getDisplayName()

The `Student` class overrides this method:

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Student)";
    }

This allows Student to provide specialized behavior while still reusing the implementation from Person.

---

## 5. Encapsulation

The entity classes use private fields and public getters and setters.

For example:

    private String firstName;

The field is not directly accessible from outside the class.

Instead, it can be accessed through:

    public String getFirstName()

and modified through:

    public void setFirstName(String firstName)

This keeps the internal state of the objects protected and demonstrates encapsulation.

---

## 6. Separation of Responsibilities

The project separates responsibilities between different packages.

### Entity

The `entity` package contains the application's main data objects:

    Person
    Student
    Course
    Enrollment
    EnrollmentStatus

### Service

The `service` package contains application logic:

    StudentService
    CourseService
    EnrollmentService

### UI

The `ui` package contains:

    Main

`Main` is responsible for displaying menus, reading input, and calling service methods.

### Utility

The `util` package contains reusable helper functionality:

    IdGenerator
    InputValidator

### Exception

The `exception` package contains custom exceptions:

    EntityNotFoundException
    InvalidInputException

This separation keeps the application organized and makes each class responsible for a specific purpose.

---

## 7. Summary

The main design decisions in LearnTrack were made to keep the project simple while demonstrating Core Java fundamentals.

- `ArrayList` is used because the number of entities can change dynamically.
- `static` is used for shared ID counters and stateless utility methods.
- Inheritance is used between `Person` and `Student` to reuse common properties and behavior.
- Encapsulation protects entity data through private fields and public methods.
- Separate entity, service, UI, utility, and exception packages keep responsibilities organized.