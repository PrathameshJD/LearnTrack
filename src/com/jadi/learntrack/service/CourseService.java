package com.jadi.learntrack.service;

import com.jadi.learntrack.entity.Course;
import com.jadi.learntrack.exception.EntityNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courses;

    public CourseService() {
        courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void listCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courses) {
            System.out.println(
                    "ID: " + course.getId()
                            + ", Name: " + course.getCourseName()
                            + ", Duration: " + course.getDurationInWeeks() + " weeks"
                            + ", Active: " + course.isActive()
            );
        }
    }

    public Course findCourseById(int id) {

        for (Course course : courses) {

            if (course.getId() == id) {
                return course;
            }
        }

        throw new EntityNotFoundException(
                "Course with ID " + id + " not found."
        );
    }

    public void activateCourse(int id) {

        Course course = findCourseById(id);

        course.activate();
    }

    public void deactivateCourse(int id) {

        Course course = findCourseById(id);

        course.deactivate();
    }

    public void updateCourse(
            int id,
            String courseName,
            String description,
            int durationInWeeks
    ) {

        Course course = findCourseById(id);

        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);
    }

}