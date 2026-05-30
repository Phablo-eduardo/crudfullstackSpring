package com.microservice.discipline;

import com.microservice.discipline.model.Discipline;
import com.microservice.discipline.repository.DisciplineRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DisciplineApplication {

	public static void main(String[] args) {
		SpringApplication.run(DisciplineApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadDisciplineData(DisciplineRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.saveAll(List.of(
					createDiscipline("Mathematics"),
					createDiscipline("Physics"),
					createDiscipline("Software Engineering"),
					createDiscipline("Biology"),
					createDiscipline("Chemistry")
				));
			}
		};
	}

	private Discipline createDiscipline(String name) {
		Discipline discipline = new Discipline();
		discipline.setName(name);
		return discipline;
	}

}
