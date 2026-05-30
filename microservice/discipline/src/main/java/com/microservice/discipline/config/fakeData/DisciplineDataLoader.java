package com.microservice.discipline.config.fakeData;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import com.microservice.discipline.model.Discipline;
import com.microservice.discipline.repository.DisciplineRepository;
import com.microservice.discipline.service.DisciplineService;
import com.microservice.discipline.service.courseServices.CourseService;
import com.github.javafaker.Faker;

import com.microservice.discipline.model.CourseReference;
import java.util.List;

@Configuration
public class DisciplineDataLoader {
    @Bean
    CommandLineRunner loaddisciplinesData(
            DisciplineRepository disciplineRepository, 
            DisciplineService disciplineService,
            CourseService courseService
    ) {
        return args -> {
            if (disciplineRepository.count() == 0) {
                List<CourseReference> courses = courseService.listAllCourses();
                Faker faker = new Faker();

                for (CourseReference course : courses) {
                    for (int i = 0; i < 2; i++) {
                        Discipline discipline = new Discipline();
                        discipline.setName(faker.educator().course());
                        discipline.setCourseId(course.id());
                        discipline.setAcademicHours(faker.number().numberBetween(20, 100));
                        disciplineRepository.save(discipline);
                    }
                }
                System.out.println("✅ Discipline seed data created");
            }
        };
    }
}