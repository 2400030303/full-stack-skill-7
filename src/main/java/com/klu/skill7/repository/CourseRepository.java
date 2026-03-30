package com.klu.skill7.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.skill7.model.Course;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {

    List<Course> findByTitleContaining(String title);

}