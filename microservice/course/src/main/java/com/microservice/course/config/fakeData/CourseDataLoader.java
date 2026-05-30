package com.microservice.course.config.fakeData;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import com.microservice.course.model.Course;
import com.microservice.course.repository.CourseRepository;
import com.microservice.course.service.CourseService;
import com.github.javafaker.Faker;

@Configuration
public class CourseDataLoader {
    @Bean
    CommandLineRunner loadCoursesData(CourseRepository courseRepository, CourseService courseService) {
        return args -> {
            if (courseRepository.count() == 0) {
                Faker faker = new Faker();
                for (int i = 0; i < 10; i++) {
                    Course course = new Course();
                    course.setName(faker.educator().course());
                    course.setAcademicHours(faker.number().numberBetween(30, 120));
                    courseService.saveCourse(course);
                }
                System.out.println("✅ Course seed data created");
            }
        };
    }
}