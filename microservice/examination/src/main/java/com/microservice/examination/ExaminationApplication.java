package com.microservice.examination;

import com.microservice.examination.model.Examination;
import com.microservice.examination.repository.ExaminationRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ExaminationApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExaminationApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadExaminationData(ExaminationRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.saveAll(List.of(
					createExamination(1L, "Calculus Midterm", "Midterm", LocalDateTime.now().plusDays(7)),
					createExamination(2L, "Physics Final", "Final", LocalDateTime.now().plusDays(14)),
					createExamination(3L, "Software Engineering Project", "Project", LocalDateTime.now().plusDays(21)),
					createExamination(4L, "Biology Lab Exam", "Lab", LocalDateTime.now().plusDays(10)),
					createExamination(5L, "Chemistry Quiz", "Quiz", LocalDateTime.now().plusDays(5))
				));
			}
		};
	}

	private Examination createExamination(Long disciplineId, String name, String type, LocalDateTime examDate) {
		Examination examination = new Examination();
		examination.setDisciplineId(disciplineId);
		examination.setName(name);
		examination.setType(type);
		examination.setExamDate(examDate);
		return examination;
	}

}
