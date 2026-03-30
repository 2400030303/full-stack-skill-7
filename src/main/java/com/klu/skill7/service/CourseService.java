package com.klu.skill7.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.skill7.repository.CourseRepository;
import com.klu.skill7.model.Course;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repository;

    public Course addCourse(Course course) {
        return repository.save(course);
    }

    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    public Optional<Course> getCourse(int id) {
        return repository.findById(id);
    }

    public Course updateCourse(Course course) {
        return repository.save(course);
    }

    public void deleteCourse(int id) {
        repository.deleteById(id);
    }

    public List<Course> searchCourse(String title) {
        return repository.findByTitleContaining(title);
    }
}