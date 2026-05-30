package com.university.monolith.config.fakeData;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import com.university.monolith.model.Course;
import com.university.monolith.repository.CourseRepository;
import com.university.monolith.service.CourseService;
import com.github.javafaker.Faker;

@Configuration
public class CourseDataLoader {
    @Bean
    CommandLineRunner loadCourseData(CourseRepository courseRepository, CourseService courseService) {
        return args -> {
            if (courseRepository.count() == 0) {
                Faker faker = new Faker();
                for (int i = 0; i < 3; i++) {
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
