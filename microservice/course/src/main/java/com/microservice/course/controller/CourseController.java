package com.microservice.course.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.microservice.course.service.CourseService;
import com.microservice.course.model.Course;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping(value = { "/api/courses", "/api/course" })
public class CourseController {
    private final CourseService service;

    public CourseController(CourseService courseService) {
        this.service = courseService;
    }

    @GetMapping
    public List<Course> findAll() {
        return service.findAllCourses();
    }

    @GetMapping("/example")
    public Course example() {
        Course sample = new Course();
        sample.setName("Computer Science 101");
        sample.setAcademicHours(60);
        sample.setActive(true);
        return sample;
    }

    @PostMapping
    public Course save(@RequestBody Course course) {
        return service.saveCourse(course);
    }

    @PutMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody Course course) {
        return service.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteByIdCourse(id);
    }
}
