package com.microservice.gateway.controller;

import java.util.List;

import com.microservice.gateway.model.CourseReference;
import com.microservice.gateway.service.apiService.CourseService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<CourseReference> findAll() {
        return courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    public CourseReference findById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @PostMapping
    public CourseReference save(@RequestBody CourseReference course) {
        return courseService.createCourse(course);
    }

    @PutMapping("/{id}")
    public CourseReference update(@PathVariable Long id, @RequestBody CourseReference course) {
        return courseService.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }
}
