package com.microservice.course.service;

import com.microservice.course.model.Course;
import com.microservice.course.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CourseService {
    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    public List<Course> findAllCourses() {
        return repository.findAll();
    }

    public Course saveCourse(Course course) {
        return repository.save(course);
    }

    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return repository.findById(id).map(existing -> {
            existing.setName(course.getName());
            existing.setAcademicHours(course.getAcademicHours());
            existing.setActive(course.isActive());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public void deleteByIdCourse(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
