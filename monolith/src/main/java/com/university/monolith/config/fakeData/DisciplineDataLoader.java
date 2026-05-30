package com.university.monolith.config.fakeData;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;
import com.university.monolith.model.Discipline;
import com.university.monolith.repository.DisciplineRepository;
import com.university.monolith.service.DisciplineService;
import com.github.javafaker.Faker;

@Configuration
public class DisciplineDataLoader {
    @Bean
    CommandLineRunner loadDisciplineData(DisciplineRepository disciplineRepository, DisciplineService disciplineService) {
        return args -> {
            if (disciplineRepository.count() == 0) {
                Faker faker = new Faker();
                for (int i = 0; i < 3; i++) {
                    Discipline discipline = new Discipline();
                    discipline.setName(faker.educator().course());
                    disciplineService.saveDiscipline(discipline);
                }
                System.out.println("✅ Discipline seed data created");
            }
        };
    }
}