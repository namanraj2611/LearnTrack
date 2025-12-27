package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {

    private CourseRepository repository;

    public CourseService() {
        this.repository = new CourseRepository();
    }

    public void addCourse(String name, String description, int duration) {
        repository.add(new Course(IdGenerator.nextCourseId(), name, description, duration));
    }

    public void listCourses() {
        for (Course course : repository.findAll()) {
            System.out.println(course.getId() + " ~ " + course.getCourseName() + " ~ Active: " + course.isActive());
        }
    }

    public void deactivateCourse(int id) throws EntityNotFoundException {
        Course course = repository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course not found: " + id);
        }
        course.deactivate();
    }
}
